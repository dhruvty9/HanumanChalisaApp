# 🔑 SHA-1 FINGERPRINT GET करने के लिए

## Android Studio में Terminal खोलें और ये command run करें:

```bash
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android
```

## Output में SHA-1 value copy करें:
```
SHA-1: AB:CD:EF:12:34:56:78:90:AB:CD:EF:12:34:56:78:90:AB:CD:EF
```

## Firebase Console में Add करें:

1. [Firebase Console](https://console.firebase.google.com/) खोलें
2. **Project Settings** (gear icon) click करें
3. **General** tab में scroll down करें
4. **Android app** (com.example.hanumanchalisaapp) find करें
5. **SHA-1** field में paste करें
6. **Save** click करें

---

## 🔍 VERIFICATION:

SHA-1 add करने के बाद:
- ✅ Firebase Console में green check दिखेगा
- ✅ Google Sign-In काम करना चाहिए

---

## 🚨 अगर Command ना चले:

**Alternative method:**
1. **Android Studio** → **File** → **Settings**
2. **Experimental** → **Developer Options**
3. **SHA-1 fingerprint** copy करें

---

## 📱 IMPORTANT:

- **Debug build** के लिए debug keystore का SHA-1
- **Release build** के लिए अलग SHA-1 चाहिए
- **Multiple devices** पर test करने के लिए same SHA-1 use करें

---

## 🎯 NEXT:

SHA-1 add करने के बाद app restart करें और login test करें!

**SHA-1 मिल गया? Firebase में add करो!** 🚀
