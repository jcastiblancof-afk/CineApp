@echo off
REM ====================================================
REM   CINEX - Entrega 1 (Mostrador) - consola
REM   Doble clic para compilar y ejecutar
REM ====================================================
cd /d "%~dp0entrega1\src"
echo Compilando Entrega 1...
javac -encoding UTF-8 *.java
if errorlevel 1 (
    echo.
    echo [ERROR] Fallo la compilacion. Revisa los mensajes de arriba.
    pause
    exit /b
)
echo Compilacion OK. Ejecutando...
echo.
java Main
echo.
echo ====================================================
echo   Programa terminado.
echo ====================================================
pause
