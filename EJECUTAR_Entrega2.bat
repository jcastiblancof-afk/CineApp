@echo off
REM ====================================================
REM   CINEX - Entrega 2 (Catalogo) - consola
REM   Doble clic para compilar y ejecutar
REM ====================================================
cd /d "%~dp0entrega2\src"
echo Compilando Entrega 2...
javac -encoding UTF-8 app\Main.java modelo\*.java servicio\Taquilla.java
if errorlevel 1 (
    echo.
    echo [ERROR] Fallo la compilacion. Revisa los mensajes de arriba.
    pause
    exit /b
)
echo Compilacion OK. Ejecutando...
echo.
java app.Main
echo.
echo ====================================================
echo   Programa terminado.
echo ====================================================
pause
