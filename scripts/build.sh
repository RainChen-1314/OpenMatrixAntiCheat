#!/usr/bin/env bash
# 构建可运行插件 jar（Linux / macOS）
#   ./scripts/build.sh                       # 保留原生授权校验
#   ./scripts/build.sh -n                    # 去授权校验（固定密钥 1234qwer）
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
INPUT_JAR="${INPUT_JAR:-$ROOT/local/Matrix-7.20.1.original.jar}"
OUT="$ROOT/local/dist/Matrix-7.20.1-build.jar"
TOOLS="$ROOT/tools/target/matrix-tools.jar"

[[ -f "$TOOLS" ]] || { echo "缺少 $TOOLS，请先执行: mvn -f tools/pom.xml package" >&2; exit 1; }
[[ -f "$INPUT_JAR" ]] || { echo "缺少输入 jar: $INPUT_JAR（见 docs/build.md）" >&2; exit 1; }
mkdir -p "$(dirname "$OUT")"

if [[ "${1:-}" == "-n" || "${NEUTRALIZE_LICENSE:-0}" == "1" ]]; then
  echo "[1/2] 去除授权校验"
  java -cp "$TOOLS" matrix.tools.LicensePatcher "$INPUT_JAR" "$OUT"
else
  echo "[1/2] 直接打包"
  cp "$INPUT_JAR" "$OUT"
fi

echo "[2/2] 产物: $OUT"
ls -l "$OUT"
