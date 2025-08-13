@echo off
echo =======================================
echo   Compiling Zoo Management System
echo =======================================

:: Create output folder if it doesn't exist
if not exist out mkdir out

:: Compile Java files (adjust src\MainMenu.java if needed)
javac -cp ".;lib\sqlite-jdbc-3.42.0.0.jar" -d out src\*.java

if %errorlevel% neq 0 (
    echo ❌ Compilation failed!
    pause
    exit /b %errorlevel%
)

echo ✅ Compilation successful!
pause
