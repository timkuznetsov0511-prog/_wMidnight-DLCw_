@echo off
chcp 65001 >nul
title Midnight DLC Builder
echo =====================================
echo       MIDNIGHT DLC - BUILD
echo =====================================
echo Требуется Java 21 и Gradle 8.14+
echo.
gradle build
if errorlevel 1 (
  echo.
  echo Сборка не удалась. Проверь Java 21 и Gradle.
) else (
  echo.
  echo Готово! JAR находится в build\libs\
)
pause
