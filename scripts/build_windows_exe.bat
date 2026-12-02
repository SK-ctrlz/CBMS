@echo off
setlocal enabledelayedexpansion

echo ============================================================
echo   CBMS - Windows Executable (CBMS.exe) Build Script
echo ============================================================

set "SCRIPT_DIR=%~dp0"
if exist "%SCRIPT_DIR%..\pom.xml" (
    set "PROJECT_DIR=%SCRIPT_DIR%.."
) else if exist "%SCRIPT_DIR%..\Java_Source_Code\pom.xml" (
    set "PROJECT_DIR=%SCRIPT_DIR%..\Java_Source_Code"
) else (
    echo [ERROR] Could not locate pom.xml. Run this script from Java_Source_Code\scripts or Windows_Application.
    exit /b 1
)

pushd "%PROJECT_DIR%"

where mvn >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Apache Maven (mvn) is not on PATH. Install Maven or add its bin folder to PATH.
    popd
    exit /b 1
)

where jpackage >nul 2>&1
if errorlevel 1 (
    echo [ERROR] jpackage is not on PATH. Ensure JDK 17+ bin folder is on PATH.
    popd
    exit /b 1
)

echo [1/3] Building shaded JAR with Maven...
call mvn clean package
if errorlevel 1 (
    echo [ERROR] Maven build failed.
    popd
    exit /b 1
)

echo [2/3] Preparing jpackage input folder...
if exist "dist" rmdir /s /q "dist"
if exist "target\jpackage-input" rmdir /s /q "target\jpackage-input"
mkdir "target\jpackage-input"
mkdir "dist"
copy /y "target\ComplaintBookingManagement-1.0-SNAPSHOT.jar" "target\jpackage-input\cbms.jar" >nul

echo [3/3] Creating self-contained Windows app (CBMS.exe)...
jpackage ^
  --type app-image ^
  --name CBMS ^
  --input "target\jpackage-input" ^
  --main-jar cbms.jar ^
  --main-class view.MainDashboard ^
  --dest "dist" ^
  --java-options "--enable-native-access=ALL-UNNAMED"

if errorlevel 1 (
    echo [ERROR] jpackage failed.
    popd
    exit /b 1
)

if exist "cbms.db" (
    copy /y "cbms.db" "dist\CBMS\cbms.db" >nul
)

echo.
echo ============================================================
echo   SUCCESS! Built: %CD%\dist\CBMS\CBMS.exe
echo   Copy the dist\CBMS folder into Windows_Application\
echo ============================================================

popd
endlocal
