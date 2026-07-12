# Run Q1 on Kaggle

The input dataset directory must contain:

```text
clone_labels.txt
dataset_files/
```

In a Kaggle notebook cell:

```bash
%pip install -q torch-geometric anytree colorlog einops javalang matplotlib networkx scikit-learn tqdm tree_sitter treelib

export MAGNET_DATA_DIR=/kaggle/input/<dataset-name>/dataset_java
export MAGNET_CACHE_DIR=/kaggle/working/magnet_cache
export MAGNET_OUT_DIR=/kaggle/working/magnet_out/
bash run/kaggle.sh
```

The first run builds AST/CFG/DFG data and saves a processed cache under
`MAGNET_CACHE_DIR`. Re-running with the same configuration loads that cache.
To force preprocessing again, append `--rebuild_cache`.

Kaggle input directories are read-only. Keep cache and training outputs under
`/kaggle/working`.
