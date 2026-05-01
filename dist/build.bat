REM =========================================================
REM OnSite - Emergency Routing System
REM Robust JavaFX Batch Runner (CS Mini Project)
REM =========================================================

@echo off
cls
setlocal enabledelayedexpansion

REM ===============================
REM PROJECT ROOT
REM ===============================
cd /d %~dp0
cd ..

REM ===============================
REM JAVAFX CONFIG
REM ===============================
set USE_JAVAFX=true
set JAVAFX_HOME=.\lib\javafx-sdk-26
set JAVAFX_MODULES=javafx.controls,javafx.fxml,javafx.swing,javafx.graphics

set JAVAFX_ARGS=
if "%USE_JAVAFX%"=="true" (
    set JAVAFX_ARGS=--module-path %JAVAFX_HOME%\lib --add-modules %JAVAFX_MODULES% --enable-native-access=javafx.graphics
)

echo ======================================
echo        OnSite Launcher Starting
echo ======================================
echo.

REM ===============================
REM CHECK JAVA VERSION
REM ===============================
echo Checking Java installation...
java -version
IF %ERRORLEVEL% NEQ 0 (
    set ERRMSG=Java is not installed or not added to PATH
    GOTO ERROR
)

echo.
echo JavaFX Config:
echo %JAVAFX_ARGS%
echo.

pause

REM ===============================
REM PROJECT PATHS
REM ===============================
set PRAC_BIN=.\bin
set PRAC_LIB=.\lib

REM ===============================
REM VALIDATION
REM ===============================
echo Validating project structure...

if not exist "%PRAC_BIN%" (
    set ERRMSG=Bin folder not found
    GOTO ERROR
)

if not exist "%JAVAFX_HOME%" (
    set ERRMSG=JavaFX SDK not found in lib folder
    GOTO ERROR
)

REM ===============================
REM RUN APPLICATION
REM ===============================
:RUN
echo ~~~ Running OnSite Application ~~~

java %JAVAFX_ARGS% -cp %PRAC_BIN% app.Main

IF %ERRORLEVEL% NEQ 0 (
    set ERRMSG=Application crashed or failed to start
    GOTO ERROR
)

GOTO END

REM ===============================
REM ERROR HANDLING
REM ===============================
:ERROR
echo.
echo ======================================
echo        ❌ ERROR OCCURRED
echo ======================================
echo %ERRMSG%
echo.
echo Check:
echo - Java installation
echo - JavaFX lib folder
echo - bin folder (compiled classes)
echo.
pause
exit /b

REM ===============================
REM CLEAN EXIT
REM ===============================
:END
echo.
echo ======================================
echo        Application Closed
echo ======================================
pause
endlocal