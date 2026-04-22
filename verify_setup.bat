@echo off
echo ===========================================
echo    GOOGLE SIGN-IN SETUP VERIFICATION
echo ===========================================
echo.

echo Checking google-services.json...
if exist "app\google-services.json" (
    echo ✅ google-services.json found
    findstr /C:"project_id" app\google-services.json >nul
    if %errorlevel%==0 (
        echo ✅ google-services.json appears valid
    ) else (
        echo ❌ google-services.json may be placeholder
    )
) else (
    echo ❌ google-services.json missing
)
echo.

echo Checking strings.xml...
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

echo Checking LoginActivity...
if exist "app\src\main\java\com\example\hanumanchalisaapp\LoginActivity.kt" (
    echo ✅ LoginActivity.kt found
) else (
    echo ❌ LoginActivity.kt missing
)
echo.

echo ===========================================
echo    SETUP SUMMARY
echo ===========================================
echo.
echo If all checks are ✅, you're ready to test!
echo If any ❌, follow the setup guide.
echo.
echo Next: Build and test the app
echo.
pause
