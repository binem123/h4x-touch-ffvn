# Temporary MCP bridge from FreeMilk to this PC.
# Run in PowerShell:
#   powershell -ExecutionPolicy Bypass -Command "irm https://raw.githubusercontent.com/binem123/h4x-touch-ffvn/main/tools/pc_bridge.ps1 | iex"
$ErrorActionPreference = "Stop"

$dir = Join-Path $env:USERPROFILE "pc-bridge"
New-Item -ItemType Directory -Force $dir | Out-Null

$pyExe = $null
foreach ($name in @("python", "py")) {
    $cmd = Get-Command $name -ErrorAction SilentlyContinue
    if ($cmd) {
        try {
            & $cmd.Source --version *> $null
            if ($LASTEXITCODE -eq 0) { $pyExe = $cmd.Source; break }
        } catch {}
    }
}
if (-not $pyExe) {
    Write-Host "Chua co Python tren PC." -ForegroundColor Yellow
    Write-Host "Tai va cai Python: https://www.python.org/downloads/windows/"
    Write-Host "Nho tich 'Add python.exe to PATH' roi chay lai lenh nay."
    Read-Host "Nhan Enter de thoat" | Out-Null
    exit 1
}

$server = Join-Path $dir "pc_mcp_server.py"
Write-Host "Dang tai server..."
Invoke-WebRequest -UseBasicParsing "https://raw.githubusercontent.com/binem123/h4x-touch-ffvn/main/tools/pc_mcp_server.py" -OutFile $server

$adbCandidates = @(
    "C:\platform-tools\adb.exe",
    (Join-Path $env:USERPROFILE "platform-tools\adb.exe"),
    (Join-Path $env:LOCALAPPDATA "Android\Sdk\platform-tools\adb.exe")
)
$adbOk = (Get-Command adb -ErrorAction SilentlyContinue)
if (-not $adbOk) { $adbOk = $adbCandidates | Where-Object { Test-Path $_ } | Select-Object -First 1 }
if (-not $adbOk) {
    Write-Host "Chua co adb - dang tai Android platform-tools..."
    $zip = Join-Path $dir "platform-tools.zip"
    Invoke-WebRequest -UseBasicParsing "https://dl.google.com/android/repository/platform-tools-latest-windows.zip" -OutFile $zip
    Expand-Archive -Path $zip -DestinationPath $env:USERPROFILE -Force
    Remove-Item $zip -ErrorAction SilentlyContinue
}

$cloud = Join-Path $dir "cloudflared.exe"
if (-not (Test-Path $cloud)) {
    Write-Host "Dang tai cloudflared..."
    Invoke-WebRequest -UseBasicParsing "https://github.com/cloudflare/cloudflared/releases/latest/download/cloudflared-windows-amd64.exe" -OutFile $cloud
}

Write-Host "Dang khoi dong MCP server..."
$srv = Start-Process -FilePath $pyExe -ArgumentList @("-u", $server) -WindowStyle Minimized -PassThru
$ok = $false
for ($i = 0; $i -lt 12; $i++) {
    Start-Sleep -Seconds 1
    try {
        $r = Invoke-WebRequest -UseBasicParsing "http://127.0.0.1:8765/health" -TimeoutSec 2
        if ($r.StatusCode -eq 200) { $ok = $true; break }
    } catch {}
}
if (-not $ok) {
    Write-Host "MCP server khong chay duoc (kiem tra cua so Python)." -ForegroundColor Red
    Read-Host "Nhan Enter de thoat" | Out-Null
    if ($srv) { Stop-Process -Id $srv.Id -Force -ErrorAction SilentlyContinue }
    exit 1
}

$log = Join-Path $dir "cloudflared.log"
$out = Join-Path $dir "cloudflared.out"
Remove-Item $log, $out -ErrorAction SilentlyContinue
Write-Host "Dang mo tunnel cloudflared..."
$cf = Start-Process -FilePath $cloud -ArgumentList @("tunnel", "--url", "http://127.0.0.1:8765", "--no-autoupdate") -RedirectStandardError $log -RedirectStandardOutput $out -WindowStyle Minimized -PassThru

$url = $null
for ($i = 0; $i -lt 40; $i++) {
    Start-Sleep -Seconds 1
    foreach ($f in @($log, $out)) {
        if (Test-Path $f) {
            $t = Get-Content $f -Raw -ErrorAction SilentlyContinue
            if ($t -match "https://[a-zA-Z0-9.-]+\.trycloudflare\.com") {
                $url = $Matches[0]
                break
            }
        }
    }
    if ($url) { break }
}
if (-not $url) {
    Write-Host "Khong lay duoc link tunnel. Log:" -ForegroundColor Red
    Get-Content $log -ErrorAction SilentlyContinue | Select-Object -Last 20
    if ($srv) { Stop-Process -Id $srv.Id -Force -ErrorAction SilentlyContinue }
    if ($cf) { Stop-Process -Id $cf.Id -Force -ErrorAction SilentlyContinue }
    Read-Host "Nhan Enter de thoat" | Out-Null
    exit 1
}

$full = "$url/mcp"
try { Set-Clipboard $full } catch {}
Write-Host ""
Write-Host "==============================================" -ForegroundColor Green
Write-Host "URL MCP: $full" -ForegroundColor Green
Write-Host "(da copy vao clipboard - gui URL nay vao chat FreeMilk)" -ForegroundColor Green
Write-Host "==============================================" -ForegroundColor Green
Write-Host ""
Write-Host "Giu cua so nay mo. Cam dien thoai USB + bat Go loi USB truoc khi gui URL."
Read-Host "Nhan Enter de tat tunnel + server khi dung xong" | Out-Null

Stop-Process -Id $cf.Id -Force -ErrorAction SilentlyContinue
if ($srv) { Stop-Process -Id $srv.Id -Force -ErrorAction SilentlyContinue }
