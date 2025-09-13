
@echo off
setlocal ENABLEEXTENSIONS
REM Always project root
pushd "%~dp0\..\.."

REM Check mysql client
where mysql >nul 2>&1
if errorlevel 1 (
  echo [ERROR] 'mysql' client not found in PATH.
  echo        Add MySQL bin to PATH or use absolute path, e.g.:
  echo        "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
  popd
  exit /b 1
)

REM Preserve original MYSQL_PWD
set "ORIG_MYSQL_PWD=%MYSQL_PWD%"

REM 1) Ask root password
set /p MYSQL_ROOT_PW=Enter MySQL root password: 

REM 2) Use MYSQL_PWD for safety
set "MYSQL_PWD=%MYSQL_ROOT_PW%"
mysql -u root -h 127.0.0.1 -P 3306 < scripts\full_reset.sql
IF ERRORLEVEL 1 (
  echo [ERROR] full_reset.sql failed (path or permission issue)
  set "MYSQL_PWD=%ORIG_MYSQL_PWD%"
  popd
  exit /b 1
)

REM 3) Seed demo
mysql -u root -h 127.0.0.1 -P 3306 roboai_mvc < scripts\seed_demo.sql
IF ERRORLEVEL 1 (
  echo [ERROR] seed_demo.sql failed (path or permission issue)
  set "MYSQL_PWD=%ORIG_MYSQL_PWD%"
  popd
  exit /b 1
)

REM 4) Test login as 'roboai'
set "MYSQL_PWD=StrongPassword!123"
mysql -u roboai -h 127.0.0.1 -P 3306 roboai_mvc -e "SELECT 1;"
IF ERRORLEVEL 1 (
  echo [ERROR] Login test failed. Check grants or password.
  set "MYSQL_PWD=%ORIG_MYSQL_PWD%"
  popd
  exit /b 1
)

REM Restore and exit
set "MYSQL_PWD=%ORIG_MYSQL_PWD%"
echo [OK] Database and user are ready.
popd
