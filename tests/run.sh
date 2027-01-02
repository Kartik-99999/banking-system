#!/usr/bin/env bash
# Run the standalone Java tests with: bash tests/run.sh
set -euo pipefail

cd "$(dirname "$0")/.."
classes=$(mktemp -d)
trap 'rm -rf -- "$classes"' EXIT

tests=(tests/*Test.java)
javac -d "$classes" -sourcepath src "${tests[@]}"
for file in "${tests[@]}"; do
    name=$(basename "$file" .java)
    echo "Running $name"
    java -ea -cp "$classes" "$name"
done
echo "All ${#tests[@]} tests passed."
