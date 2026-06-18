@echo off
powershell -ExecutionPolicy Bypass -File "%~dp0scripts\deploy.ps1" -Server root@123.56.108.167 -Auto
pause
