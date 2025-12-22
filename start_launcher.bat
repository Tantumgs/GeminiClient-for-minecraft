@echo off
echo Debug Mode Started...

set "JAVA_HOME=C:\Users\HP\.gradle\jdks\eclipse_adoptium-17-amd64-windows.2"
set "Path=%JAVA_HOME%\bin;%Path%"

echo Checking Java version...
java -version
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java not found at %JAVA_HOME%
    echo Please check the path.
    pause
    exit
)

REM Удаляем старый класс, чтобы перекомпилировать
if exist Launcher.class del Launcher.class

echo Compiling Launcher.java...
javac -encoding UTF-8 Launcher.java
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Compilation failed!
    pause
    exit
)

echo Starting Launcher...
start javaw Launcher
exit
