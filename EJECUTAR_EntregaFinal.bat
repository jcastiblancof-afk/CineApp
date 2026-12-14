@echo off
REM ====================================================
REM   CINEX - Entrega Final (AppLab) - interfaz grafica
REM   Doble clic para compilar y abrir la ventana
REM ====================================================
cd /d "%~dp0entregafinal"
echo Compilando Entrega Final (GUI)...

REM Compila todas las clases de todos los paquetes
dir /s /b src\*.java > _sources.txt
javac -encoding UTF-8 -cp "lib\flatlaf-3.4.1.jar" -d src @_sources.txt
del _sources.txt

if errorlevel 1 (
    echo.
    echo [ERROR] Fallo la compilacion. Revisa los mensajes de arriba.
    pause
    exit /b
)
echo Compilacion OK. Abriendo la aplicacion...
echo (La ventana de CINEX deberia aparecer en unos segundos)
echo.
java -cp "src;lib\flatlaf-3.4.1.jar" app.Main
echo.
echo ====================================================
echo   Aplicacion cerrada.
echo ====================================================
pause
