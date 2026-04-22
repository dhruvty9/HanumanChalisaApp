# ✅ GOOGLE SIGN-IN SETUP CHECKLIST

## Client ID मिलने के बाद ये करें:

### 1. 📝 strings.xml Update
- [ ] `app/src/main/res/values/strings.xml` खोलें
- [ ] `default_web_client_id` find करें
- [ ] `YOUR_WEB_CLIENT_ID_HERE` replace करें actual Client ID से
- [ ] Save करें file

### 2. 📁 google-services.json Replace
- [ ] Firebase से download किया `google-services.json`
- [ ] `app/` folder में existing file delete करें
- [ ] New file paste करें
- [ ] File name same होना चाहिए: `google-services.json`

### 3. 🔄 Gradle Sync
- [ ] Android Studio में "Sync Now" click करें
- [ ] Wait करें complete होने तक
- [ ] कोई error ना आए

### 4. 🏗️ Build Project
- [ ] Build → Clean Project
- [ ] Build → Rebuild Project
- [ ] कोई compilation error ना आए

### 5. 📱 Test App
- [ ] Run करें app को
- [ ] Login screen आए
- [ ] Google Sign-In button काम करे
- [ ] Login success होकर main app में जाए

---

## 🔍 VERIFICATION

**Run this command to check:**
```cmd
verify_setup.bat
```

**Expected Output:**
```
✅ google-services.json found
✅ google-services.json appears valid
✅ strings.xml found
✅ Web Client ID appears configured
✅ LoginActivity.kt found
```

---

## 🎯 SUCCESS CRITERIA

- [ ] App launch होती है बिना crash के
- [ ] Login screen दिखती है
- [ ] Google Sign-In button clickable है
- [ ] Account selection dialog आता है
- [ ] Login के बाद main app में enter होता है
- [ ] Return visit पर auto-login होता है

---

## 🚨 COMMON ISSUES

| Issue | Check |
|-------|-------|
| **"Google sign in failed"** | Client ID और google-services.json |
| **"App not installed"** | Build successful हुआ है |
| **"Button not responding"** | Gradle sync complete हुई है |
| **"White screen"** | Logcat में error देखें |

---

## 📞 SUPPORT

**अगर problem आए तो:**
1. `verify_setup.bat` run करें
2. Screenshot भेजें result का
3. बताएं कौन सा step fail हो रहा है

**All set? Test your Gmail login!** 🎉
