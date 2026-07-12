import torch
import torch.nn as nn
from nets.cross_attention_layer import CrossAttention
from nets.GCN_encoder import GCNAttentionEncoder
from nets.sim_mat_learning_layer import SimMatLearningLayer


class GraphMatchNet(nn.Module):
    def __init__(self, net_params):
        super(GraphMatchNet, self).__init__()


        self.device=net_params['device']
        self.num_layers=net_params['num_layers']
        self.vocablen=net_params['vocablen']
        self.edgelen = net_params['edgelen']
        self.embedding_dim=net_params['embedding_dim']
        self.enabled_graphs = [name for name in ('ast', 'cfg', 'dfg') if net_params.get(name, False)]
        if not self.enabled_graphs:
            raise ValueError("Enable at least one of net_params: ast, cfg, dfg")


        self.embed=nn.Embedding(self.vocablen,self.embedding_dim)

        self.GCN_embedding_layer = GCNAttentionEncoder(net_params)
        self.interaction_layer = CrossAttention(net_params)
        self.sim_mat_learning_layer = SimMatLearningLayer(net_params)


    def forward(self, data):
        
        graph_data = dict(zip(('ast', 'cfg', 'dfg'), data))
        features1, features2 = [], []
        for graph_name in self.enabled_graphs:
            nodes1, nodes2, edges1, edges2, _, _ = graph_data[graph_name]
            encoded1 = self.GCN_embedding_layer(self.embed(nodes1).squeeze(1), edges1)
            encoded2 = self.GCN_embedding_layer(self.embed(nodes2).squeeze(1), edges2)
            matched1, matched2 = self.interaction_layer(encoded1, encoded2)
            features1.append(matched1)
            features2.append(matched2)
        return self.sim_mat_learning_layer(features1, features2)
            
