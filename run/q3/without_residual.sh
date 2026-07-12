PYTHON_EXEC=$(which python)
PROJECT_DIR=$(cd "$(dirname "$0")/../.." && pwd)

SCRIPT=$PROJECT_DIR/main.py
CONFIG_DIR=$PROJECT_DIR/configs/Q3/without_residual.json

$PYTHON_EXEC $SCRIPT --config $CONFIG_DIR