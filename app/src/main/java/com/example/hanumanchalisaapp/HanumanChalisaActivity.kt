package com.example.hanumanchalisaapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hanumanchalisaapp.databinding.ActivityHanumanChalisaBinding

class HanumanChalisaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHanumanChalisaBinding
    private var isHindi = false

    private val chaupaeesHi = arrayOf(
        "श्रीगुरु चरन सरोज रज, निज मनु मुकुरु सुधारि।\nबरनऊँ रघुबर बिमल जसु, जो दायकु फल चारि॥",
        "बुद्धिहीन तनु जानिके, सुमिरौं पवन-कुमार।\nबल बुद्धि बिद्या देहु मोहिं, हरहु कलेस बिकार॥",
        "जय हनुमान ज्ञान गुन सागर।\nजय कपीस तिहुं लोक उजागर॥",
        "रामदूत अतुलित बल धामा।\nअंजनि-पुत्र पवनसुत नामा॥",
        "महाबीर बिक्रम बजरंगी।\nकुमति निवार सुमति के संगी॥",
        "कंचन बरन बिराज सुबेसा।\nकानन कुंडल कुंचित केसा॥",
        "हाथ बज्र औ ध्वजा बिराजै।\nकांधे मूँज जनेऊ साजै॥",
        "की तुम्ह हरि दासन्ह महँ कोई, मोरें हृदय प्रीति अति होई ।\nकी तुम्ह रामु दीन अनुरागी, आयहु मोहि करन बड़भागी ॥"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        // 1. Splash screen setup
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        // 2. SABSE PEHLE BINDING INITIALIZE KAREIN
        binding = ActivityHanumanChalisaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Ab baaki saara logic karein
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setupDrawerClickListeners()
        setupMainClickListeners()
        updateDailyChaupaee()

        // Window Insets logic
        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }
    }

    private fun setupDrawerClickListeners() {
        binding.navDrawerDashboard.setOnClickListener {
            binding.drawerLayout.closeDrawers()
        }

        binding.navDrawerPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }

        binding.navDrawerBhajan.setOnClickListener {
            startActivity(Intent(this, BhajanActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }

        binding.navDrawerHindiCalander.setOnClickListener {
            startActivity(Intent(this, HindiCalendarActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }

        binding.navDrawerWallpaper.setOnClickListener {
            startActivity(Intent(this, WallpaperActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }

        // Baki options ke liye bas drawer close karein jab tak activity na bane
        binding.navDrawer108Naam.setOnClickListener {
            startActivity(Intent(this, OneZeroEightNaamActivity::class.java))
            binding.drawerLayout.closeDrawers() }
        binding.navDrawerSticker.setOnClickListener {
            startActivity(Intent(this, StickerActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }
        binding.navDrawerRaamNaam.setOnClickListener {
            startActivity(Intent(this, RaamNaamActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }
       // binding.navDrawerPrivacyPolicy.setOnClickListener {
        //    startActivity(Intent(this, PrivacyPolicyActivity::class.java))
        //    binding.drawerLayout.closeDrawers() }
    }

    private fun setupMainClickListeners() {
        // Dashboard Buttons Click Logic
        binding.btnPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
        }

        binding.tvBhajan.setOnClickListener {
            startActivity(Intent(this, BhajanActivity::class.java))
        }

        binding.tvHindiCalander.setOnClickListener {
            startActivity(Intent(this, HindiCalendarActivity::class.java))
        }

        binding.tvWallpaper.setOnClickListener {
            startActivity(Intent(this, WallpaperActivity::class.java))
        }
        // Inside setupClickListeners or similar
        binding.tv108Naam.setOnClickListener {
            val intent = Intent(this, OneZeroEightNaamActivity::class.java)
            startActivity(intent)
            binding.drawerLayout.closeDrawers()
        }
        binding.tvSticker.setOnClickListener {
            val intent = Intent(this, StickerActivity::class.java)
            startActivity(intent)
            binding.drawerLayout.closeDrawers()
        }

        binding.btnWrite.setOnClickListener {
            startActivity(Intent(this, RaamNaamActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }
        binding.tvSticker.setOnClickListener {
            startActivity(Intent(this, StickerActivity::class.java))
            binding.drawerLayout.closeDrawers()
       }



        // Menu and Language Logic
        binding.btnMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(androidx.core.view.GravityCompat.END)
        }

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
    }

    private fun setLanguageHindi() {
        isHindi = true
        updateDailyChaupaee()
        binding.apply {
            tvTitle.text = "श्री हनुमान चालीसा"
            tvTodayHeader.text = "आज की चौपाई"
            tvDashboardHeader.text = "डैशबोर्ड"
            btnPaath.text = "पाठ"
            tvBhajan.text = "भजन"
            tvHindiCalander.text = "हिंदी कैलेंडर"
            tv108Naam.text = "108 नाम"
            tvWallpaper.text = "वॉलपेपर"
            tvSticker.text = "स्टिकर"
            tvRaamNaam.text = "राम नाम"
            btnWrite.text = "लिखें"
        }
    }

    private fun setLanguageEnglish() {
        isHindi = false
        updateDailyChaupaee()
        binding.apply {
            tvTitle.text = "Shree Hanuman Chalisa"
            tvTodayHeader.text = "Today's Chaupaee"
            tvDashboardHeader.text = "Dashboard"
            btnPaath.text = "Paath"
            tvBhajan.text = "Bhajan"
            tvHindiCalander.text = "Hindi Calander"
            tv108Naam.text = "108 Name"
            tvWallpaper.text = "Wallpaper"
            tvSticker.text = "Sticker"
            tvRaamNaam.text = "Raam Naam"
            btnWrite.text = "Write"
        }
    }

    private fun updateDailyChaupaee() {
        val calendar = java.util.Calendar.getInstance()
        val dayOfYear = calendar.get(java.util.Calendar.DAY_OF_YEAR)
        binding.tvChaupaee.text = chaupaeesHi[dayOfYear % chaupaeesHi.size]
    }
}