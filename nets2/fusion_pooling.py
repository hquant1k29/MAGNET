import torch
import torch.nn as nn
from torch_geometric.nn.glob import GlobalAttention
from torch_geometric.nn import Set2Set

class FusionPoolingLayer(nn.Module):
    def __init__(self, net_params):
        super(FusionPoolingLayer, self).__init__()
        self.device = net_params['device']
        self.ast = bool(net_params.get('ast', True))
        self.cfg = bool(net_params.get('cfg', True))
        self.dfg = bool(net_params.get('dfg', True))
        self.args_set2set = bool(net_params.get('set2set', False))
        # self.pool_method = net_params['pool']
        self.embedding_dim = net_params['embedding_dim']

        self.mlp_gate=nn.Sequential(nn.Linear(self.embedding_dim,1),nn.Sigmoid())
        self.pool=GlobalAttention(gate_nn=self.mlp_gate)

        self.set2set = Set2Set(self.embedding_dim, processing_steps=3)


    def _concat_present(self, *xs):
        """Concatenate non-None tensors along node dim (0). Return a single tensor."""
        present = [x.squeeze(0) if x is not None and x.dim() == 3 else x
                   for x in xs if x is not None]
        if not present:
            raise ValueError("FusionPoolingLayer: received no modality features.")
        if len(present) == 1:
            return present[0]
        return torch.cat(present, dim=0)

    def _pool_one_graph(self, x):
        """Pool node features -> graph vector (single graph)."""
        if self.args_set2set:
            return self.set2set(x)  # [1, 2*embedding_dim] (single-graph batch)
        else:
            batch = torch.zeros(x.size(0), dtype=torch.long, device=x.device)
            return self.pool(x, batch=batch)  # [embedding_dim]


    def forward(self, ast1=None, ast2=None, cfg1=None, cfg2=None, dfg1=None, dfg2=None):
        """
        Early-concat behavior:
          - Build all_feat_1 = cat(enabled inputs for graph1 along dim=0)
          - Build all_feat_2 = cat(enabled inputs for graph2 along dim=0)
          - Pool once per graph with chosen method.
        """
        # Respect flags: ignore modalities disabled in net_params
        if not self.ast:
            ast1 = ast2 = None
        if not self.cfg:
            cfg1 = cfg2 = None
        if not self.dfg:
            dfg1 = dfg2 = None
        
        # Early-concatenate only the enabled modalities, then pool once. This
        # also makes single- and two-modality configs valid without None access.
        all_feat_1 = self._concat_present(ast1, cfg1, dfg1)
        all_feat_2 = self._concat_present(ast2, cfg2, dfg2)
        return self._pool_one_graph(all_feat_1), self._pool_one_graph(all_feat_2)
