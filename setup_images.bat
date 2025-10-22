@echo off
echo Android Image Viewer - Image Setup Helper
echo ========================================
echo.
echo This script helps you add real images to your Android app.
echo.
echo STEP 1: Download images from:
echo   - Unsplash.com (free, high-quality)
echo   - Pexels.com (free stock photos)
echo   - Pixabay.com (free images)
echo.
echo STEP 2: Save images to: %~dp0app\src\main\res\drawable\
echo   Recommended names: nature1.jpg, nature2.jpg, nature3.jpg
echo.
echo STEP 3: After adding images, update MainActivity.kt:
echo   Replace the image array with your new image names
echo.
echo Current drawable folder contents:
dir "%~dp0app\src\main\res\drawable\*.jpg" "%~dp0app\src\main\res\drawable\*.jpeg" "%~dp0app\src\main\res\drawable\*.png" 2>nul
echo.
echo Press any key to continue...
pause >nul
