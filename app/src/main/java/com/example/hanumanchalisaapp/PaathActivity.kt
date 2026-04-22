package com.example.hanumanchalisaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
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
    private lateinit var ivLogo: ImageView
    private lateinit var tvPaathTitle: TextView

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

    private val itemTextViews = mutableListOf<TextView>()


    private var isHindi = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_paath)
        initViews()
        setupDrawerClickListeners()
        setupMainClickListeners()

        val appBarLayout = findViewById<View>(R.id.appBar)
        ViewCompat.setOnApplyWindowInsetsListener(appBarLayout) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

    }

    private fun initViews() {
        drawerLayout = findViewById(R.id.drawerLayout)
        tvLanguage = findViewById(R.id.tvLanguage)
        ivMenu = findViewById(R.id.ivMenu)
        ivLogo = findViewById(R.id.ivLogo)
        tvPaathTitle = findViewById(R.id.tvPaathTitle)

        navDrawerDashboard = findViewById(R.id.navDrawerDashboard)
        navDrawerPaath = findViewById(R.id.navDrawerPaath)
        navDrawerBhajan = findViewById(R.id.navDrawerBhajan)
        navDrawerHindiCalander = findViewById(R.id.navDrawerHindiCalander)
        navDrawer108Naam = findViewById(R.id.navDrawer108Naam)
        navDrawerWallpaper = findViewById(R.id.navDrawerWallpaper)
        navDrawerSticker = findViewById(R.id.navDrawerSticker)
        navDrawerRaamNaam = findViewById(R.id.navDrawerRaamNaam)
        navDrawerPrivacyPolicy = findViewById(R.id.navDrawerPrivacyPolicy)

        for (i in 1..12) {
            val resId = resources.getIdentifier("tvItem$i", "id", packageName)
            if (resId != 0) {
                findViewById<TextView>(resId)?.let { itemTextViews.add(it) }
            }
        }
    }

    private fun setupDrawerClickListeners() {
        navDrawerDashboard.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            drawerLayout.closeDrawers()
        }

        navDrawerPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
            drawerLayout.closeDrawers() // Already here
        }

        navDrawerBhajan.setOnClickListener {
             startActivity(Intent(this, BhajanActivity::class.java))
            drawerLayout.closeDrawers()
        }

        navDrawerHindiCalander.setOnClickListener {
            startActivity(Intent(this, HindiCalendarActivity::class.java))
            drawerLayout.closeDrawers()
        }

        navDrawerWallpaper.setOnClickListener {
            startActivity(Intent(this, WallpaperActivity::class.java))
            drawerLayout.closeDrawers()
        }

        navDrawerPrivacyPolicy.setOnClickListener {
           startActivity(Intent(this, PrivacyPolicyActivity::class.java))
            drawerLayout.closeDrawers() }
        navDrawerRaamNaam.setOnClickListener {
            startActivity(Intent(this, RaamNaamActivity::class.java))
            drawerLayout.closeDrawers()
        }

    }

    private fun setupMainClickListeners() {
        ivMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.END)
        }

        ivLogo.setOnClickListener {
            // Static logo, does nothing
        }

        itemTextViews.forEachIndexed { index, textView ->
            textView.setOnClickListener { openPaathDetail(index + 1, textView.text.toString()) }
            (textView.parent as? View)?.setOnClickListener { openPaathDetail(index + 1, textView.text.toString()) }
        }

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
    }

    private fun openPaathDetail(id: Int, name: String) {
        if (id == 6) {
            // Hanuman Mantra opens dedicated MantraActivity
            startActivity(Intent(this, MantraActivity::class.java))
            return
        }
        val intent = Intent(this, PaathDetailActivity::class.java)
        intent.putExtra("ITEM_ID", id)
        intent.putExtra("PAATH_NAME", name)
        intent.putExtra("IS_HINDI", tvLanguage.text.toString().contains("Hi"))
        intent.putExtra("IS_BHAJAN", false)
        startActivity(intent)
    }

    private fun setLanguageHindi() {
        tvPaathTitle.text = "पाठ"
        val hindiTitles = arrayOf(
            "श्री हनुमान चालीसा", "श्री बजरंग बाण", "संकटमोचन हनुमान अष्टक",
            "श्री हनुमान स्तवन", "श्री मारुति स्तोत्रम", "श्री हनुमान मंत्र",
            "श्री हनुमान बाहुक", "सुंदरकांड पाठ", "श्री राम स्तुति",
            "भय प्रकट कृपाला", "शिव पंचाक्षर स्तोत्रम", "श्री हनुमान आरती"
        )
        itemTextViews.forEachIndexed { index, textView ->
            if (index < hindiTitles.size) textView.text = hindiTitles[index]
        }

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
        val englishTitles = arrayOf(
            "Shree Hanuman Chalisa", "Shree Bajrang Baan", "Sankatmochan Hanuman Ashtak",
            "Shree Hanuman Stavan", "Shree Maruti Strotram", "Shree Hanuman Mantra",
            "Shree hanuman Bahuk", "Sunderkand Paath", "Shree Ram Stuti",
            "Bhay Prakat Kripala", "Shiv Panchkshar Strotram", "Shree hanuman Aarti"
        )
        itemTextViews.forEachIndexed { index, textView ->
            if (index < englishTitles.size) textView.text = englishTitles[index]
        }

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