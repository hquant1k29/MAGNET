import torch
import torch.nn as nn
import torch.nn.functional as F
from torch_geometric.nn import MessagePassing,GatedGraphConv
from torch_geometric.utils import scatter
from torch_geometric.nn.glob import GlobalAttention
import inspect
from einops import rearrange, repeat
getargspec = inspect.getfullargspec

special_args = [
    'edge_index', 'edge_index_i', 'edge_index_j', 'size', 'size_i', 'size_j'
]
__size_error_msg__ = ('All tensors which should get mapped to the same source '
                      'or target nodes must be of same size in dimension 0.')

# class GMNlayer(MessagePassing):
#     def __init__(self, in_channels, out_channels,device):
#         super(GMNlayer, self).__init__(aggr='add')  # "Add" aggregation.
#         self.device=device
#         self.out_channels = out_channels
#         self.fmessage = nn.Linear(3*in_channels, out_channels)
#         self.fnode = torch.nn.GRUCell(2*out_channels, out_channels, bias=True)
#         self.__match_args__ = getargspec(self.match)[0][1:]
#         self.__special_match_args__ = [(i, arg)
#                                  for i, arg in enumerate(self.__match_args__)
#                                  if arg in special_args]
#         self.__match_args__ = [
#             arg for arg in self.__match_args__ if arg not in special_args
#         ]


#     def forward(self, x1,x2, edge_index1,edge_index2,edge_weight1,edge_weight2,mode='train'):


#         m1=self.propagate(edge_index1,size=(x1.size(0), x1.size(0)), x=x1,edge_weight=edge_weight1)
#         m2=self.propagate(edge_index2,size=(x2.size(0), x2.size(0)), x=x2,edge_weight=edge_weight2)

#         scores = torch.mm(x1, x2.t())
#         attn_1=F.softmax(scores,dim=1)

#         attn_2=F.softmax(scores,dim=0).t()

#         attnsum_1=torch.mm(attn_1,x2)
#         attnsum_2=torch.mm(attn_2,x1)

#         u1=x1-attnsum_1
#         u2=x2-attnsum_2


#         m1=torch.cat([m1,u1],dim=1)
#         h1=self.fnode(m1,x1)
#         m2=torch.cat([m2,u2],dim=1)
#         h2=self.fnode(m2,x2)
#         return h1,h2

#     def message(self, x_i, x_j, edge_index,size,edge_weight=None):

#         if type(edge_weight)==type(None):
#             edge_weight=torch.ones(x_i.size(0),x_i.size(1)).to(self.device)
#             m=F.relu(self.fmessage(torch.cat([x_i,x_j,edge_weight],dim=1)))
#         else:
#             m=F.relu(self.fmessage(torch.cat([x_i,x_j,edge_weight],dim=1)))
#         return m

#     def match(self, edge_index_i, x_i, x_j, size_i):
#         return


#     def update(self, aggr_out):

#         return aggr_out


class InterAttention(nn.Module):
    def __init__(self, dim, heads = 8, dim_head = 64):
        super().__init__()
        inner_dim = dim_head * heads
        project_out = not (heads == 1 and dim_head == dim)

        self.heads = heads
        self.scale = dim_head ** -0.5

        self.attend = nn.Softmax(dim = -1)

        self.to_q = nn.Linear(dim, inner_dim, bias = False)
        self.to_kv = nn.Linear(dim, inner_dim * 2, bias = False)

        self.to_out = nn.Linear(inner_dim, dim) if project_out else nn.Identity()

    def forward(self, x, y):
        b, nx, _ = x.size()
        b, ny, _ = y.size()        
        h = self.heads

        # q:y kv:x
        q_y = self.to_q(y)
        kv_x = self.to_kv(x).chunk(2, dim = -1)
        qkv_y = (q_y,) + kv_x
        q_y, k_x, v_x = map(lambda t: rearrange(t, 'b n (h d) -> b h n d', h = h), qkv_y)

        dots_yx = torch.einsum('b h i d, b h j d -> b h i j', q_y, k_x) * self.scale

        tmp_mask_yx = torch.zeros(b, self.heads, ny, nx, device=x.device, requires_grad=False)
        index = torch.topk(dots_yx, k=int(max(int(nx//4), 1)), dim=-1, largest=True)[1]
        tmp_mask_yx.scatter_(-1, index, 1.)
        attn_yx = torch.where(tmp_mask_yx>0, dots_yx, torch.full_like(dots_yx, float('-inf')))

        attn_yx = self.attend(attn_yx)

        out_y = torch.einsum('b h i j, b h j d -> b h i d', attn_yx, v_x)
        out_y = rearrange(out_y, 'b h n d -> b n (h d)')

        # q:x kv:y
        q_x = self.to_q(x)
        kv_y = self.to_kv(y).chunk(2, dim = -1)
        qkv_x = (q_x,) + kv_y
        q_x, k_y, v_y = map(lambda t: rearrange(t, 'b n (h d) -> b h n d', h = h), qkv_x)

        dots_xy = torch.einsum('b h i d, b h j d -> b h i j', q_x, k_y) * self.scale

        tmp_mask_xy = torch.zeros(b, self.heads, nx, ny, device=y.device, requires_grad=False)
        index = torch.topk(dots_xy, k=int(max(int(ny//4), 1)), dim=-1, largest=True)[1]
        tmp_mask_xy.scatter_(-1, index, 1.)
        attn_xy = torch.where(tmp_mask_xy>0, dots_xy, torch.full_like(dots_xy, float('-inf')))

        attn_xy = self.attend(attn_xy)

        out_x = torch.einsum('b h i j, b h j d -> b h i d', attn_xy, v_y)
        out_x = rearrange(out_x, 'b h n d -> b n (h d)')

        return self.to_out(out_x), self.to_out(out_y)
    



class GMNlayer(MessagePassing):
    def __init__(self, in_channels, out_channels,device, embedding_dim=100):
        super(GMNlayer, self).__init__(aggr='add')  # "Add" aggregation.
        self.device=device
        self.out_channels = out_channels
        self.fmessage = nn.Linear(3*in_channels, out_channels)
        self.fnode = torch.nn.GRUCell(2*out_channels, out_channels, bias=True)
        self.__match_args__ = getargspec(self.match)[0][1:]
        self.__special_match_args__ = [(i, arg)
                                 for i, arg in enumerate(self.__match_args__)
                                 if arg in special_args]
        self.__match_args__ = [
            arg for arg in self.__match_args__ if arg not in special_args
        ]

        self.inter_attention = InterAttention(dim=embedding_dim, heads=8, dim_head=64)


    def forward(self, x1,x2, edge_index1,edge_index2,edge_weight1,edge_weight2,mode='train'):


        m1=self.propagate(edge_index1,size=(x1.size(0), x1.size(0)), x=x1,edge_weight=edge_weight1)
        m2=self.propagate(edge_index2,size=(x2.size(0), x2.size(0)), x=x2,edge_weight=edge_weight2)

        x1_batched = x1.unsqueeze(0)  # [1, N1, D]
        x2_batched = x2.unsqueeze(0)  # [1, N2, D]


        x1_updated, x2_updated = self.inter_attention(x1_batched, x2_batched)

        u1 = x1 - x1_updated.squeeze(0)
        u2 = x2 - x2_updated.squeeze(0)

        m1 = torch.cat([m1, u1], dim=1)
        h1 = self.fnode(m1, x1)

        m2 = torch.cat([m2, u2], dim=1)
        h2 = self.fnode(m2, x2)



        # scores = torch.mm(x1, x2.t())
        # attn_1=F.softmax(scores,dim=1)

        # attn_2=F.softmax(scores,dim=0).t()

        # attnsum_1=torch.mm(attn_1,x2)
        # attnsum_2=torch.mm(attn_2,x1)

        # u1=x1-attnsum_1
        # u2=x2-attnsum_2


        # m1=torch.cat([m1,u1],dim=1)
        # h1=self.fnode(m1,x1)
        # m2=torch.cat([m2,u2],dim=1)
        # h2=self.fnode(m2,x2)
        return h1,h2

    def message(self, x_i, x_j, edge_index,size,edge_weight=None):

        if type(edge_weight)==type(None):
            edge_weight=torch.ones(x_i.size(0),x_i.size(1)).to(self.device)
            m=F.relu(self.fmessage(torch.cat([x_i,x_j,edge_weight],dim=1)))
        else:
            m=F.relu(self.fmessage(torch.cat([x_i,x_j,edge_weight],dim=1)))
        return m

    def match(self, edge_index_i, x_i, x_j, size_i):
        return


    def update(self, aggr_out):

        return aggr_out





class GraphMatchNet(nn.Module):
    def __init__(self, net_params):
        super(GraphMatchNet, self).__init__()


        self.device=net_params['device']
        self.num_layers=net_params['num_layers']
        self.vocablen=net_params['vocablen']
        self.edgelen = net_params['edgelen']
        self.embedding_dim=net_params['embedding_dim']
        

        self.embed=nn.Embedding(self.vocablen,self.embedding_dim)
        self.edge_embed=nn.Embedding(self.edgelen,self.embedding_dim)
        self.gmnlayer=GMNlayer(self.embedding_dim,self.embedding_dim,self.device)
        self.mlp_gate=nn.Sequential(nn.Linear(self.embedding_dim,1),nn.Sigmoid())
        self.pool=GlobalAttention(gate_nn=self.mlp_gate)

    def forward(self, data):
        
        ast1, ast2, ast_edge_index_1, ast_edge_index_2, ast_edge_attr_1, ast_edge_attr_2 = data[0]
        cfg1, cfg2, cfg_edge_index_1, cfg_edge_index_2, cfg_edge_attr_1, cfg_edge_attr_2 = data[1]
        dfg1, dfg2, dfg_edge_index_1, dfg_edge_index_2, dfg_edge_attr_1, dfg_edge_attr_2 = data[2]




        # --- AST ---
        x1_ast = self.embed(ast1).squeeze(1)
        x2_ast = self.embed(ast2).squeeze(1)
        ew1_ast = self.edge_embed(ast_edge_attr_1).squeeze(1) if ast_edge_attr_1 is not None else None
        ew2_ast = self.edge_embed(ast_edge_attr_2).squeeze(1) if ast_edge_attr_2 is not None else None
        for _ in range(self.num_layers):
            x1_ast, x2_ast = self.gmnlayer(x1_ast, x2_ast, ast_edge_index_1, ast_edge_index_2, ew1_ast, ew2_ast)

        hg1_ast = self.pool(x1_ast, batch=torch.zeros(x1_ast.size(0), dtype=torch.long, device=self.device))
        hg2_ast = self.pool(x2_ast, batch=torch.zeros(x2_ast.size(0), dtype=torch.long, device=self.device))

        # --- CFG ---
        x1_cfg = self.embed(cfg1).squeeze(1)
        x2_cfg = self.embed(cfg2).squeeze(1)
        ew1_cfg = self.edge_embed(cfg_edge_attr_1).squeeze(1) if cfg_edge_attr_1 is not None else None
        ew2_cfg = self.edge_embed(cfg_edge_attr_2).squeeze(1) if cfg_edge_attr_2 is not None else None
        for _ in range(self.num_layers):
            x1_cfg, x2_cfg = self.gmnlayer(x1_cfg, x2_cfg, cfg_edge_index_1, cfg_edge_index_2, ew1_cfg, ew2_cfg)

        hg1_cfg = self.pool(x1_cfg, batch=torch.zeros(x1_cfg.size(0), dtype=torch.long, device=self.device))
        hg2_cfg = self.pool(x2_cfg, batch=torch.zeros(x2_cfg.size(0), dtype=torch.long, device=self.device))

        # --- DFG ---
        x1_dfg = self.embed(dfg1).squeeze(1)
        x2_dfg = self.embed(dfg2).squeeze(1)
        ew1_dfg = self.edge_embed(dfg_edge_attr_1).squeeze(1) if dfg_edge_attr_1 is not None else None
        ew2_dfg = self.edge_embed(dfg_edge_attr_2).squeeze(1) if dfg_edge_attr_2 is not None else None
        for _ in range(self.num_layers):
            x1_dfg, x2_dfg = self.gmnlayer(x1_dfg, x2_dfg, dfg_edge_index_1, dfg_edge_index_2, ew1_dfg, ew2_dfg)

        hg1_dfg = self.pool(x1_dfg, batch=torch.zeros(x1_dfg.size(0), dtype=torch.long, device=self.device))
        hg2_dfg = self.pool(x2_dfg, batch=torch.zeros(x2_dfg.size(0), dtype=torch.long, device=self.device))

        # --- Merge ---
        hg1 = torch.cat([hg1_ast, hg1_cfg, hg1_dfg], dim=-1)
        hg2 = torch.cat([hg2_ast, hg2_cfg, hg2_dfg], dim=-1)

        return hg1, hg2

    



