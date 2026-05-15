param(
    [string]$MavenVersion = "3.9.6"
)

$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$toolsDir = Join-Path $projectRoot ".tools"
$mavenDir = Join-Path $toolsDir "apache-maven-$MavenVersion"
$zipPath = Join-Path $toolsDir "apache-maven-$MavenVersion-bin.zip"

New-Item -ItemType Directory -Force -Path $toolsDir | Out-Null

if (-not (Test-Path (Join-Path $mavenDir "bin\mvn.cmd"))) {
    Write-Host "Downloading Maven $MavenVersion to $toolsDir ..."
    $url = "https://archive.apache.org/dist/maven/maven-3/$MavenVersion/binaries/apache-maven-$MavenVersion-bin.zip"

    if (Test-Path $zipPath) { Remove-Item -Force $zipPath }
    curl.exe -L $url -o $zipPath

    if (Test-Path $mavenDir) { Remove-Item -Recurse -Force $mavenDir }
    Expand-Archive -Force $zipPath $toolsDir
}

$mvn = Join-Path $mavenDir "bin\mvn.cmd"
Write-Host "Using Maven: $mvn"

# Forward any remaining args to mvn
& $mvn @args

