package com.example.hanumanchalisaapp

import android.content.Intent
import android.graphics.Color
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

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var tvLanguage: TextView
    private lateinit var ivMenu: ImageView
    private lateinit var tvAppTitle: TextView
    private var isHindi = true 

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
    private lateinit var navDrawerRaamNaam: TextView
    private lateinit var navDrawer108Naam: TextView
    private lateinit var navDrawerWallpaper: TextView
    private lateinit var navDrawerSticker: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_bhajan)

        window.statusBarColor = Color.parseColor("#FF6600")

        // Initialize Views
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

        // Initialize Drawer Items
        navDrawerDashboard = findViewById(R.id.navDrawerDashboard)
        navDrawerPaath = findViewById(R.id.navDrawerPaath)
        navDrawerBhajan = findViewById(R.id.navDrawerBhajan)
        navDrawerRaamNaam = findViewById(R.id.navDrawerRaamNaam)
        navDrawer108Naam = findViewById(R.id.navDrawer108Naam)
        navDrawerWallpaper = findViewById(R.id.navDrawerWallpaper)
        navDrawerSticker = findViewById(R.id.navDrawerSticker)

        setupDrawerClickListeners()
        setupBhajanItemListeners()

        val appBarLayout = findViewById<View>(R.id.appBar)
        ViewCompat.setOnApplyWindowInsetsListener(appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        ivMenu.setOnClickListener { drawerLayout.openDrawer(GravityCompat.END) }
        findViewById<ImageView>(R.id.ivLogo).setOnClickListener { /* Static Logo */ }

        tvLanguage.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                isHindi = menuItem.title == "Hindi"
                tvLanguage.text = if (isHindi) "Hi▼" else "En▼"
                if (isHindi) setLanguageHindi() else setLanguageEnglish()
                true
            }
            popup.show()
        }
        
        setLanguageHindi() // Default
    }

    private fun setupBhajanItemListeners() {
        tvItem1.setOnClickListener { openBhajanDetail(1) }
        tvItem2.setOnClickListener { openBhajanDetail(2) }
        tvItem3.setOnClickListener { openBhajanDetail(3) }
        tvItem4.setOnClickListener { openBhajanDetail(4) }
        tvItem5.setOnClickListener { openBhajanDetail(5) }
        tvItem6.setOnClickListener { openBhajanDetail(6) }
    }

    private fun openBhajanDetail(id: Int) {
        val intent = Intent(this, PaathDetailActivity::class.java)
        intent.putExtra("ITEM_ID", id)
        intent.putExtra("IS_HINDI", isHindi)
        intent.putExtra("IS_BHAJAN", true) 
        startActivity(intent)
    }

    private fun setupDrawerClickListeners() {
        navDrawerDashboard.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
        }
        navDrawerPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
            finish()
        }
        navDrawerBhajan.setOnClickListener { drawerLayout.closeDrawer(GravityCompat.END) }
        navDrawerRaamNaam.setOnClickListener {
            startActivity(Intent(this, RaamNaamActivity::class.java))
            finish()
        }
        navDrawer108Naam.setOnClickListener {
            startActivity(Intent(this, OneZeroEightNaamActivity::class.java))
            finish()
        }
        navDrawerWallpaper.setOnClickListener {
            startActivity(Intent(this, WallpaperActivity::class.java))
            finish()
        }
        navDrawerSticker.setOnClickListener {
            startActivity(Intent(this, StickerActivity::class.java))
            finish()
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
        navDrawerRaamNaam.text = "राम नाम"
        navDrawer108Naam.text = "१०८ नाम"
        navDrawerWallpaper.text = "वॉलपेपर"
        navDrawerSticker.text = "स्टिकर"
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
        navDrawerRaamNaam.text = "Raam Naam"
        navDrawer108Naam.text = "108 Naam"
        navDrawerWallpaper.text = "Wallpaper"
        navDrawerSticker.text = "Sticker"
    }
}