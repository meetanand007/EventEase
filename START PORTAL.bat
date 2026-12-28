@echo off
setlocal
cd /d "%~dp0frontend"
if not exist node_modules (
  echo Installing frontend dependencies...
  call npm install
  if errorlevel 1 goto install_failed
)
echo Starting EventEase Angular frontend...
start "EventEase frontend" /D "%~dp0frontend" cmd.exe /k "set NG_CLI_ANALYTICS=false && npm start"
for /L %%i in (1,1,60) do (
  curl.exe --silent --fail http://127.0.0.1:4200/ -o NUL && goto open_portal
  timeout /t 1 /nobreak >nul
)
echo The server is taking longer than expected. Check the frontend terminal.
pause
exit /b 1
:open_portal
start "" "http://localhost:4200/"
exit /b 0
:install_failed
echo Dependency installation failed. Check Node.js and npm.
pause
exit /b 1
