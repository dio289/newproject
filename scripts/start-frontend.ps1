param(
    [string]$BindHost = '127.0.0.1',
    [int]$Port = 5174
)

$workspace = Split-Path -Parent $PSScriptRoot
$nodeHome = Join-Path $workspace 'tools\node-v20.19.0-win-x64'
$viteCmd = Join-Path $workspace 'frontend\node_modules\.bin\vite.cmd'
$configPath = Join-Path $workspace 'frontend\vite.mysql.config.ts'

if (Test-Path (Join-Path $nodeHome 'node.exe')) {
    $env:Path = "$nodeHome;$env:Path"
} else {
    $nodeCommand = Get-Command node.exe -ErrorAction SilentlyContinue
    if (-not $nodeCommand) {
        throw 'Node.js was not found. Install Node.js or place the portable Node files under tools\node-v20.19.0-win-x64.'
    }
}
if (-not (Test-Path $viteCmd)) {
    throw 'vite.cmd was not found. Please run npm install in frontend first.'
}

$env:HOME = Join-Path $workspace '.home'
$env:USERPROFILE = $env:HOME
$env:APPDATA = Join-Path $workspace '.appdata'
$env:LOCALAPPDATA = Join-Path $workspace '.localappdata'
$env:npm_config_cache = Join-Path $workspace '.npm-cache'
$env:VITE_API_BASE_URL = 'http://127.0.0.1:18081'

New-Item -ItemType Directory -Force -Path $env:HOME, $env:APPDATA, $env:LOCALAPPDATA, $env:npm_config_cache | Out-Null

Set-Location (Join-Path $workspace 'frontend')
& $viteCmd --config $configPath --host $BindHost --port $Port
