# 🔬 Experimental Platform for the Paper  
### **"MAGNET: A Multi-Graph Attentional Network for Code Clone Detection"**  
**Authors**: Zixian Zhang and Takfarinas Saber 
**arXiv**: [https://arxiv.org/abs/2510.24241](https://arxiv.org/abs/2510.24241)


## 💻 Requirements

### Software & Hardware

- OS: Linux (Ubuntu 20.04 recommended)
- Python: 3.8+
- Conda
- NVIDIA Driver Version: **545.29.06**
- CUDA Version: **12.3**



## ⚙️ Installation

```bash
cd run
sh install.sh
```


### 🧪 Tested Configuration

- OS: Ubuntu 20.04  
- GPU: NVIDIA RTX 3090  
- CUDA: 12.3  
- PyTorch: 2.3.1  
- Python: 3.8.18  
- torch-geometric: 2.5.0  



## ▶️ Running the Experiments

All execution scripts are located in the [`run`](./run) directory.


### 🔁 Reproduce Results of RQ1 (SOTA performance)



  ```bash
 cd run/q1
 sh bcb.sh  # results of bigclonebench
 sh gcj.sh # results of googlecodejam
  ```

### 🔁 Reproduce Results of RQ2 (valuation of multi-graph fusion)

  ```bash
cd run/q2
sh ast_cfg.sh  # results of combination of ast_cfg
sh ast_dfg.sh 
sh ast.sh  
sh cfg_dfg.sh
sh cfg.sh 
sh dfg.sh
```


### 🔁 Reproduce Results of RQ3 (Ablation study for network components)

```bash
cd run/q3
sh without_cross_attention.sh  
sh without_intra_attention.sh 
sh without_residual.sh  
sh without_set2set.sh  
```

### 📂 Output Results

- All output results are stored under the [`run`](./run) directory.
- For each RQ, will be a sub-folder under [`run`](./run), named [`q1`], [`q2`], [`q3`]

- For each sh file, a dedicated folder will be created automatically.  
  - Example: `run/q1/out/BCB`  
- Inside each folder you will find:
  - `logs/clone_bcb_2.txt` → the main evaluation log file  
  - `checkpoints/` → saved model weights  
  - `results/` → processed result files  

## 📜 Citation
@misc{ZhangSaber2025MAGNET,
  title        = {MAGNET: A Multi-Graph Attentional Network for Code Clone Detection},
  author       = {Zixian Zhang and Takfarinas Saber},
  year         = {2025},
  eprint       = {2510.24241},
  archivePrefix= {arXiv},
  primaryClass = {cs.SE},
  doi          = {10.48550/arXiv.2510.24241}
}



