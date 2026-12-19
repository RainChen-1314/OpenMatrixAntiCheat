#!/usr/bin/env bash
# 从原始插件 jar 重新生成 src/main/java（Linux / macOS）
# 依赖：mvn -f tools/pom.xml package 产出 tools/target/matrix-tools.jar
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
INPUT_JAR="${1:-$ROOT/local/Matrix-7.20.1.original.jar}"
TOOLS="$ROOT/tools/target/matrix-tools.jar"
VINEFLOWER="${VINEFLOWER_JAR:-$ROOT/vendor/vineflower-1.12.0.jar}"
CFR="${CFR_JAR:-$ROOT/vendor/cfr-0.152.jar}"
WORK="$ROOT/build/decompile"

[[ -f "$TOOLS" ]] || { echo "缺少 $TOOLS，请先执行: mvn -f tools/pom.xml package" >&2; exit 1; }
[[ -f "$INPUT_JAR" ]] || { echo "缺少输入 jar: $INPUT_JAR（见 docs/build.md）" >&2; exit 1; }
mkdir -p "$WORK"

echo "[1/7] 字节码规范化"
java -cp "$TOOLS" matrix.tools.Normalize2 "$INPUT_JAR" "$WORK/norm.jar" "$WORK/norm-classes" "$WORK/normalize.map"

echo "[2/7] 分离第三方类"
java -cp "$TOOLS" matrix.tools.SplitJar "$WORK/norm.jar" "$WORK/norm-plugin.jar"

echo "[3/7] Vineflower 反编译"
rm -rf "$WORK/vf"; java -Xmx4g -jar "$VINEFLOWER" --folder --log-level=error "$WORK/norm-plugin.jar" "$WORK/vf"

echo "[4/7] CFR 反编译"
rm -rf "$WORK/cfr"; java -Xmx4g -jar "$CFR" "$WORK/norm-plugin.jar" \
  --renameillegalidents true --ignoreexceptions true --outputdir "$WORK/cfr" --silent true

echo "[5/7] 清理伪泛型记号并修复字符串表接口"
find "$WORK/vf" "$WORK/cfr" -name '*.java' -print0 | while IFS= read -r -d '' f; do
  if grep -q '<"' "$f"; then perl -i -pe 's/<"[^"]*">//g' "$f"; fi
done
for n in e h; do
  src="$WORK/vf/me/rerere/matrix/_/$n.java"
  if [[ -f "$src" ]]; then
    java -cp "$TOOLS" matrix.tools.FixStrTable2 "$src" "$src.fixed" "$n"
    mv "$src.fixed" "$src"
  fi
done

echo "[6/7] 生成编译期依赖并合并"
java -cp "$TOOLS" matrix.tools.GenStubs "$WORK/norm-plugin.jar" "$WORK/stubs.jar"
java -cp "$TOOLS" matrix.tools.AddInnerClasses "$ROOT/local/thirdparty-inner.jar" "$WORK/thirdparty-ic.jar"
CP="$WORK/thirdparty-ic.jar:$WORK/stubs.jar:$WORK/norm-plugin.jar"
if [[ -d "$ROOT/local/libs" ]]; then
  for j in "$ROOT/local/libs"/*.jar; do CP="$CP:$j"; done
fi
java -cp "$TOOLS" matrix.tools.MergeSources "$WORK/vf" "$WORK/cfr" "$ROOT/src/main/java" \
  "$ROOT/report/source-status.tsv" "$CP" "$WORK/merge"

cp "$WORK/norm-plugin.jar" "$ROOT/local/normalized-plugin.jar"
cp "$WORK/normalize.map" "$ROOT/data/normalize.map"

echo "[7/7] 完成"
