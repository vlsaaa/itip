@ECHO OFF
SETLOCAL
SET "DIR=%~dp0"
CALL "%DIR%..\lab01-maven\mvnw.cmd" -f "%DIR%pom.xml" %*
ENDLOCAL
