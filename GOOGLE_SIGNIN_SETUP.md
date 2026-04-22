# 🚀 GOOGLE SIGN-IN SETUP GUIDE

## Step 1: Firebase Console Setup

### 1.1 Create Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click "Create a project" or "Add project"
3. Enter project name: `HanumanChalisaApp`
4. Enable Google Analytics (optional)
5. Choose Google Analytics account
6. Click "Create project"

### 1.2 Add Android App
1. Click the Android icon to add Android app
2. Package name: `com.example.hanumanchalisaapp`
3. App nickname: `Hanuman Chalisa App`
4. Click "Register app"
5. Download `google-services.json`
6. Click "Next" (skip the rest for now)

## Step 2: Google Cloud Console Setup

### 2.1 Enable Google Sign-In API
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Select your Firebase project
3. Go to "APIs & Services" → "Library"
4. Search for "Google Sign-In API"
5. Click "Enable"

### 2.2 Create OAuth 2.0 Client ID
1. Go to "APIs & Services" → "Credentials"
2. Click "Create Credentials" → "OAuth 2.0 Client ID"
3. Application type: "Web application"
4. Name: "Web client (auto created by Google Service)"
5. Click "Create"
6. **Copy the Client ID** (this is your `default_web_client_id`)

## Step 3: Update App Files

### 3.1 Replace google-services.json
1. Replace the placeholder `google-services.json` in `app/` folder with your downloaded file

### 3.2 Update strings.xml
1. Open `app/src/main/res/values/strings.xml`
2. Replace `YOUR_WEB_CLIENT_ID_HERE` with your actual Web Client ID from step 2.2

```xml
<string name="default_web_client_id">YOUR_ACTUAL_WEB_CLIENT_ID</string>
```

## Step 4: Enable Authentication in Firebase

### 4.1 Enable Google Sign-In
1. Go back to Firebase Console
2. Go to "Authentication" → "Sign-in method"
3. Click on "Google"
4. Enable it
5. Add your project support email
6. Click "Save"

## Step 5: Test the App

### 5.1 Build and Run
1. Sync Gradle files
2. Build the app
3. Run on device/emulator
4. Test Google Sign-In

---

## 🔧 TROUBLESHOOTING

### Error: "Google sign in failed"
- Check if `google-services.json` is correct
- Verify `default_web_client_id` in strings.xml
- Make sure Google Sign-In API is enabled in Cloud Console

### Error: "No matching client found"
- Check package name in Firebase Console matches: `com.example.hanumanchalisaapp`
- Verify SHA-1 fingerprint is added (if required)

### Error: "Firebase App not initialized"
- Make sure `google-services.json` is in the correct location: `app/google-services.json`

---

## 📱 APP FLOW

```
Splash Screen → Login Screen → Google Sign-In → Main App
     ↓              ↓              ↓              ↓
   2.5 sec       Login UI      Auth Success   HanumanChalisaActivity
```

---

## 🎯 FEATURES IMPLEMENTED

✅ **Splash Screen** - Shows for 2.5 seconds
✅ **Login Screen** - Beautiful UI with Google Sign-In
✅ **Google Authentication** - Firebase Auth integration
✅ **Auto Login** - Skips login if already signed in
✅ **Guest Mode** - "Continue as Guest" option
✅ **Error Handling** - Toast messages for errors
✅ **Session Management** - Persistent login state

---

## 🔑 IMPORTANT NOTES

1. **Web Client ID**: This is different from Android Client ID
2. **google-services.json**: Never commit this file to version control
3. **SHA-1 Fingerprint**: May be required for release builds
4. **Testing**: Test on real device for Google Sign-In

---

## 🚀 READY TO TEST!

Once you complete the setup:
1. Replace `google-services.json`
2. Update `strings.xml` with Web Client ID
3. Build and run the app
4. Test Google Sign-In flow

**Happy coding! 🕉️**
