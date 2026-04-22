# 🆘 TROUBLESHOOTING & FAQ GUIDE

## Common Issues & Solutions

### 1. **Build Fails with "compileSdk not found"**

**Error Message:**
```
Android resource linking failed
compileSdk 34 is not installed
```

**Solution:**
```bash
# Option A: Install SDK 34
# In Android Studio: Tools → SDK Manager → SDK Platforms → API 34 → Install

# Option B: Use available SDK (if installed)
# Edit app/build.gradle.kts:
compileSdk = 33  # or your available SDK
```

---

### 2. **Gradle Sync Fails**

**Error Message:**
```
Gradle sync failed
Failed to resolve dependency...
```

**Solution:**
```bash
# Clean and sync
./gradlew.bat clean

# Sync Gradle in Android Studio
# File → Sync Now

# Or from command line
./gradlew.bat --refresh-dependencies
```

---

### 3. **GSON Dependency Conflicts**

**Error Message:**
```
Duplicate class com.google.gson.Gson found
```

**Solution:**
✅ **Already Fixed in your project!**

The malformed GSON dependency has been removed. Your project now has:
```kotlin
// Only this one, which is correct:
implementation("com.google.code.gson:gson:2.10.1")
```

---

### 4. **Firebase Configuration Error**

**Error Message:**
```
google-services.json not found
```

**Solution:**
1. ✅ Your `google-services.json` is present
2. Verify location: `app/google-services.json`
3. Run `gradle clean build`
4. If still failing:
   ```bash
   ./gradlew.bat clean
   ./gradlew.bat :app:compileDebugGoogleServices
   ```

---

### 5. **Activity Not Found Error**

**Error Message:**
```
android.content.ActivityNotFoundException: 
Unable to find explicit activity class
```

**Solution:**
1. Check `AndroidManifest.xml` - all 14 activities are registered ✅
2. Verify activity class names match exactly
3. Rebuild project: `Ctrl+F9`
4. Run `./gradlew.bat clean build`

---

### 6. **Resource Not Found**

**Error Message:**
```
error: resource android:drawable/ic_menu not found
```

**Solution:**
```bash
# Rebuild and regenerate R.java
./gradlew.bat clean build

# Or in Android Studio:
Build → Clean Project
Build → Rebuild Project
```

---

### 7. **Import Issues**

**Error Message:**
```
error: package androidx.appcompat.app does not exist
```

**Solution:**
```bash
# Invalidate caches
File → Invalidate Caches → Invalidate and Restart

# Or command line
./gradlew.bat clean build --refresh-dependencies
```

---

### 8. **WhatsApp Sticker Integration Not Working**

**Error Message:**
```
WhatsApp not installed
```

**Solution:**
1. Install WhatsApp on test device
2. The app will work on devices without WhatsApp (graceful fallback)
3. Code handles exception properly in `StickerActivity.kt`

---

### 9. **Firebase Auth Not Working**

**Error Message:**
```
FirebaseApp.initializeApp() failed
```

**Solution:**
1. ✅ `google-services.json` is properly configured
2. Run `./gradlew.bat clean build`
3. Ensure you have internet connection
4. Check Firebase console for project settings

---

### 10. **Retrofit API Calls Fail**

**Error Message:**
```
Connection refused: api.example.com
```

**Solution:**
1. Update base URL in `Retrofitinstance.kt`:
   ```kotlin
   .baseUrl("https://your-actual-api.com/")
   ```
2. Ensure backend server is running
3. Check network connectivity
4. Verify API endpoint exists

---

## ❓ Frequently Asked Questions

### Q1: Can I build without Firebase?
**A:** No, Firebase Auth is integrated. However, you can comment it out for testing:
```kotlin
// In LoginActivity.kt, comment FirebaseAuth lines
// auth = FirebaseAuth.getInstance()
```

### Q2: What if I don't have SDK 34?
**A:** Use any available SDK:
```kotlin
compileSdk = 33  // or 32, 31, etc.
```

### Q3: Can I reduce APK size?
**A:** Yes, enable minification:
```kotlin
// In app/build.gradle.kts
release {
    isMinifyEnabled = true  // Change to true
    proguardFiles(...)
}
```

### Q4: How to test on older devices?
**A:** Minimum API is 29 (Android 10). Test device must be API 29+

### Q5: Where to add audio files?
**A:** Create `app/src/main/assets/audio/` and add files there:
```kotlin
val audioPath = "audio/bhajan1.mp3"
```

### Q6: How to change app name?
**A:** Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">Your New App Name</string>
```

### Q7: How to change app icon?
**A:** Replace files in `app/src/main/res/mipmap-*/ic_launcher.png`

### Q8: How to add new Bhajan?
**A:** Edit `BhajanData.kt` and add:
```kotlin
7 -> if (isHindi) YOUR_BHAJAN_HI else YOUR_BHAJAN_EN
```

### Q9: How to modify colors?
**A:** Edit `app/src/main/res/values/colors.xml`:
```xml
<color name="saffron_orange">#FF6600</color>
```

### Q10: Can I test without device?
**A:** Yes, use Android Emulator:
```bash
# In Android Studio: AVD Manager → Create Virtual Device
```

---

## 🔧 Useful Commands Cheat Sheet

```bash
# Clean everything
./gradlew.bat clean

# Full build with tests
./gradlew.bat build

# Debug APK only
./gradlew.bat assembleDebug

# Release APK only
./gradlew.bat assembleRelease

# Install on device
./gradlew.bat installDebug

# Run app (requires device/emulator)
./gradlew.bat installDebug
adb shell am start -n com.example.hanumanchalisaapp/.MainActivity

# Check for lint issues
./gradlew.bat lint

# Generate app bundle (for Play Store)
./gradlew.bat bundleRelease

# Run specific tests
./gradlew.bat testDebugUnitTest

# View dependencies
./gradlew.bat dependencies

# Build without Gradle wrapper (if installed)
gradle clean build
```

---

## 📱 Testing on Real Device

### Step 1: Enable Developer Mode
1. Settings → About Phone → Build Number (tap 7 times)
2. Settings → Developer Options → USB Debugging (Enable)

### Step 2: Connect Device
```bash
adb devices
# Should show your device
```

### Step 3: Install App
```bash
./gradlew.bat installDebug
```

### Step 4: Run App
```bash
adb shell am start -n com.example.hanumanchalisaapp/.SplashActivity
```

---

## 📊 Performance Optimization Tips

1. **Reduce Image Size:**
   - Use WebP format for drawables
   - Compress images before adding

2. **Enable ProGuard:**
   ```kotlin
   isMinifyEnabled = true
   ```

3. **Use View Binding:**
   - ✅ Already implemented in your project

4. **Optimize Layouts:**
   - Use `merge` tags in layouts
   - Avoid nested layouts

5. **Lazy Load Data:**
   - Load images with Glide (already implemented)
   - Use pagination for lists

---

## 🔍 Debug Tips

### Enable Verbose Logging
```bash
adb logcat -v threadtime | grep hanuman
```

### View Crash Logs
```bash
./gradlew.bat logcat
```

### Android Studio Debugger
1. Set breakpoints (click line number)
2. Run in debug mode (Shift+F9)
3. Step through code (F10/F11)
4. View variables (Variables tab)

---

## 📚 Helpful Resources

- **Android Documentation:** https://developer.android.com
- **Firebase Docs:** https://firebase.google.com/docs
- **Retrofit Guide:** https://square.github.io/retrofit/
- **Material Design:** https://material.io/design
- **Stack Overflow:** https://stackoverflow.com/questions/tagged/android
- **Kotlin Docs:** https://kotlinlang.org/docs

---

## ✅ Verification Checklist

Before considering build "complete":

- [ ] Project syncs without errors
- [ ] No Gradle sync failures
- [ ] All imports resolve
- [ ] All resources found
- [ ] Manifest valid
- [ ] Can build APK successfully
- [ ] APK installs on device
- [ ] App launches without crash
- [ ] All screens navigate properly
- [ ] Language switching works

---

## 🎯 Success Indicators

Your project is working correctly when:

✅ **Build completes without errors**
```
BUILD SUCCESSFUL in 45s
```

✅ **APK is created**
```
app/build/outputs/apk/debug/app-debug.apk
```

✅ **App installs on device**
```
com.example.hanumanchalisaapp installed
```

✅ **Splash screen displays**
```
Animation plays for 2.5 seconds
```

✅ **Login screen appears**
```
Login options visible (Phone + Google)
```

---

## 📞 When to Seek Help

If you still face issues after trying solutions:

1. Check Android Studio Logcat for error messages
2. Search error message on Stack Overflow
3. Review Firebase console
4. Check project structure matches this guide
5. Verify all file paths are correct

---

**Last Updated:** April 22, 2026  
**Version:** 1.0  
**Status:** ✅ CURRENT

**Remember:** Most issues are solvable with `./gradlew.bat clean build`!

