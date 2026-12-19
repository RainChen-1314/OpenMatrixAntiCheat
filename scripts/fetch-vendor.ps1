param(
    [string]$Root = (Split-Path -Parent $PSScriptRoot)
)

# 下载反编译流水线需要的二进制工具到 vendor/
# 这些文件不进仓库（见 .gitignore），每台机器自己拉一次即可。
$ErrorActionPreference = 'Stop'
$vendor = "$Root\vendor"
New-Item -ItemType Directory -Force $vendor | Out-Null

$items = @(
    @{
        Name = 'vineflower-1.12.0.jar'
        Url  = 'https://repo1.maven.org/maven2/org/vineflower/vineflower/1.12.0/vineflower-1.12.0.jar'
    },
    @{
        Name = 'cfr-0.152.jar'
        Url  = 'https://repo1.maven.org/maven2/org/benf/cfr/0.152/cfr-0.152.jar'
    }
)

foreach ($it in $items) {
    $target = Join-Path $vendor $it.Name
    if (Test-Path $target) {
        Write-Host "已存在：$($it.Name)"
        continue
    }
    Write-Host "下载 $($it.Name) ..."
    try {
        Invoke-WebRequest -Uri $it.Url -UseBasicParsing -TimeoutSec 300 -OutFile $target
        Write-Host ("  OK  " + [math]::Round((Get-Item $target).Length / 1MB, 2) + ' MB')
    } catch {
        Write-Warning ("下载失败：" + $it.Url + " —— " + $_.Exception.Message)
        Write-Warning '如果 Maven Central 不可达，请手动从官方发布页下载后放入 vendor/'
    }
}

Write-Host ''
Write-Host 'ASM 由 Maven 自动解析（tools/pom.xml 里已是 9.7.1 依赖），无需手工放入 vendor/asm。'
