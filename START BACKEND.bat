@echo off
setlocal
cd /d "%~dp0backend"
echo Starting the EventEase API on port 8080...
where mvn >nul 2>nul
if errorlevel 1 (
  echo Maven is required. Install Apache Maven and add it to PATH.
  pause
  exit /b 1
)
call mvn spring-boot:run
echo.
echo The API has stopped. Review any error above.
pause
