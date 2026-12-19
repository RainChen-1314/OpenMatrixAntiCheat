param(
    [string]$Root = (Split-Path -Parent $PSScriptRoot),
    [string]$ServerDir = '',
    [string]$PluginJar = '',
    [int]$DebugPort = 5005,
    [switch]$Suspend
)

# 启动 Paper 1.20.4 调试实例（JDWP 监听 127.0.0.1:5005）
# IDE 用 "Remote JVM Debug" 连接 localhost:5005 即可下断点。
$ErrorActionPreference = 'Stop'
if (-not $ServerDir) { $ServerDir = "$Root\local\server" }
if (-not $PluginJar) { $PluginJar = "$Root\local\dist\Matrix-7.20.1-licensed-1234qwer.jar" }
if (-not (Test-Path $PluginJar)) { throw "插件 jar 不存在: $PluginJar（先跑 scripts/build.ps1 -NeutralizeLicense）" }
if (-not (Test-Path "$ServerDir\paper.jar")) { throw "缺少 Paper 服务端: $ServerDir\paper.jar（见 docs/debugging.md）" }

New-Item -ItemType Directory -Force (Join-Path $ServerDir 'plugins') | Out-Null
Get-ChildItem (Join-Path $ServerDir 'plugins') -Filter *.jar -ErrorAction SilentlyContinue | Remove-Item -Force
Copy-Item $PluginJar (Join-Path $ServerDir 'plugins\Matrix.jar') -Force

$suspendFlag = if ($Suspend) { 'y' } else { 'n' }
$jvm = 'java'
$candidates = @(
    'C:\Users\Administrator\.jdks\corretto-23.0.2\bin\java.exe',
    "$env:JAVA_HOME\bin\java.exe"
)
foreach ($c in $candidates) { if ($c -and (Test-Path $c)) { $jvm = $c; break } }

Push-Location $ServerDir
& $jvm -Xms512M -Xmx1536M `
    "-agentlib:jdwp=transport=dt_socket,server=y,suspend=$suspendFlag,address=127.0.0.1:$DebugPort" `
    -jar paper.jar --nogui
Pop-Location
