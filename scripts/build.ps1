param(
    [string]$Root = (Split-Path -Parent $PSScriptRoot),
    [string]$InputJar = '',
    [switch]$NeutralizeLicense
)

# 构建可运行插件 jar：local/dist/Matrix-7.20.1-build.jar
#
# 注意：运行 jar 必须保留原始（混淆后）成员名。Matrix 用 Zelix 字符串表把调用变成
# 按名字反射分派（getDeclaredMethod("1", ...)），重命名成员会让 onEnable 抛
# NoSuchMethodException。src/main/java 的合法化命名只用于阅读。
$ErrorActionPreference = 'Stop'
$java = 'java'
if (-not $InputJar) { $InputJar = "$Root\local\Matrix-7.20.1.original.jar" }

$out = "$Root\local\dist\Matrix-7.20.1-build.jar"
New-Item -ItemType Directory -Force "$Root\local\dist" | Out-Null

if (-not (Test-Path $InputJar)) { throw "缺少输入 jar: $InputJar`n把 Matrix-7.20.1.jar 放到 local/ 目录（见 docs/build.md）" }

if ($NeutralizeLicense) {
    Write-Host '[1/2] 去除授权校验（原生库 + wz/lq 桩化）'
    & $java -cp "$Root\tools\target\matrix-tools.jar" matrix.tools.LicensePatcher $InputJar $out
    if (-not (Test-Path $out)) { throw 'LicensePatcher 未产出文件' }
} else {
    Write-Host '[1/2] 直接打包（保留原生授权校验）'
    Copy-Item $InputJar $out -Force
}

Write-Host "[2/2] 产物：$out"
Get-Item $out | Select-Object FullName, Length
