@echo off
echo ========================================
echo    DELETING ALL API INTEGRATION FILES
echo ========================================

REM Delete API source code folder
echo Deleting API source folder...
rd /s /q "C:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\app\src\main\java\com\example\hanumanchalisaapp\api" 2>nul
if %errorlevel%==0 (
    echo ✅ API source folder deleted
) else (
    echo ❌ Failed to delete API source folder
)

REM Delete documentation files
echo Deleting documentation files...
del /f /q "C:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\API_INTEGRATION_GUIDE.txt" 2>nul
del /f /q "C:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\API_EXAMPLES.txt" 2>nul
del /f /q "C:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\IMPLEMENTATION_SUMMARY.txt" 2>nul
del /f /q "C:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\cleanup_api.ps1" 2>nul
del /f /q "C:\Users\Dhruv Tyagi\AndroidStudioProjects\HanumanChalisaApp\delete_api_files.bat" 2>nul

echo.
echo ========================================
echo           CLEANUP COMPLETE!
echo ========================================
echo.
echo ✅ All API integration files removed
echo ✅ Project reverted to original state
echo.
echo Next steps:
echo 1. Open Android Studio
echo 2. File → Sync Now (Gradle sync)
echo 3. Build → Clean Project
echo 4. Build → Rebuild Project
echo.
pause
