package com.example.hanumanchalisaapp

import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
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
import java.text.SimpleDateFormat
import java.util.*

class RaamNaamActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRaamNaamBinding
    private var isHindi = false
    private var isVolumeOn = true
    private var isVibrateOn = true
    private var naamCount = 0
    private lateinit var adapter: RaamNaamOfferAdapter
    private val offerList = mutableListOf<RaamNaamOffer>()

    // 🎵 Ringtone MediaPlayer
    private var ringtonePlayer: MediaPlayer? = null
    private var isRingtonePlaying = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityRaamNaamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ AB DATA API SE AAYEGA, ISLIYE LOAD DATA HATA DIYA
        fetchInitialDataFromServer()

        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        Glide.with(this).asGif().load(R.drawable.shri_ram).into(binding.ivIllustration)

        adapter = RaamNaamOfferAdapter(offerList)
        binding.rvOffers.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        binding.rvOffers.adapter = adapter

        updateCounterUI()

        binding.tvLanguage.setOnClickListener { view ->
            val popup = android.widget.PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                isHindi = menuItem.title == "Hindi"
                binding.tvLanguage.text = if (isHindi) "Hi▼" else "En▼"
                if (isHindi) setLanguageHindi() else setLanguageEnglish()
                true
            }
            popup.show()
        }

        binding.btnMenu.setOnClickListener { binding.drawerLayout.openDrawer(GravityCompat.END) }
        binding.ivLogo.setOnClickListener {
            val intent = Intent(this, HanumanChalisaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        setupButtonClicks()
        setupLetterButtons()
        setupDrawerNavigation()
        setupBottomNavbarClicks()
    }

    private fun fetchInitialDataFromServer() {
        // TODO: Yahan API se initial count aur recent offers fetch karein
        // val serverCount = apiResponse.count
        // naamCount = serverCount
        // updateCounterUI()
    }

    private fun updateCounterUI() {
        binding.tvCounter.text = naamCount.toString()
        val hindiDigits = toHindiDigits(naamCount)
        binding.tvListHeader.text = "$naamCount ($hindiDigits)"
    }

    private fun toHindiDigits(number: Int): String {
        val hindiDigits = arrayOf('०', '१', '२', '३', '४', '५', '६', '७', '८', '९')
        return number.toString().map { if (it.isDigit()) hindiDigits[it - '0'] else it }.joinToString("")
    }

    private val clickedLetters = mutableSetOf<Int>()

    private fun setupLetterButtons() {
        val letterButtons = listOf(binding.btnLetterJa, binding.btnLetterYa, binding.btnLetterShri, binding.btnLetterRa, binding.btnLetterMa)
        letterButtons.forEachIndexed { index, letterView ->
            letterView.setOnClickListener {
                // Orange highlight
                letterView.setBackgroundResource(R.drawable.bg_circle_orange)
                letterView.setTextColor(android.graphics.Color.WHITE)
                clickedLetters.add(index)

                it.animate().scaleX(1.3f).scaleY(1.3f).setDuration(100).withEndAction {
                    it.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                }.start()
                if (isVibrateOn) vibrate(40)
            }
        }
    }

    private fun resetLetters() {
        val letterButtons = listOf(binding.btnLetterJa, binding.btnLetterYa, binding.btnLetterShri, binding.btnLetterRa, binding.btnLetterMa)
        letterButtons.forEach {
            it.setBackgroundResource(R.drawable.bg_box_orange_border)
            it.setTextColor(android.graphics.Color.parseColor("#E64A19"))
        }
        clickedLetters.clear()
    }

    private fun setupButtonClicks() {
        binding.btnVolume.setOnClickListener {
            isVolumeOn = !isVolumeOn
            Toast.makeText(this, if (isVolumeOn) "आवाज़ चालू" else "आवाज़ बंद", Toast.LENGTH_SHORT).show()
        }

        binding.btnVibrate.setOnClickListener {
            isVibrateOn = !isVibrateOn
            Toast.makeText(this, if (isVibrateOn) "कंपन चालू" else "कंपन बंद", Toast.LENGTH_SHORT).show()
            vibrate(80)
        }

        binding.btnArpitKare.setOnClickListener {
            naamCount++
            val sdf = SimpleDateFormat("dd MMM, yyyy hh:mm a", Locale.getDefault())
            val currentTime = sdf.format(Date())

            val newOffer = RaamNaamOffer(
                id = UUID.randomUUID().toString(),
                count = naamCount,
                timestamp = currentTime,
                text = if (isHindi) "जय श्री राम" else "Jai Shree Ram"
            )
            offerList.add(0, newOffer)
            adapter.notifyItemInserted(0)
            binding.rvOffers.scrollToPosition(0)

            updateCounterUI()
            resetLetters()

            // 🎵 Play Jai Shree Ram ringtone (30 seconds)
            playRingtone()

            // ✅ JAB API LAG JAYEGI TAB YE SERVER PAR JAYEGA
            saveOfferToApi(newOffer)

            if (isVibrateOn) vibrate(50)
            Toast.makeText(this, "🙏 Jai Shree Ram!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun saveOfferToApi(offer: RaamNaamOffer) {
        // TODO: Yahan Retrofit use karke 'offer' ko server par bheinjein
    }

    private fun setupDrawerNavigation() {
        binding.navDrawerDashboard.setOnClickListener     { startActivity(Intent(this, HanumanChalisaActivity::class.java)); finish() }
        binding.navDrawerPaath.setOnClickListener         { startActivity(Intent(this, PaathActivity::class.java)); finish() }
        binding.navDrawerBhajan.setOnClickListener        { startActivity(Intent(this, BhajanActivity::class.java)); finish() }
        binding.navDrawerHindiCalendar.setOnClickListener { startActivity(Intent(this, HindiCalendarActivity::class.java)); finish() }
        binding.navDrawerRaamNaam.setOnClickListener      { binding.drawerLayout.closeDrawers() }
        binding.navDrawer108Naam.setOnClickListener      { startActivity(Intent(this, OneZeroEightNaamActivity::class.java)); finish() }
        binding.navDrawerWallpaper.setOnClickListener    { startActivity(Intent(this, WallpaperActivity::class.java)); finish() }
        binding.navDrawerSticker.setOnClickListener      { startActivity(Intent(this, StickerActivity::class.java)); finish() }
        binding.navDrawerPrivacyPolicy.setOnClickListener { startActivity(Intent(this, PrivacyPolicyActivity::class.java)); finish() }
    }

    private fun setupBottomNavbarClicks() {
        binding.tvNavPaath.setOnClickListener { startActivity(Intent(this, PaathActivity::class.java)) }
        binding.tvNavMantra.setOnClickListener { startActivity(Intent(this, MantraActivity::class.java)) }
        binding.tvNav108Naam.setOnClickListener { startActivity(Intent(this, OneZeroEightNaamActivity::class.java)) }
        binding.tvNavHindiCalendar.setOnClickListener { startActivity(Intent(this, HindiCalendarActivity::class.java)) }
    }

    private fun vibrate(durationMs: Long) {
        val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            vibrator.vibrate(durationMs)
        }
    }

    private fun setLanguageHindi() {
        isHindi = true
        binding.tvTitle.text = "राम नाम"
        binding.btnArpitKare.text = "अर्पित करे"
        binding.navDrawerDashboard.text = "डैशबोर्ड"
        binding.navDrawerPaath.text = "पाठ"
        binding.navDrawerBhajan.text = "भजन"
        binding.navDrawerHindiCalendar.text = "हिंदी कैलेंडर"
        binding.navDrawer108Naam.text = "108 नाम"
        binding.navDrawerWallpaper.text = "वॉलपेपर"
        binding.navDrawerSticker.text = "स्टिकर"
        binding.navDrawerRaamNaam.text = "राम नाम"
        binding.navDrawerPrivacyPolicy.text = "गोपनीयता नीति"
        binding.tvNavPaath.text = "पाठ"
        binding.tvNavMantra.text = "मंत्र"
        binding.tvNav108Naam.text = "108 नाम"
        binding.tvNavHindiCalendar.text = "हिंदी कैलेंडर"
    }

    private fun setLanguageEnglish() {
        isHindi = false
        binding.tvTitle.text = "Raam Naam"
        binding.btnArpitKare.text = "Submit"
        binding.navDrawerDashboard.text = "Dashboard"
        binding.navDrawerPaath.text = "Paath"
        binding.navDrawerBhajan.text = "Bhajan"
        binding.navDrawerHindiCalendar.text = "Hindi Calander"
        binding.navDrawer108Naam.text = "108 Naam"
        binding.navDrawerWallpaper.text = "Wallpaper"
        binding.navDrawerSticker.text = "Sticker"
        binding.navDrawerRaamNaam.text = "Raam Naam"
        binding.navDrawerPrivacyPolicy.text = "Privacy Policy"
        binding.tvNavPaath.text = "Paath"
        binding.tvNavMantra.text = "Mantra"
        binding.tvNav108Naam.text = "108 Naam"
        binding.tvNavHindiCalendar.text = "Hindi Calendar"
    }

    private fun playRingtone() {
        // Stop any ongoing ringtone playback
        if (isRingtonePlaying) {
            ringtonePlayer?.stop()
            ringtonePlayer?.reset()
            isRingtonePlaying = false
        }

        // Load and play the Jai Shree Ram ringtone
        ringtonePlayer = MediaPlayer.create(this, R.raw.jai_shree_ram_ringtone)
        ringtonePlayer?.isLooping = true // Loop the ringtone
        ringtonePlayer?.start()
        isRingtonePlaying = true

        // Stop the ringtone after 30 seconds
        binding.rvOffers.postDelayed({
            stopRingtone()
        }, 10000)
    }

    private fun stopRingtone() {
        if (isRingtonePlaying) {
            ringtonePlayer?.stop()
            ringtonePlayer?.reset()
            isRingtonePlaying = false
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Release the ringtone player if it's still playing
        stopRingtone()
        ringtonePlayer?.release()
    }
}
