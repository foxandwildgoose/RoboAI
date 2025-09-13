@echo off
setlocal ENABLEEXTENSIONS
REM Move to project root (from scripts\win)
pushd "%~dp0\..\.."

REM Detect gradle command
set "GRADLE_CMD="
if exist "%CD%\gradlew.bat" set "GRADLE_CMD=%CD%\gradlew.bat"

where gradle >nul 2>&1
if "%GRADLE_CMD%"=="" if not errorlevel 1 set "GRADLE_CMD=gradle"

if "%GRADLE_CMD%"=="" (
  echo [ERROR] Gradle not found. Use IntelliJ: Gradle -> bootRun, or install Gradle.
  popd
  exit /b 2
)
call "%GRADLE_CMD%" bootRun -Dspring.profiles.active=local-roboai %*
popd
