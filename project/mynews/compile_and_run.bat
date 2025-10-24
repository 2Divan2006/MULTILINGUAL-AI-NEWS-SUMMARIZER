@echo off
echo Compiling MyNews Application...

REM Create lib directory for dependencies
if not exist "lib" mkdir lib

REM Download dependencies (simplified version - you'll need to download these manually)
REM For now, we'll compile without external dependencies

REM Compile Java files
javac -cp "backend" backend/*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Running application...
    java -cp "backend" NewsApp
) else (
    echo Compilation failed!
)

pause
