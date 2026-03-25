@echo off
chcp 65001 >nul
echo ========================================
echo   汽车租赁系统 - 一键启动脚本
echo ========================================
echo.

echo 正在启动 MySQL 服务...
sc query MySQL80 | find "STATE" | find "RUNNING" >nul
if %errorlevel% neq 0 (
    net start MySQL80
    if %errorlevel% neq 0 (
        echo 警告: MySQL 服务启动失败，请手动检查 MySQL 服务。
    ) else (
        echo MySQL 服务启动成功。
    )
) else (
    echo MySQL 服务已在运行。
)
echo.

echo 等待 MySQL 初始化 (5秒)...
timeout /t 5 /nobreak > nul
echo.

echo 正在启动后端服务...
start "Car Rental Backend" cmd /k "cd /d %~dp0car-rental-backend && echo 启动 Spring Boot 后端... && mvn spring-boot:run"
echo.

echo 正在启动前端服务...
start "Car Rental Frontend" cmd /k "cd /d %~dp0car-rental-frontend && echo 启动 Vue.js 前端... && npm run dev"
echo.

echo ========================================
echo   启动完成！
echo   - 后端: http://localhost:8080/api
echo   - 前端: http://localhost:5174
echo ========================================
echo.
echo 按任意键关闭此窗口...
pause > nul