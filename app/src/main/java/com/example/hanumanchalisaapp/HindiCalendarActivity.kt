package com.example.hanumanchalisaapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.hanumanchalisaapp.databinding.ActivityHindiCalendarBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class HindiCalendarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHindiCalendarBinding
    private var isHindi = false
    private var currentCalendar = Calendar.getInstance()

    private val tithisHi = arrayOf("प्रतिपदा", "द्वितीया", "तृतीया", "चतुर्थी", "पंचमी", "षष्ठी", "सप्तमी", "अष्टमी", "नवमी", "दशमी", "एकादशी", "द्वादशी", "त्रयोदशी", "चतुर्दशी", "पूर्णिमा", "अमावस्या")
    private val tithisEn = arrayOf("Pratipada", "Dwitiya", "Tritiya", "Chaturthi", "Panchami", "Shashthi", "Saptami", "Ashtami", "Navami", "Dashami", "Ekadashi", "Dwadashi", "Trayodashi", "Chaturdashi", "Purnima", "Amavasya")
    private val nakshatrasHi = arrayOf("अश्विनी", "भरणी", "कृत्तिका", "रोहिणी", "मृगशिरा", "आर्द्रा", "पुनर्वसु", "पुष्य", "आश्लेषा", "मघा", "पूर्वा फाल्गुनी", "उत्तरा फाल्गुनी", "हस्त", "चित्रा", "स्वाती", "विशाखा", "अनुराधा", "ज्येष्ठा", "मूल", "पूर्वाषाढ़ा", "उत्तराषाढ़ा", "श्रवण", "धनिष्ठा", "शतभिषा", "पूर्वा भाद्रपद", "उत्तरा भाद्रपद", "रेवती")
    private val nakshatrasEn = arrayOf("Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra", "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni", "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha", "Mula", "Purvashadha", "Uttarashadha", "Shravana", "Dhanishta", "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati")
    private val yogasHi = arrayOf("विष्कुम्भ", "प्रीति", "आयुष्मान", "सौभाग्य", "शोभन", "अतिगण्ड", "सुकर्मा", "धृति", "शूल", "गण्ड", "वृद्धि", "ध्रुव", "व्याघात", "हर्षण", "वज्र", "सिद्धि", "व्यतीपात", "वरीयान", "परिघ", "शिव", "सिद्ध", "साध्य", "शुभ", "शुक्ल", "ब्रह्म", "ऐन्द्र", "वैधृति")
    private val yogasEn = arrayOf("Vishkumbha", "Priti", "Ayushman", "Saubhagya", "Shobhana", "Atiganda", "Sukarma", "Dhriti", "Shula", "Ganda", "Vriddhi", "Dhruva", "Vyaghata", "Harshana", "Vajra", "Siddhi", "Vyatipata", "Variyana", "Parigha", "Shiva", "Siddha", "Sadhya", "Shubha", "Shukla", "Brahma", "Indra", "Vaidhriti")
    private val karanasHi = arrayOf("बव", "बालव", "कौलव", "तैतिल", "गर", "वणिज", "विष्टि", "शकुनि", "चतुष्पाद", "नाग", "किंस्तुघ्न")
    private val karanasEn = arrayOf("Bava", "Balava", "Kaulava", "Taitila", "Gara", "Vanija", "Vishti", "Shakuni", "Chatushpada", "Naga", "Kinstughna")
    private val rashisHi = arrayOf("मेष", "वृषभ", "मिथुन", "कर्क", "सिंह", "कन्या", "तुला", "वृश्चिक", "धनु", "मकर", "कुंभ", "मीन")
    private val rashisEn = arrayOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo", "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Pehle Binding initialize karein
        binding = ActivityHindiCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        ViewCompat.setOnApplyWindowInsetsListener(binding.drawerLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            binding.appBarLayout.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        // 2. Ab Click Listeners lagayein (Ab crash nahi hoga)
        setupDrawerClickListeners()
        setupMainClickListeners()

        binding.rvCalendar.layoutManager = GridLayoutManager(this, 7)
        updateCalendarUI()
    }

    private fun setupDrawerClickListeners() {
        binding.navDrawerDashboard.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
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
            binding.drawerLayout.closeDrawers() // Already on this page
        }


        // Add other listeners here as you create their activities

        binding.navDrawer108Naam.setOnClickListener {
            startActivity(Intent(this, OneZeroEightNaamActivity::class.java))
            binding.drawerLayout.closeDrawers() }
        binding.navDrawerWallpaper.setOnClickListener {
            startActivity(Intent(this, WallpaperActivity::class.java))
            binding.drawerLayout.closeDrawers() }
        binding.navDrawerSticker.setOnClickListener {
            startActivity(Intent(this, StickerActivity::class.java))
            binding.drawerLayout.closeDrawers() }
        binding.navDrawerRaamNaam.setOnClickListener {
            startActivity(Intent(this, RaamNaamActivity::class.java))
            binding.drawerLayout.closeDrawers() }
        binding.navDrawerPrivacyPolicy.setOnClickListener {
            startActivity(Intent(this, PrivacyPolicyActivity::class.java))
            binding.drawerLayout.closeDrawers() }
    }

    private fun setupMainClickListeners() {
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

        binding.btnMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(androidx.core.view.GravityCompat.END)
        }

        binding.ivLogo.setOnClickListener {
            val intent = Intent(this, HanumanChalisaActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }

        binding.btnPrevMonth.setOnClickListener {
            currentCalendar.add(Calendar.MONTH, -1)
            updateCalendarUI()
        }

        binding.btnNextMonth.setOnClickListener {
            currentCalendar.add(Calendar.MONTH, 1)
            updateCalendarUI()
        }
    }

    private fun updateCalendarUI() {
        val daysList = mutableListOf<String>()
        val tithisList = mutableListOf<String>()

        val tempCal = currentCalendar.clone() as Calendar
        tempCal.set(Calendar.DAY_OF_MONTH, 1)

        val firstDayOfWeek = tempCal.get(Calendar.DAY_OF_WEEK) - 1
        val maxDaysInMonth = tempCal.getActualMaximum(Calendar.DAY_OF_MONTH)

        val monthTithisIdx = currentCalendar.get(Calendar.MONTH) * 2
        val activeTithis = if(isHindi) tithisHi else tithisEn

        for (i in 0 until firstDayOfWeek) {
            daysList.add("")
            tithisList.add("")
        }

        for (i in 1..maxDaysInMonth) {
            daysList.add(i.toString())
            tithisList.add(activeTithis[(i + monthTithisIdx) % activeTithis.size])
        }

        val today = Calendar.getInstance()
        val isCurrentMonth = currentCalendar.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
                currentCalendar.get(Calendar.YEAR) == today.get(Calendar.YEAR)
        val todayDate = if (isCurrentMonth) today.get(Calendar.DAY_OF_MONTH) else -1

        val adapter = CalendarAdapter(daysList, tithisList, todayDate)
        binding.rvCalendar.adapter = adapter

        updatePanchangDetails()
    }

    private fun updatePanchangDetails() {
        val today = Calendar.getInstance()
        val dayOfYear = today.get(Calendar.DAY_OF_YEAR)

        val monthFormat = SimpleDateFormat("MMM (yyyy)", Locale.ENGLISH)
        if (isHindi) {
            binding.tvTitle.text = "हिंदी कैलेंडर"
            binding.tvPanchangHeader.text = "आज का पंचांग"

            val sdfDay = SimpleDateFormat("EEEE", Locale("hi", "IN"))
            binding.tvDay.text = "दिन - ${sdfDay.format(today.time)}"
            binding.tvTithi.text = "तिथि - ${tithisHi[dayOfYear % tithisHi.size]}"
            binding.tvNakshatra.text = "नक्षत्र - ${nakshatrasHi[dayOfYear % nakshatrasHi.size]}"
            binding.tvYoga.text = "योग - ${yogasHi[dayOfYear % yogasHi.size]}"
            binding.tvKarana.text = "करण - ${karanasHi[dayOfYear % karanasHi.size]}"
            binding.tvRashi.text = "राशि - ${rashisHi[dayOfYear % rashisHi.size]}"

            val tempDate = currentCalendar.time
            val hindiMonthFormat = SimpleDateFormat("MMM (yyyy)", Locale("hi", "IN"))
            binding.tvMonthYear.text = hindiMonthFormat.format(tempDate)

            binding.navDrawerDashboard.text = "डैशबोर्ड"
            binding.navDrawerPaath.text = "पाठ"
            binding.navDrawerBhajan.text = "भजन"
            binding.navDrawerHindiCalander.text = "हिंदी कैलेंडर"
            binding.navDrawer108Naam.text = "108 नाम"
            binding.navDrawerWallpaper.text = "वॉलपेपर"
            binding.navDrawerSticker.text = "स्टिकर"
            binding.navDrawerRaamNaam.text = "राम नाम"
            binding.navDrawerPrivacyPolicy.text = "गोपनीयता नीति"
        } else {
            binding.tvTitle.text = "Hindi Calander"
            binding.tvPanchangHeader.text = "Today Panchang"

            val sdfDay = SimpleDateFormat("EEEE", Locale.ENGLISH)
            binding.tvDay.text = "Day - ${sdfDay.format(today.time)}"
            binding.tvTithi.text = "Tithi - ${tithisEn[dayOfYear % tithisEn.size]}"
            binding.tvNakshatra.text = "Nakshatra - ${nakshatrasEn[dayOfYear % nakshatrasEn.size]}"
            binding.tvYoga.text = "Yoga - ${yogasEn[dayOfYear % yogasEn.size]}"
            binding.tvKarana.text = "Karana - ${karanasEn[dayOfYear % karanasEn.size]}"
            binding.tvRashi.text = "Rashi - ${rashisEn[dayOfYear % rashisEn.size]}"

            binding.tvMonthYear.text = monthFormat.format(currentCalendar.time)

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

    private fun setLanguageHindi() {
        isHindi = true
        updateCalendarUI()
    }

    private fun setLanguageEnglish() {
        isHindi = false
        updateCalendarUI()
    }
}