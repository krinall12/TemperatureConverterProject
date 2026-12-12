#!/bin/bash
# Score every run in experiment/runs (plus the reference solution) and rebuild results/summary.csv.
set -e; HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/.." && pwd)"
python3 "$HERE/evaluation/score.py" "$ROOT/reference-solution/TemperatureConverter.java" reference
for d in "$HERE"/runs/*/; do n=$(basename "$d"); python3 "$HERE/evaluation/score.py" "$d/TemperatureConverter.java" "$n"; done
python3 "$HERE/evaluation/aggregate.py" > /dev/null && echo "Wrote results/summary.csv and results/cycle_log.csv"
