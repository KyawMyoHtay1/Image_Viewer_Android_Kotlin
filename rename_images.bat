@echo off
echo Renaming image files to follow Android naming conventions...
echo.

cd /d "%~dp0app\src\main\res\drawable"

if exist "download (1).jpeg" ren "download (1).jpeg" "download_1.jpeg"
if exist "download (2).jpeg" ren "download (2).jpeg" "download_2.jpeg"
if exist "download (3).jpeg" ren "download (3).jpeg" "download_3.jpeg"
if exist "download (4).jpeg" ren "download (4).jpeg" "download_4.jpeg"
if exist "download (5).jpeg" ren "download (5).jpeg" "download_5.jpeg"
if exist "download (6).jpeg" ren "download (6).jpeg" "download_6.jpeg"
if exist "download (7).jpeg" ren "download (7).jpeg" "download_7.jpeg"
if exist "download (8).jpeg" ren "download (8).jpeg" "download_8.jpeg"

echo Files renamed successfully!
echo.
echo Current image files:
dir *.jpeg *.jpg
echo.
pause
