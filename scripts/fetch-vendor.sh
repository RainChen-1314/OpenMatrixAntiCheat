#!/usr/bin/env bash
# 下载反编译流水线需要的二进制工具到 vendor/（Linux / macOS）
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
VENDOR="$ROOT/vendor"
mkdir -p "$VENDOR"

fetch() {
  local name="$1" url="$2"
  if [[ -f "$VENDOR/$name" ]]; then
    echo "已存在：$name"
    return
  fi
  echo "下载 $name ..."
  if command -v curl >/dev/null 2>&1; then
    curl -fL --retry 3 -o "$VENDOR/$name" "$url"
  else
    wget -O "$VENDOR/$name" "$url"
  fi
  ls -lh "$VENDOR/$name"
}

fetch vineflower-1.12.0.jar \
  https://repo1.maven.org/maven2/org/vineflower/vineflower/1.12.0/vineflower-1.12.0.jar
fetch cfr-0.152.jar \
  https://repo1.maven.org/maven2/org/benf/cfr/0.152/cfr-0.152.jar

echo
echo 'ASM 由 Maven 自动解析（tools/pom.xml 里已是 9.7.1 依赖）。'
