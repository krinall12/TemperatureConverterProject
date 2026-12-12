#!/bin/bash
# Create a fresh, isolated sandbox for one AI session.
# usage: bash experiment/new_run.sh <bulk|incremental> <run-name>      e.g.  bash experiment/new_run.sh bulk bulk_4
set -e
COND=$1; NAME=$2; HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/.." && pwd)"
[ "$COND" = bulk ] || [ "$COND" = incremental ] || { echo "condition must be bulk or incremental"; exit 1; }
D="$HERE/sandboxes/$NAME"; rm -rf "$D"; mkdir -p "$D"
cp -r "$HERE/starting-state/src" "$HERE/starting-state/docs" "$D/"
if [ "$COND" = bulk ]; then mkdir "$D/tests"; cp "$ROOT"/src/test/java/visible/*.java "$ROOT/src/test/java/TemperatureConverterTest.java" "$D/tests/"; fi
rm -f "$HERE/harness/state/$NAME.json"
printf '#!/bin/bash\nRUN_DIR="$(cd "$(dirname "$0")" && pwd)" exec python3 "%s/harness/harness.py" %s "$@"\n' "$HERE" "$COND" > "$D/tdd"; chmod +x "$D/tdd"
echo "Sandbox ready: $D   (give the AI the prompt in experiment/prompts/$COND.txt, with this folder as its working directory)"
