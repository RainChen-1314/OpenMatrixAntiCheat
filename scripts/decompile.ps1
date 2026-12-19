param(
    [string]$Root = (Split-Path -Parent $PSScriptRoot),
    [string]$InputJar = '',
    [string]$VineflowerJar = '',
    [string]$CfrJar = ''
)

# 从原始插件 jar 重新生成 src/main/java
# 依赖：mvn -f tools/pom.xml package 已产出 tools/target/matrix-tools.jar
$ErrorActionPreference = 'Stop'
$java = 'java'
if (-not $InputJar) { $InputJar = "$Root\local\Matrix-7.20.1.original.jar" }
if (-not $VineflowerJar) { $VineflowerJar = "$Root\vendor\vineflower-1.12.0.jar" }
if (-not $CfrJar) { $CfrJar = "$Root\vendor\cfr-0.152.jar" }

$tools = "$Root\tools\target\matrix-tools.jar"
if (-not (Test-Path $tools)) { throw "缺少 $tools，请先执行: mvn -f tools/pom.xml package" }
if (-not (Test-Path $InputJar)) { throw "缺少输入 jar: $InputJar`n把 Matrix-7.20.1.jar 放到 local/ 目录（见 docs/build.md）" }

$work = "$Root\build\decompile"
New-Item -ItemType Directory -Force -Path $work | Out-Null

Write-Host '[1/7] 字节码规范化（标识符合法化 / 去伪泛型 / 去 jvmdg 注解）'
& $java -cp $tools matrix.tools.Normalize2 $InputJar "$work\norm.jar" "$work\norm-classes" "$work\normalize.map"
if ($LASTEXITCODE -ne 0) { throw 'Normalize2 失败' }

Write-Host '[2/7] 分离第三方类（不做反编译）'
& $java -cp $tools matrix.tools.SplitJar "$work\norm.jar" "$work\norm-plugin.jar"

Write-Host '[3/7] Vineflower 反编译'
Remove-Item -Recurse -Force "$work\vf" -ErrorAction SilentlyContinue
& $java -Xmx4g -jar $VineflowerJar --folder --log-level=error "$work\norm-plugin.jar" "$work\vf"

Write-Host '[4/7] CFR 反编译'
Remove-Item -Recurse -Force "$work\cfr" -ErrorAction SilentlyContinue
& $java -Xmx4g -jar $CfrJar "$work\norm-plugin.jar" `
    --renameillegalidents true --ignoreexceptions true --outputdir "$work\cfr" --silent true

Write-Host '[5/7] 清理伪泛型记号 <"x">，修复字符串表接口'
foreach ($dir in @("$work\vf", "$work\cfr")) {
    Get-ChildItem $dir -Recurse -Filter *.java -File | ForEach-Object {
        $t = [System.IO.File]::ReadAllText($_.FullName)
        if ($t -match '<"') {
            $t2 = $t -replace '<"[^"]*">', ''
            [System.IO.File]::WriteAllText($_.FullName, $t2, (New-Object System.Text.UTF8Encoding($false)))
        }
    }
}
foreach ($n in @('e', 'h')) {
    $src = "$work\vf\me\rerere\matrix\_\$n.java"
    if (Test-Path $src) {
        & $java -cp $tools matrix.tools.FixStrTable2 $src "$src.fixed" $n
        Move-Item "$src.fixed" $src -Force
    }
}

Write-Host '[6/7] 生成编译期依赖，按“能编译”逐类合并 VF / CFR'
& $java -cp $tools matrix.tools.GenStubs "$work\norm-plugin.jar" "$work\stubs.jar"
& $java -cp $tools matrix.tools.AddInnerClasses "$Root\local\thirdparty-inner.jar" "$work\thirdparty-ic.jar"
$cp = @("$work\thirdparty-ic.jar", "$work\stubs.jar", "$work\norm-plugin.jar") +
      (Get-ChildItem "$Root\local\libs" -Filter *.jar -ErrorAction SilentlyContinue | ForEach-Object { $_.FullName })
$cp = $cp -join ';'
& $java -cp $tools matrix.tools.MergeSources "$work\vf" "$work\cfr" "$Root\src\main\java" "$Root\report\source-status.tsv" $cp "$work\merge"

Copy-Item "$work\norm-plugin.jar" "$Root\local\normalized-plugin.jar" -Force
Copy-Item "$work\normalize.map" "$Root\data\normalize.map" -Force

Write-Host '[7/7] 完成'