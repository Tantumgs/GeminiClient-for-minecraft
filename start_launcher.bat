@echo off
set "JAVA_HOME=C:\Users\HP\.gradle\jdks\eclipse_adoptium-17-amd64-windows.2"
set "Path=%JAVA_HOME%\bin;%Path%"

if not exist Launcher.class (
    echo Compiling Launcher...
    javac Launcher.java
)

echo Starting Launcher...
start javaw Launcher
exit
