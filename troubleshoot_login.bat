@echo off
echo ===========================================
echo    LOGIN ISSUE TROUBLESHOOTER
echo ===========================================
echo.

echo Checking essential files...
echo.

REM Check google-services.json
if exist "app\google-services.json" (
    echo ✅ google-services.json found
    findstr /C:"project_id" app\google-services.json >nul
    if %errorlevel%==0 (
        echo ✅ google-services.json appears valid
    ) else (
        echo ❌ google-services.json may be corrupted
    )
) else (
    echo ❌ google-services.json missing
)

echo.

REM Check strings.xml
if exist "app\src\main\res\values\strings.xml" (
    echo ✅ strings.xml found
    findstr /C:"default_web_client_id" app\src\main\res\values\strings.xml >nul
    if %errorlevel%==0 (
        findstr /C:"YOUR_WEB_CLIENT_ID" app\src\main\res\values\strings.xml >nul
        if %errorlevel%==0 (
            echo ❌ Web Client ID still placeholder
        ) else (
            echo ✅ Web Client ID appears configured
        )
    ) else (
        echo ❌ default_web_client_id string missing
    )
) else (
    echo ❌ strings.xml missing
)

echo.

REM Check LoginActivity
if exist "app\src\main\java\com\example\hanumanchalisaapp\LoginActivity.kt" (
    echo ✅ LoginActivity.kt found
) else (
    echo ❌ LoginActivity.kt missing
)

echo.

echo ===========================================
echo    NEXT STEPS TO FIX LOGIN
echo ===========================================
echo.
echo 1. Add SHA-1 fingerprint to Firebase Console
echo 2. Enable Google Sign-In API in Google Cloud Console
echo 3. Test on real Android device (not emulator)
echo 4. Check Logcat for detailed error messages
echo.
echo For detailed guide, see: LOGIN_DEBUG_GUIDE.md
echo.
pause
