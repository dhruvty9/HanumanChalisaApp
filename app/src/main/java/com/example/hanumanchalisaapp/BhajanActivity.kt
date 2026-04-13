package com.example.hanumanchalisaapp

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout

class BhajanActivity : AppCompatActivity() {

    // Main views
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var tvLanguage: TextView
    private lateinit var ivMenu: ImageView
    private lateinit var tvAppTitle: TextView
    
    // List Items
    private lateinit var tvItem1: TextView
    private lateinit var tvItem2: TextView
    private lateinit var tvItem3: TextView
    private lateinit var tvItem4: TextView
    private lateinit var tvItem5: TextView
    private lateinit var tvItem6: TextView

    // Drawer Items
    private lateinit var navDrawerDashboard: TextView
    private lateinit var navDrawerPaath: TextView
    private lateinit var navDrawerBhajan: TextView
    private lateinit var navDrawerHindiCalander: TextView
    private lateinit var navDrawer108Naam: TextView
    private lateinit var navDrawerWallpaper: TextView
    private lateinit var navDrawerSticker: TextView
    private lateinit var navDrawerRaamNaam: TextView
    private lateinit var navDrawerPrivacyPolicy: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 Edge-to-edge enable
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_bhajan)

        // Initializing views
        drawerLayout = findViewById(R.id.drawerLayout)
        tvLanguage = findViewById(R.id.tvLanguage)
        ivMenu = findViewById(R.id.ivMenu)
        tvAppTitle = findViewById(R.id.tvAppTitle)

        tvItem1 = findViewById(R.id.tvItem1)
        tvItem2 = findViewById(R.id.tvItem2)
        tvItem3 = findViewById(R.id.tvItem3)
        tvItem4 = findViewById(R.id.tvItem4)
        tvItem5 = findViewById(R.id.tvItem5)
        tvItem6 = findViewById(R.id.tvItem6)

        navDrawerDashboard = findViewById(R.id.navDrawerDashboard)
        navDrawerPaath = findViewById(R.id.navDrawerPaath)
        navDrawerBhajan = findViewById(R.id.navDrawerBhajan)
        navDrawerHindiCalander = findViewById(R.id.navDrawerHindiCalander)
        navDrawer108Naam = findViewById(R.id.navDrawer108Naam)
        navDrawerWallpaper = findViewById(R.id.navDrawerWallpaper)
        navDrawerSticker = findViewById(R.id.navDrawerSticker)
        navDrawerRaamNaam = findViewById(R.id.navDrawerRaamNaam)
        navDrawerPrivacyPolicy = findViewById(R.id.navDrawerPrivacyPolicy)

        val appBarLayout = findViewById<View>(R.id.appBar)
        
        // ✅ Status bar ke niche gap (ONLY AppBar ke liye)
        ViewCompat.setOnApplyWindowInsetsListener(appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        // ✅ Open Drawer Menu
        ivMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.END)
        }

        // ✅ Language Dropdown Menu
        tvLanguage.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                if (menuItem.title == "Hindi") {
                    tvLanguage.text = "Hi▼"
                    setLanguageHindi()
                } else {
                    tvLanguage.text = "En▼"
                    setLanguageEnglish()
                }
                true
            }
            popup.show()
        }
    }

    private fun setLanguageHindi() {
        tvAppTitle.text = "भजन"
        tvItem1.text = "हे दुःख भंजन"
        tvItem2.text = "जय हो जय हो तुम्हारी"
        tvItem3.text = "तूने लंका जलाई करामात"
        tvItem4.text = "छम छम नाचे देखो वीर हनुमाना"
        tvItem5.text = "जय हनुमान गोसाई"
        tvItem6.text = "अंजनी का लाला बड़ा"

        navDrawerDashboard.text = "डैशबोर्ड"
        navDrawerPaath.text = "पाठ"
        navDrawerBhajan.text = "भजन"
        navDrawerHindiCalander.text = "हिंदी कैलेंडर"
        navDrawer108Naam.text = "१०८ नाम"
        navDrawerWallpaper.text = "वॉलपेपर"
        navDrawerSticker.text = "स्टिकर"
        navDrawerRaamNaam.text = "राम नाम"
        navDrawerPrivacyPolicy.text = "गोपनीयता नीति"
    }

    private fun setLanguageEnglish() {
        tvAppTitle.text = "Bhajan"
        tvItem1.text = "He Dukh Bhanjan"
        tvItem2.text = "Jai Ho Jai Ho Tumhari"
        tvItem3.text = "Tune Lanka Jalai Karamat"
        tvItem4.text = "Chham Chham Nache Dekho Veer Hanumana"
        tvItem5.text = "Jai Hanuman Gosai"
        tvItem6.text = "Anjani Ka Lala Bada"

        navDrawerDashboard.text = "Dashboard"
        navDrawerPaath.text = "Paath"
        navDrawerBhajan.text = "Bhajan"
        navDrawerHindiCalander.text = "Hindi Calander"
        navDrawer108Naam.text = "108 Naam"
        navDrawerWallpaper.text = "Wallpaper"
        navDrawerSticker.text = "Sticker"
        navDrawerRaamNaam.text = "Raam Naam"
        navDrawerPrivacyPolicy.text = "Privacy Policy"
    }
}
