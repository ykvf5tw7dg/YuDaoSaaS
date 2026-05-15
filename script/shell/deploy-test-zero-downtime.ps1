param(
  [string]$RepoDir = "D:\deploy\ruoyi-vue-pro-dev2",
  [string]$Branch = "dev",
  [string]$DeployRoot = "D:\deploy\ruoyi-release",
  [string]$FrontendMode = "test",
  [string]$BackendProfile = "test",
  [int]$KeepBackups = 10,
  [string]$HealthUrl = "http://127.0.0.1:48080/actuator/health",
  [int]$NewBackendPort = 48080,
  [int]$HealthTimeoutSec = 180,
  [switch]$SkipFrontend,
  [switch]$SkipBackend
)

$ErrorActionPreference = 'Stop'

function Write-Step([string]$msg) {
  Write-Host "`n==== $msg ====\n" -ForegroundColor Cyan
}

function Ensure-Dir([string]$path) {
  if (!(Test-Path -LiteralPath $path)) {
    New-Item -ItemType Directory -Path $path | Out-Null
  }
}

function Invoke-Checked([string]$command, [string]$workdir) {
  Write-Host "> $command" -ForegroundColor DarkGray
  Push-Location $workdir
  try {
    Invoke-Expression $command
    if ($LASTEXITCODE -ne 0) {
      throw "Command failed with exit code $LASTEXITCODE: $command"
    }
  } finally {
    Pop-Location
  }
}

function New-Junction([string]$linkPath, [string]$targetPath) {
  if (Test-Path -LiteralPath $linkPath) {
    Remove-Item -LiteralPath $linkPath -Force -Recurse
  }
  New-Item -ItemType Junction -Path $linkPath -Target $targetPath | Out-Null
}

function Wait-Health([string]$url, [int]$timeoutSec) {
  $deadline = (Get-Date).AddSeconds($timeoutSec)
  while ((Get-Date) -lt $deadline) {
    try {
      $resp = Invoke-RestMethod -Uri $url -Method Get -TimeoutSec 3
      if ($resp.status -eq 'UP') {
        return $true
      }
    } catch {
      Start-Sleep -Seconds 2
    }
    Start-Sleep -Seconds 1
  }
  return $false
}

$frontendDir = Join-Path $RepoDir "yudao-ui\yudao-ui-admin-vue3"
$backendDir = Join-Path $RepoDir "yudao-server"

$releaseDir = Join-Path $DeployRoot "releases"
$backupDir = Join-Path $DeployRoot "backups"
$currentDir = Join-Path $DeployRoot "current"
$frontendCurrentLink = Join-Path $currentDir "frontend"
$backendCurrentLink = Join-Path $currentDir "backend"
$backendRunDir = Join-Path $DeployRoot "backend-runtime"

Ensure-Dir $DeployRoot
Ensure-Dir $releaseDir
Ensure-Dir $backupDir
Ensure-Dir $currentDir
Ensure-Dir $backendRunDir

$timestamp = Get-Date -Format "yyyyMMdd-HHmmss"
$newRelease = Join-Path $releaseDir $timestamp
Ensure-Dir $newRelease

Write-Step "1) 拉取 dev 最新代码"
Invoke-Checked "git fetch --all --prune" $RepoDir
Invoke-Checked "git checkout $Branch" $RepoDir
Invoke-Checked "git pull origin $Branch" $RepoDir
$commitId = (git -C $RepoDir rev-parse --short HEAD).Trim()
Write-Host "当前提交: $commitId" -ForegroundColor Green

if (-not $SkipFrontend) {
  Write-Step "2) 编译前端 ($FrontendMode)"
  Invoke-Checked "pnpm install --frozen-lockfile" $frontendDir
  Invoke-Checked "pnpm build:$FrontendMode" $frontendDir
  Copy-Item -Recurse -Force (Join-Path $frontendDir "dist") (Join-Path $newRelease "frontend")
}

if (-not $SkipBackend) {
  Write-Step "3) 编译后端"
  Invoke-Checked "mvn -T 1C -DskipTests clean package" $RepoDir
  $backendReleaseDir = Join-Path $newRelease "backend"
  Ensure-Dir $backendReleaseDir
  Copy-Item -Force (Join-Path $backendDir "target\yudao-server.jar") (Join-Path $backendReleaseDir "yudao-server.jar")
}

Write-Step "4) 备份 current 链接指向"
$backupMeta = @{}
if (Test-Path -LiteralPath $frontendCurrentLink) {
  $backupMeta.frontend = (Get-Item -LiteralPath $frontendCurrentLink).Target
}
if (Test-Path -LiteralPath $backendCurrentLink) {
  $backupMeta.backend = (Get-Item -LiteralPath $backendCurrentLink).Target
}
$backupMeta.timestamp = $timestamp
$backupMeta | ConvertTo-Json | Set-Content -Encoding UTF8 (Join-Path $backupDir "links-$timestamp.json")

if (-not $SkipBackend) {
  Write-Step "5) 启动新后端进程并探活"
  $newJar = Join-Path $newRelease "backend\yudao-server.jar"
  $newLog = Join-Path $newRelease "backend\startup.log"

  $newCmd = "java -jar `"$newJar`" --server.port=$NewBackendPort --spring.profiles.active=$BackendProfile *> `"$newLog`""
  $newProc = Start-Process -FilePath "powershell.exe" -ArgumentList "-NoProfile -Command $newCmd" -WindowStyle Hidden -PassThru

  if (!(Wait-Health -url $HealthUrl -timeoutSec $HealthTimeoutSec)) {
    try { Stop-Process -Id $newProc.Id -Force } catch {}
    throw "新后端探活失败，未执行切换。健康检查地址: $HealthUrl"
  }

  Set-Content -Encoding UTF8 -Path (Join-Path $newRelease "backend\process.id") -Value $newProc.Id
}

Write-Step "6) 原子切换 current"
if (-not $SkipFrontend) {
  New-Junction -linkPath $frontendCurrentLink -targetPath (Join-Path $newRelease "frontend")
}
if (-not $SkipBackend) {
  New-Junction -linkPath $backendCurrentLink -targetPath (Join-Path $newRelease "backend")
}

if (-not $SkipBackend) {
  Write-Step "7) 下线旧后端进程"
  $newPid = [int](Get-Content (Join-Path $newRelease "backend\process.id"))
  Get-CimInstance Win32_Process |
    Where-Object { $_.CommandLine -match 'yudao-server\\.jar' -and $_.ProcessId -ne $newPid } |
    ForEach-Object { Stop-Process -Id $_.ProcessId -Force }
}

$meta = @{
  releaseTime = (Get-Date).ToString("yyyy-MM-dd HH:mm:ss")
  branch = $Branch
  commit = $commitId
  releaseDir = $newRelease
  healthUrl = $HealthUrl
}
$meta | ConvertTo-Json | Set-Content -Encoding UTF8 (Join-Path $currentDir "release.json")

Write-Step "8) 清理旧备份元数据"
$allLinkBackups = Get-ChildItem -Path $backupDir -Filter "links-*.json" | Sort-Object LastWriteTime -Descending
if ($allLinkBackups.Count -gt $KeepBackups) {
  $allLinkBackups | Select-Object -Skip $KeepBackups | ForEach-Object { Remove-Item -LiteralPath $_.FullName -Force }
}

Write-Step "零停机发布完成"
Write-Host "当前版本: $commitId"
Write-Host "发布目录: $newRelease"
