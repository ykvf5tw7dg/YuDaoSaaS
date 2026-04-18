@echo off
chcp 65001 >nul
REM 必须在父工程根目录执行 Maven，才能解析 yudao-module-bpm、yudao-module-crm、yudao-module-pay、yudao-module-mp、yudao-module-erp、yudao-module-mall（product/promotion/trade/statistics）等同仓库模块
cd /d "%~dp0.."
echo Working directory: %CD%
mvn clean package -pl yudao-server -am -DskipTests %*
if errorlevel 1 exit /b 1
echo OK: jar at yudao-server\target\yudao-server.jar
exit /b 0
