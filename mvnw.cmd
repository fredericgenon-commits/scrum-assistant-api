@echo off
setlocal

set MAVEN_PROJECTBASEDIR=%~dp0
set MAVEN_WRAPPER_PROPERTIES=%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.properties
set MAVEN_HOME=%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven
set MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd

if exist "%MAVEN_CMD%" goto execute

echo Downloading Maven...
for /f "tokens=1,* delims==" %%a in ('findstr "distributionUrl" "%MAVEN_WRAPPER_PROPERTIES%"') do set DIST_URL=%%b

set DIST_FILE=%MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-dist.zip
if not exist "%MAVEN_HOME%" mkdir "%MAVEN_HOME%"

powershell -Command "Invoke-WebRequest -Uri '%DIST_URL%' -OutFile '%DIST_FILE%'"
powershell -Command "Expand-Archive -Path '%DIST_FILE%' -DestinationPath '%MAVEN_HOME%' -Force"

for /d %%i in ("%MAVEN_HOME%\apache-maven-*") do (
    xcopy /s /e /y "%%i\*" "%MAVEN_HOME%\" >nul
    rmdir /s /q "%%i"
)
del /f "%DIST_FILE%"

:execute
"%MAVEN_CMD%" %*
