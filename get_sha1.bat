@echo off
echo ===========================================
echo    GETTING SHA-1 FINGERPRINT
echo ===========================================
echo.

echo Trying to get SHA-1 fingerprint...
echo.

REM Try to find keytool in Android Studio
set "KEYTOOL_PATH=%ProgramFiles%\Android\Android Studio\jre\bin\keytool.exe"
if exist "%KEYTOOL_PATH%" (
    echo Found keytool in Android Studio JRE
    "%KEYTOOL_PATH%" -list -v -keystore "%USERPROFILE%\.android\debug.keystore" -alias androiddebugkey -storepass android -keypass android 2>nul
    goto :success
)

REM Try to find keytool in system PATH
keytool -list -v -keystore "%USERPROFILE%\.android\debug.keystore" -alias androiddebugkey -storepass android -keypass android 2>nul
if %errorlevel%==0 goto :success

REM Try alternative keystore location
echo.
echo Trying alternative keystore location...
keytool -list -v -keystore "C:\Users\%USERNAME%\.android\debug.keystore" -alias androiddebugkey -storepass android -keypass android 2>nul
if %errorlevel%==0 goto :success

REM If all methods fail
echo.
echo ❌ Could not get SHA-1 fingerprint automatically
echo.
echo MANUAL METHODS:
echo 1. Android Studio → File → Settings → Experimental → Developer Options
echo 2. Copy SHA-1 from there
echo 3. Or use: ./gradlew signingReport in terminal
echo.
goto :end

:success
echo.
echo ✅ SHA-1 fingerprint obtained successfully!
echo Copy the SHA-1 value and add it to Firebase Console
echo.

:end
echo ===========================================
echo    NEXT STEPS
echo ===========================================
echo.
echo 1. Copy SHA-1 value from above
echo 2. Go to Firebase Console
echo 3. Project Settings → General → Android app
echo 4. Paste SHA-1 in the field
echo 5. Save and test the app
echo.
pause
