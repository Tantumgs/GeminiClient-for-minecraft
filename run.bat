@echo off
echo Starting Gemini Client...

set "JAVA_HOME=C:\Users\HP\.gradle\jdks\eclipse_adoptium-17-amd64-windows.2"
set "Path=%JAVA_HOME%\bin;%Path%"

set USERNAME=%1
if "%USERNAME%"=="" set USERNAME=Player

set SERVER_IP=%2
if "%SERVER_IP%"=="" set SERVER_IP=NONE

echo Launching as user: %USERNAME%

set ARGS=--username %USERNAME%

if NOT "%SERVER_IP%"=="NONE" (
    echo Auto-connecting to: %SERVER_IP%
    set ARGS=%ARGS% --server %SERVER_IP%
)

REM Добавляем JVM аргументы для отключения проверок
REM -Dminecraft.api.env=staging иногда помогает обойти блокировки
REM Но самое главное - просто запустить клиент.

call gradlew.bat runClient --args="%ARGS%"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Error occurred! See above for details.
    pause
)
