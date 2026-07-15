param(
  [string]$Server = "",
  [string]$RemoteDir = "/opt/jokerdeck",
  [switch]$Auto = $false,
  [string]$Password = ""
)

$RootDir = Split-Path -Parent $PSScriptRoot

Write-Host "=== JokerDeck 一键打包部署 ===" -ForegroundColor Cyan

# ── 1. 清理 ──
Write-Host "[1/4] 清理临时文件..." -ForegroundColor Yellow
$frontendDist = Join-Path $RootDir "frontend\dist"
if (Test-Path $frontendDist) { Remove-Item -Recurse -Force $frontendDist }

# ── 2. 构建前端 ──
Write-Host "[2/4] 构建前端..." -ForegroundColor Yellow
Set-Location -LiteralPath (Join-Path $RootDir "frontend")
npm install
npx --yes vite build
if ($LASTEXITCODE -ne 0) { Write-Host "前端构建失败" -ForegroundColor Red; exit 1 }

# ── 3. 后端编译 ──
Write-Host "[3/4] 后端编译..." -ForegroundColor Yellow
Set-Location -LiteralPath (Join-Path $RootDir "backend")

$mvn = $null
if (Get-Command mvn -ErrorAction SilentlyContinue) {
  $mvn = "mvn"
} elseif (Test-Path "C:\Program Files\JetBrains\IntelliJ IDEA 2024.1.3\plugins\maven\lib\maven3\bin\mvn.cmd") {
  $mvn = "C:\Program Files\JetBrains\IntelliJ IDEA 2024.1.3\plugins\maven\lib\maven3\bin\mvn.cmd"
}

if ($mvn) {
  & $mvn clean package -DskipTests -q
  if ($LASTEXITCODE -ne 0) { Write-Host "后端编译失败" -ForegroundColor Red; exit 1 }
  Write-Host "  ✓ 后端编译通过" -ForegroundColor Green
} else {
  Write-Host "  × 未找到 Maven，请先安装或配置 Maven 路径" -ForegroundColor Red
  exit 1
}

# ── 4. 打包 ──
Write-Host "[4/4] 打包部署文件..." -ForegroundColor Yellow
Set-Location -LiteralPath $RootDir
$tarName = "jokerdeck-deploy.tar.gz"
$exclude = @(
  "--exclude=.git",
  "--exclude=.claude",
  "--exclude=codex-model-manager",
  "--exclude=frontend\node_modules",
  "--exclude=scripts",
  "--exclude=*.log",
  "--exclude=gen_*.py",
  "--exclude=tmp_*",
  "--exclude=problem.md",
  "--exclude=jokerdeck-manual.tar.gz",
  "--exclude=CLAUDE_SETUP_INTEGRATION.md"
)

tar czf $tarName @exclude --exclude=$tarName .

if ($LASTEXITCODE -ne 0) { Write-Host "打包失败" -ForegroundColor Red; exit 1 }

$size = (Get-Item $tarName).Length / 1MB
Write-Host "`n=== 打包成功: $tarName ($([math]::Round($size,1)) MB) ===" -ForegroundColor Green

# ── 自动全流程部署 ──
if ($Auto -and $Server) {
  Write-Host "`n[自动] 开始全自动部署到 $Server ..." -ForegroundColor Cyan

  # scp 上传
  Write-Host "  上传部署包到 $Server ..." -ForegroundColor Cyan
  if ($Password) {
    if (-not (Get-Command sshpass -ErrorAction SilentlyContinue)) {
      Write-Host "`n[错误] -Password 模式需要 sshpass，请先安装:" -ForegroundColor Red
      Write-Host "  winget install esnet.sshpass" -ForegroundColor Yellow
      Write-Host "或用 SSH 免密模式（去掉 -Password 参数）" -ForegroundColor Yellow
      exit 1
    }
    sshpass -p "$Password" scp -o StrictHostKeyChecking=no -o ConnectTimeout=30 $tarName "${Server}:${RemoteDir}/"
    if ($LASTEXITCODE -ne 0) { Write-Host "上传失败" -ForegroundColor Red; exit 1 }
    sshpass -p "$Password" ssh -o StrictHostKeyChecking=no -o ConnectTimeout=30 $Server "cd $RemoteDir && tar xzf $tarName && docker compose down && docker compose up -d --build"
    if ($LASTEXITCODE -eq 0) {
      Write-Host "`n[完成] 部署成功！访问 http://$($Server -replace '.*@',''):9091" -ForegroundColor Green
    } else {
      Write-Host "`n[失败] 远程执行出错，请手动登录服务器查看" -ForegroundColor Red
    }
  } else {
    # 无密码模式 — 分别弹两次密码提示
    scp -o ConnectTimeout=30 $tarName "${Server}:${RemoteDir}/"
    if ($LASTEXITCODE -ne 0) { Write-Host "上传失败" -ForegroundColor Red; exit 1 }
    ssh -o ConnectTimeout=30 $Server "cd $RemoteDir && tar xzf $tarName && docker compose down && docker compose up -d --build"
    if ($LASTEXITCODE -eq 0) {
      Write-Host "`n[完成] 部署成功！访问 http://$($Server -replace '.*@',''):9091" -ForegroundColor Green
    } else {
      Write-Host "`n[失败] 远程执行出错，请手动登录服务器查看" -ForegroundColor Red
    }
  }
  exit 0
}

# ── 仅上传模式 ──
if ($Server) {
  Write-Host "`n上传到 $Server ..." -ForegroundColor Cyan
  Write-Host "（首次连接会提示输入密码）" -ForegroundColor Yellow
  ssh $Server "mkdir -p $RemoteDir" 2>$null
  scp $tarName "${Server}:${RemoteDir}/"
  if ($LASTEXITCODE -eq 0) {
    Write-Host "`n上传成功！登录服务器部署:" -ForegroundColor Green
    Write-Host "  ssh $Server" -ForegroundColor White
    Write-Host "  cd $RemoteDir" -ForegroundColor White
    Write-Host "  tar xzf $tarName" -ForegroundColor White
    Write-Host "  docker compose up -d --build" -ForegroundColor White
  } else {
    Write-Host "`n上传失败，试试手动上传：" -ForegroundColor Red
    Write-Host "  scp $tarName ${Server}:${RemoteDir}/" -ForegroundColor White
  }
  exit 0
}

# ── 仅打包模式 ──
Write-Host "`n===== 手动部署步骤 =====" -ForegroundColor Cyan
Write-Host ""
Write-Host "[1] 上传到服务器（会提示输入密码）：" -ForegroundColor White
Write-Host "  scp $tarName root@<你的服务器IP>:/opt/" -ForegroundColor Green
Write-Host ""
Write-Host "[2] SSH 登录服务器（会提示输入密码）：" -ForegroundColor White
Write-Host "  ssh root@<你的服务器IP>" -ForegroundColor Green
Write-Host ""
Write-Host "[3] 在服务器上解压并启动：" -ForegroundColor White
Write-Host "  cd /opt" -ForegroundColor Green
Write-Host "  tar xzf $tarName" -ForegroundColor Green
Write-Host "  docker compose up -d --build" -ForegroundColor Green
Write-Host ""
Write-Host "提示: 把 <你的服务器IP> 替换成阿里云服务器的公网 IP" -ForegroundColor Cyan
