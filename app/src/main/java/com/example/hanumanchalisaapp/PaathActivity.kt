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

class PaathActivity : AppCompatActivity() {

    // Main views
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var tvLanguage: TextView
    private lateinit var ivMenu: ImageView
    private lateinit var tvPaathTitle: TextView
    
    // List Items
    private lateinit var tvItem1: TextView
    private lateinit var tvItem2: TextView
    private lateinit var tvItem3: TextView
    private lateinit var tvItem4: TextView
    private lateinit var tvItem5: TextView
    private lateinit var tvItem6: TextView
    private lateinit var tvItem7: TextView
    private lateinit var tvItem8: TextView
    private lateinit var tvItem9: TextView
    private lateinit var tvItem10: TextView
    private lateinit var tvItem11: TextView
    private lateinit var tvItem12: TextView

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
        setContentView(R.layout.activity_paath)

        // Initializing views
        drawerLayout = findViewById(R.id.drawerLayout)
        tvLanguage = findViewById(R.id.tvLanguage)
        ivMenu = findViewById(R.id.ivMenu)
        tvPaathTitle = findViewById(R.id.tvPaathTitle)

        tvItem1 = findViewById(R.id.tvItem1)
        tvItem2 = findViewById(R.id.tvItem2)
        tvItem3 = findViewById(R.id.tvItem3)
        tvItem4 = findViewById(R.id.tvItem4)
        tvItem5 = findViewById(R.id.tvItem5)
        tvItem6 = findViewById(R.id.tvItem6)
        tvItem7 = findViewById(R.id.tvItem7)
        tvItem8 = findViewById(R.id.tvItem8)
        tvItem9 = findViewById(R.id.tvItem9)
        tvItem10 = findViewById(R.id.tvItem10)
        tvItem11 = findViewById(R.id.tvItem11)
        tvItem12 = findViewById(R.id.tvItem12)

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
        tvPaathTitle.text = "पाठ"
        tvItem1.text = "श्री हनुमान चालीसा"
        tvItem2.text = "श्री बजरंग बाण"
        tvItem3.text = "संकटमोचन हनुमान अष्टक"
        tvItem4.text = "श्री हनुमान स्तवन"
        tvItem5.text = "श्री मारुति स्तोत्रम"
        tvItem6.text = "श्री हनुमान मंत्र"
        tvItem7.text = "श्री हनुमान बाहुक"
        tvItem8.text = "सुंदरकांड पाठ"
        tvItem9.text = "श्री राम स्तुति"
        tvItem10.text = "भय प्रकट कृपाला"
        tvItem11.text = "शिव पंचाक्षर स्तोत्रम"
        tvItem12.text = "श्री हनुमान आरती"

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
        tvPaathTitle.text = "Paath"
        tvItem1.text = "Shree Hanuman Chalisa"
        tvItem2.text = "Shree Bajrang Baan"
        tvItem3.text = "Sankatmochan Hanuman Ashtak"
        tvItem4.text = "Shree Hanuman Stavan"
        tvItem5.text = "Shree Maruti Strotram"
        tvItem6.text = "Shree Hanuman Mantra"
        tvItem7.text = "Shree hanuman Bahuk"
        tvItem8.text = "Sunderkand Paath"
        tvItem9.text = "Shree Ram Stuti"
        tvItem10.text = "Bhay Prakat Kripala"
        tvItem11.text = "Shiv Panchkshar Strotram"
        tvItem12.text = "Shree hanuman Aarti"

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