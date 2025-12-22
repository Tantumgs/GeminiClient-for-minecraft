@echo off
echo Starting Gemini Client...
call gradlew.bat runClient
if %ERRORLEVEL% NEQ 0 (
    echo.
    echoError occurred! See above for details.
    pause
)
