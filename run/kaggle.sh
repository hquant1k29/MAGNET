#!/usr/bin/env bash
set -euo pipefail

PROJECT_DIR=$(cd "$(dirname "$0")/.." && pwd)
DATA_DIR=${MAGNET_DATA_DIR:?Set MAGNET_DATA_DIR to the Kaggle dataset folder containing clone_labels.txt and dataset_files/}
CACHE_DIR=${MAGNET_CACHE_DIR:-/kaggle/working/magnet_cache}
OUT_DIR=${MAGNET_OUT_DIR:-/kaggle/working/magnet_out/}

python "$PROJECT_DIR/main.py" \
  --config "$PROJECT_DIR/configs/Q1/bcb.json" \
  --data_dir "$DATA_DIR" \
  --cache_dir "$CACHE_DIR" \
  --out_dir "$OUT_DIR" \
  "$@"
