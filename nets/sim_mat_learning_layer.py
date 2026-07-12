import torch
import torch.nn as nn
from torch_geometric.nn.glob import GlobalAttention
from torch_geometric.nn import Set2Set

class SimMatLearningLayer(nn.Module):
    def __init__(self, net_params):
        super(SimMatLearningLayer, self).__init__()
        self.device = net_params['device']
        self.pool_method = net_params['pool']
        self.embedding_dim = net_params['embedding_dim']

        self.mlp_gate=nn.Sequential(nn.Linear(self.embedding_dim,1),nn.Sigmoid())
        self.pool=GlobalAttention(gate_nn=self.mlp_gate)

        self.set2set = Set2Set(self.embedding_dim, processing_steps=3)

    def forward(self, features1, features2):
        """Pool any configured combination of AST/CFG/DFG node features."""
        if not features1 or len(features1) != len(features2):
            raise ValueError("At least one matching graph feature pair is required")

        all_feat_1 = torch.cat(features1, dim=1)
        all_feat_2 = torch.cat(features2, dim=1)
        # Encoders include a leading batch dimension of size one.
        nodes1 = all_feat_1.squeeze(0)
        nodes2 = all_feat_2.squeeze(0)

        if self.pool_method == 'set2set':
            return self.set2set(nodes1), self.set2set(nodes2)
        if self.pool_method == 'global_attention':
            batch1 = torch.zeros(nodes1.size(0), dtype=torch.long, device=self.device)
            batch2 = torch.zeros(nodes2.size(0), dtype=torch.long, device=self.device)
            return self.pool(nodes1, batch=batch1), self.pool(nodes2, batch=batch2)
        raise ValueError(f"Unsupported pool method: {self.pool_method}")
