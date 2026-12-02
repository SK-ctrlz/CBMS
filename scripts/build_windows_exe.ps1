$ErrorActionPreference = "Stop"

Write-Host "=== CBMS Windows Executable (CBMS.exe) Builder ===" -ForegroundColor Cyan

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
if (Test-Path (Join-Path $scriptDir "..\pom.xml")) {
    $projectDir = Resolve-Path (Join-Path $scriptDir "..")
} elseif (Test-Path (Join-Path $scriptDir "..\Java_Source_Code\pom.xml")) {
    $projectDir = Resolve-Path (Join-Path $scriptDir "..\Java_Source_Code")
} else {
    throw "Could not locate pom.xml."
}

Push-Location $projectDir
try {
    mvn clean package
    if (Test-Path "dist") { Remove-Item -Recurse -Force "dist" }
    if (Test-Path "target\jpackage-input") { Remove-Item -Recurse -Force "target\jpackage-input" }
    New-Item -ItemType Directory -Force -Path "target\jpackage-input", "dist" | Out-Null
    Copy-Item "target\ComplaintBookingManagement-1.0-SNAPSHOT.jar" "target\jpackage-input\cbms.jar"

    jpackage `
      --type app-image `
      --name CBMS `
      --input "target\jpackage-input" `
      --main-jar cbms.jar `
      --main-class view.MainDashboard `
      --dest "dist" `
      --java-options "--enable-native-access=ALL-UNNAMED"

    if (Test-Path "cbms.db") {
        Copy-Item "cbms.db" "dist\CBMS\cbms.db"
    }

    Write-Host "SUCCESS! Generated dist\CBMS\CBMS.exe" -ForegroundColor Green
} finally {
    Pop-Location
}
