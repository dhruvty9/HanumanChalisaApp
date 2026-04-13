package com.example.hanumanchalisaapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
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

    private val chaupaeesEn = arrayOf(
        "Shri Guru Charan Saroj Raj, Nij Manu Mukuru Sudhari.\nBaranau Raghubar Bimal Jasu, Jo Dayaku Phal Chari.",
        "Buddhiheen Tanu Janike, Sumirow Pavan Kumar.\nBal Buddhi Vidya Dehu Mohi, Harahu Kalesh Bikaar.",
        "Jai Hanuman Gyan Gun Sagar.\nJai Kapis Tihun Lok Ujagar.",
        "Ramdoot Atulit Bal Dhama.\nAnjani Putra Pavansut Nama.",
        "Mahabir Bikram Bajrangi.\nKumati Nivar Sumati Ke Sangi.",
        "Kanchan Baran Biraj Subesa.\nKanan Kundal Kunchit Kesa.",
        "Hath Vajra Aur Dhvaja Birajai.\nKandhe Munj Janeu Sajai.",
        "Ki tumh hari dasanh mahan koi, moren hriday preeti ati hoi.\nKi tumh ramu deen anuragi, aayahu mohi karan badbhagi."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 Edge-to-edge enable
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityHanumanChalisaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Status bar ke niche gap (ONLY AppBar ke liye)
        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        // ✅ Button click
        val btnPaath = findViewById<View>(R.id.btnPaath)
        btnPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
        }
        (btnPaath.parent as View).setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
        }

        binding.tvBhajan.setOnClickListener {
            startActivity(Intent(this, BhajanActivity::class.java))
        }
        (binding.tvBhajan.parent as View).setOnClickListener {
            startActivity(Intent(this, BhajanActivity::class.java))
        }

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

        // Display today's chaupaee initially
        updateDailyChaupaee()

        // ✅ Open Drawer Menu
        binding.btnMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(androidx.core.view.GravityCompat.END)
        }
    }

    private fun setLanguageHindi() {
        isHindi = true
        updateDailyChaupaee()
        
        binding.tvTitle.text = "श्री हनुमान चालीसा"
        binding.tvTodayHeader.text = "आज की चौपाई"
        binding.tvDashboardHeader.text = "डैशबोर्ड"
        
        // Grid Items
        binding.btnPaath.text = "पाठ"
        binding.tvBhajan.text = "भजन"
        binding.tvHindiCalander.text = "हिंदी कैलेंडर"
        binding.tv108Naam.text = "108 नाम"
        binding.tvWallpaper.text = "वॉलपेपर"
        binding.tvSticker.text = "स्टिकर"

        // Raam Naam Section
        binding.tvRaamNaam.text = "राम नाम"
        binding.btnWrite.text = "लिखें"

        // Bottom Nav Items
        binding.tvNavPaath.text = "पाठ"
        binding.tvNavMantra.text = "मंत्र"
        binding.tvNav108Naam.text = "108 नाम"
        binding.tvNavHindiCalander.text = "हिंदी कैलेंडर"

        // Drawer Items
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
        updateDailyChaupaee()

        binding.tvTitle.text = "Shree Hanuman Chalisa"
        binding.tvTodayHeader.text = "Today's Chaupaee"
        binding.tvDashboardHeader.text = "Dashboard"
        
        // Grid Items
        binding.btnPaath.text = "Paath"
        binding.tvBhajan.text = "Bhajan"
        binding.tvHindiCalander.text = "Hindi Calander"
        binding.tv108Naam.text = "108 Naam"
        binding.tvWallpaper.text = "Wallpaper"
        binding.tvSticker.text = "Sticker"

        // Raam Naam Section
        binding.tvRaamNaam.text = "Raam Naam"
        binding.btnWrite.text = "Write"

        // Bottom Nav Items
        binding.tvNavPaath.text = "Paath"
        binding.tvNavMantra.text = "Mantra"
        binding.tvNav108Naam.text = "108 Naam"
        binding.tvNavHindiCalander.text = "Hindi Calander"

        // Drawer Items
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

    private fun updateDailyChaupaee() {
        val calendar = java.util.Calendar.getInstance()
        val dayOfYear = calendar.get(java.util.Calendar.DAY_OF_YEAR)
        

            binding.tvChaupaee.text = chaupaeesHi[dayOfYear % chaupaeesHi.size]

    }

    private fun toHindiNumber(number: Int): String {
        val hindiDigits = arrayOf('०','१','२','३','४','५','६','७','८','९')
        return number.toString().map {
            if (it.isDigit()) hindiDigits[it - '0'] else it
        }.joinToString("")
    }
}