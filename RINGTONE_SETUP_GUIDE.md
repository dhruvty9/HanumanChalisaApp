# 🎵 JAI SHREE RAM RINGTONE - AUDIO FILE GUIDE

## 📋 Requirements

**File Name:** `jai_shree_ram_ringtone.mp3`  
**Location:** `app/src/main/res/raw/jai_shree_ram_ringtone.mp3`  
**Duration:** 30 seconds exactly  
**Format:** MP3 (recommended) or WAV  
**Quality:** 128kbps MP3  
**Content:** "Jai Shree Ram" chant/mantra  

## 🎵 Audio Specifications

### Technical Details
- **Sample Rate:** 44.1 kHz
- **Bit Rate:** 128 kbps
- **Channels:** Stereo (2 channels)
- **Format:** MPEG-1 Audio Layer III (.mp3)

### Content Guidelines
- **Language:** Hindi/Sanskrit
- **Chant:** "जय श्री राम" (Jai Shree Ram)
- **Style:** Devotional chanting
- **Background:** No background music (chant only)
- **Volume:** Consistent throughout

## 📁 How to Add the Audio File

### Step 1: Create Raw Folder
```
app/src/main/res/raw/
```
*(This folder has been created automatically)*

### Step 2: Add Audio File
1. Find or create a 30-second "Jai Shree Ram" audio file
2. Rename it to: `jai_shree_ram_ringtone.mp3`
3. Copy it to: `app/src/main/res/raw/`
4. Clean and rebuild the project

### Step 3: Test
1. Run the app
2. Go to Ram Naam activity
3. Click "अर्पित करे" (Arpit Kare)
4. Ringtone should play for 30 seconds

## 🎵 Sample Audio Sources

### Option 1: Record Your Own
- Use phone recorder
- Chant "जय श्री राम" for 30 seconds
- Save as MP3

### Option 2: Download Free Audio
- Search for "Jai Shree Ram chant" on YouTube
- Use online audio converter
- Trim to 30 seconds

### Option 3: Use Existing Bhajan
- Extract from existing devotional audio
- Ensure it's exactly 30 seconds

## 🔧 Code Implementation

The ringtone functionality is implemented in `RaamNaamActivity.kt`:

```kotlin
// Play ringtone when "Arpit Kare" is clicked
playRingtone()

// Stop after 30 seconds automatically
binding.rvOffers.postDelayed({
    stopRingtone()
}, 30000)
```

## ⚠️ Important Notes

### File Naming
- **Must be:** `jai_shree_ram_ringtone.mp3`
- **Case sensitive:** All lowercase with underscores
- **No spaces:** Use underscores instead

### File Size
- **Recommended:** Under 2MB for 30 seconds
- **Maximum:** 5MB (to keep APK size reasonable)

### Testing
- **Test on device:** Not just emulator
- **Test volume:** Ensure device volume is up
- **Test interruption:** What happens if user leaves activity

## 🚨 Troubleshooting

### Audio Doesn't Play
1. Check file name: `jai_shree_ram_ringtone.mp3`
2. Check file location: `res/raw/`
3. Clean project: `Build → Clean Project`
4. Rebuild: `Build → Rebuild Project`

### Audio is Too Quiet
- Increase volume in audio file
- Check device volume settings

### Audio Doesn't Stop After 30 Seconds
- Check if `postDelayed` is working
- Verify 30000 milliseconds = 30 seconds

### App Crashes on Ringtone
- Check if audio file is corrupted
- Try different audio format (WAV instead of MP3)
- Check file permissions

## 📱 Device Compatibility

### Supported Formats
- ✅ MP3 (recommended)
- ✅ WAV
- ✅ OGG
- ✅ M4A

### Android Versions
- ✅ Android 5.0+ (API 21+)
- ✅ All current Android versions

## 🎵 Alternative Implementation

If you want to loop a shorter audio file:

```kotlin
// Instead of 30-second file, use shorter file and loop
ringtonePlayer?.isLooping = true
ringtonePlayer?.start()

// Stop after 30 seconds
Handler(Looper.getMainLooper()).postDelayed({
    ringtonePlayer?.isLooping = false
    stopRingtone()
}, 30000)
```

## 📋 Checklist

- [ ] Raw folder exists: `res/raw/`
- [ ] Audio file added: `jai_shree_ram_ringtone.mp3`
- [ ] File is 30 seconds long
- [ ] File format is MP3
- [ ] Project cleaned and rebuilt
- [ ] Tested on device
- [ ] Ringtone plays on "Arpit Kare" click
- [ ] Ringtone stops after 30 seconds

---

**Status:** Ready for audio file addition  
**Next Step:** Add the MP3 file to `res/raw/` folder

