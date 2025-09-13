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

set /p MYSQL_ROOT_PW=Enter MySQL root password: 
set "MYSQL_ROOT_PASSWORD=%MYSQL_ROOT_PW%"
call "%GRADLE_CMD%" bootRun -Dspring.profiles.active=local-root -DMYSQL_ROOT_PASSWORD=%MYSQL_ROOT_PASSWORD% %*
popd
