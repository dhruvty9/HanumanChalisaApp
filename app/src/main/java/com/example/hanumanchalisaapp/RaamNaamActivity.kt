package com.example.hanumanchalisaapp

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.hanumanchalisaapp.databinding.ActivityRaamNaamBinding

class RaamNaamActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRaamNaamBinding
    private var isHindi = false
    private var isVolumeOn = true
    private var isVibrateOn = true
    private var naamCount = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 Edge-to-edge enable
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityRaamNaamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Status bar ke niche gap
        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        // ✅ Load Animated GIF using Glide
        Glide.with(this)
            .asGif()
            .load(R.drawable.shri_ram)
            .into(binding.ivIllustration)

        // ✅ Language Dropdown Menu
        binding.tvLanguage.setOnClickListener { view ->
            val popup = android.widget.PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                if (menuItem.title == "Hindi") {
                    binding.tvLanguage.text = "Hi▼"
                    setLanguageHindi()
                } else {
                    binding.tvLanguage.text = "En▼"
                    setLanguageEnglish()
                }
                true
            }
            popup.show()
        }

        // ✅ Open Drawer Menu
        binding.btnMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.END)
        }

        // ✅ Logo click -> go to Dashboard
        binding.ivLogo.setOnClickListener {
            val intent = Intent(this, HanumanChalisaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        setupButtonClicks()
        setupLetterButtons()
        setupDrawerNavigation()

    }

    // =============================================
    // ✅ Hindi Letter Boxes Click (ज य श्री रा म)
    // =============================================
    private fun setupLetterButtons() {
        val letterButtons = listOf(
            binding.btnLetterJa,
            binding.btnLetterYa,
            binding.btnLetterShri,
            binding.btnLetterRa,
            binding.btnLetterMa
        )

        letterButtons.forEach { letterView ->
            letterView.setOnClickListener {
                // 🎯 Bounce / Scale Animation
                it.animate()
                    .scaleX(1.3f).scaleY(1.3f)
                    .setDuration(100)
                    .withEndAction {
                        it.animate()
                            .scaleX(1f).scaleY(1f)
                            .setDuration(100)
                            .start()
                    }.start()

                // 📳 Vibrate (agar ON hai)
                if (isVibrateOn) vibrate(40)





            }
        }
    }

    // =============================================
    // ✅ Volume, Vibrate & Arpit Kare Button Clicks
    // =============================================

    private fun setupButtonClicks() {

        // 🔈 Volume Toggle Button
        binding.btnVolume.setOnClickListener {
            isVolumeOn = !isVolumeOn
            val msg = if (isVolumeOn) {
                if (isHindi) "आवाज़ चालू 🔔" else "Sound ON 🔔"
            } else {
                if (isHindi) "आवाज़ बंद 🔕" else "Sound OFF 🔕"
            }
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        // 📳 Vibrate Toggle Button
        binding.btnVibrate.setOnClickListener {
            isVibrateOn = !isVibrateOn
            val msg = if (isVibrateOn) {
                if (isHindi) "कंपन चालू 📳" else "Vibration ON 📳"
            } else {
                if (isHindi) "कंपन बंद 📴" else "Vibration OFF 📴"
            }
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            vibrate(80) // feedback vibration on toggle
        }

        // 🙏 Arpit Kare / Submit Button — naam count badhao
        binding.btnArpitKare.setOnClickListener {
            naamCount++
            binding.tvCounter.text = naamCount.toString()

            if (isVibrateOn) vibrate(50)

            val msg = if (isHindi) "🙏 जय श्री राम! ($naamCount)" else "🙏 Jai Shree Ram! ($naamCount)"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }
    }

    // =============================================
    // ✅ Drawer Navigation Clicks
    // =============================================
    private fun setupDrawerNavigation() {

        fun go(activityClass: Class<*>) {
            binding.drawerLayout.closeDrawers()
            val intent = Intent(this, activityClass)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        fun comingSoon(msgEn: String, msgHi: String) {
            binding.drawerLayout.closeDrawers()
            Toast.makeText(this, if (isHindi) msgHi else msgEn, Toast.LENGTH_SHORT).show()
        }

        binding.navDrawerDashboard.setOnClickListener     { go(HanumanChalisaActivity::class.java) }
        binding.navDrawerPaath.setOnClickListener         { go(PaathActivity::class.java) }
        binding.navDrawerBhajan.setOnClickListener        { go(BhajanActivity::class.java) }
        binding.navDrawerHindiCalander.setOnClickListener { go(HindiCalendarActivity::class.java) }
        binding.navDrawerRaamNaam.setOnClickListener      { binding.drawerLayout.closeDrawers() } // Already here

        binding.navDrawer108Naam.setOnClickListener      { go(OneZeroEightNaamActivity::class.java) }
        binding.navDrawerWallpaper.setOnClickListener    { go(WallpaperActivity::class.java) }
        binding.navDrawerSticker.setOnClickListener      { comingSoon("Sticker coming soon!", "स्टिकर जल्द आएगा!") }
        binding.navDrawerPrivacyPolicy.setOnClickListener { comingSoon("Privacy Policy coming soon!", "गोपनीयता नीति जल्द आएगी!") }
    }

    // =============================================
    // ✅ Vibration Helper
    // =============================================
    private fun vibrate(durationMs: Long) {
        val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(durationMs)
        }
    }

    // =============================================
    // ✅ Language Setters
    // =============================================
    private fun setLanguageHindi() {
        isHindi = true
        binding.tvTitle.text = "राम नाम"
        binding.btnArpitKare.text = "अर्पित करे"
        binding.navDrawerDashboard.text = "डैशबोर्ड"
        binding.navDrawerPaath.text = "पाठ"
        binding.navDrawerBhajan.text = "भजन"
        binding.navDrawerHindiCalander.text = "हिंदी कैलेंडर"
        binding.navDrawer108Naam.text = "108 नाम"
        binding.navDrawerWallpaper.text = "वॉलपेपर"
        binding.navDrawerSticker.text = "स्टिकर"
        binding.navDrawerRaamNaam.text = "राम नाम"
        binding.navDrawerPrivacyPolicy.text = "गोपनीयता नीति"
    }

    private fun setLanguageEnglish() {
        isHindi = false
        binding.tvTitle.text = "Raam Naam"
        binding.btnArpitKare.text = "Submit"
        binding.navDrawerDashboard.text = "Dashboard"
        binding.navDrawerPaath.text = "Paath"
        binding.navDrawerBhajan.text = "Bhajan"
        binding.navDrawerHindiCalander.text = "Hindi Calander"
        binding.navDrawer108Naam.text = "108 Naam"
        binding.navDrawerWallpaper.text = "Wallpaper"
        binding.navDrawerSticker.text = "Sticker"
        binding.navDrawerRaamNaam.text = "Raam Naam"
        binding.navDrawerPrivacyPolicy.text = "Privacy Policy"
    }
}
