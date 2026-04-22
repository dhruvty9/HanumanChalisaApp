# 🔍 LOGIN ISSUE DEBUG GUIDE

## Step 1: Check Current Setup

### ✅ Files Status:
- [x] google-services.json: Present and valid
- [x] strings.xml: Web Client ID configured
- [x] LoginActivity.kt: Code looks correct
- [x] build.gradle.kts: Dependencies added

### 🔍 Common Issues:

## Step 2: Check Firebase Console

### 2.1 Authentication Enabled?
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Select your project: `hanuman-chalisa-ff256`
3. Go to **"Authentication"** → **"Sign-in method"**
4. **Google** provider should be **Enabled**
5. If not, enable it and save

### 2.2 SHA-1 Fingerprint Added?
1. In Firebase Console → **Project Settings** (gear icon)
2. **"General"** tab → Scroll down to **"Your apps"**
3. Find **Android app** (com.example.hanumanchalisaapp)
4. **SHA-1 fingerprint** should be added
5. If missing, add it

## Step 3: Check Google Cloud Console

### 3.1 Google Sign-In API Enabled?
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Select project: `hanuman-chalisa-ff256`
3. **"APIs & Services"** → **"Library"**
4. Search: **"Google Sign-In API"**
5. Should show **"Enabled"**
6. If not, click **"Enable"**

## Step 4: Test on Device

### 4.1 Real Device Required
- Google Sign-In works best on **real Android device**
- **Emulator** may have issues with Google Play Services

### 4.2 Check Logcat
Run app and check Android Studio **Logcat** for errors:
```
Filter: "LoginActivity" or "Google" or "Firebase"
```

## Step 5: Common Error Fixes

### Error: "Google sign in failed"
**Fix:**
- Check Web Client ID in strings.xml
- Verify google-services.json is correct
- Ensure SHA-1 is added in Firebase

### Error: "No matching client found"
**Fix:**
- Check package name: `com.example.hanumanchalisaapp`
- Verify SHA-1 fingerprint

### Error: "Firebase App not initialized"
**Fix:**
- google-services.json should be in `app/` folder
- Gradle sync should be successful

### Error: "Developer error"
**Fix:**
- SHA-1 fingerprint missing or incorrect
- Google Sign-In API not enabled

---

## 🔧 QUICK FIXES

### Get SHA-1 Fingerprint:
```bash
# In Android Studio terminal:
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

### Add to Firebase:
1. Copy SHA-1 from terminal
2. Paste in Firebase Console → Project Settings → Android app

---

## 📱 TEST STEPS

1. **Clean and Rebuild:**
   - Build → Clean Project
   - Build → Rebuild Project

2. **Run on Device:**
   - Connect real Android device
   - Run app

3. **Test Login:**
   - Click "Sign in with Google"
   - Select account
   - Should login successfully

---

## 🚨 IF STILL NOT WORKING

**Send me:**
1. **Logcat output** (error messages)
2. **Screenshot** of Firebase Console settings
3. **Screenshot** of Google Cloud Console APIs
4. **SHA-1 fingerprint** you added

**Let's debug together!** 🤝
