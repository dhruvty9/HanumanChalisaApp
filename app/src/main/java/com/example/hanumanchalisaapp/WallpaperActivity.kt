package com.example.hanumanchalisaapp
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.hanumanchalisaapp.databinding.ActivityWallpaperBinding

class WallpaperActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWallpaperBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. ViewBinding Setup
        binding = ActivityWallpaperBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupDrawerClicks()

        // 2. StatusBar Color Logic (Orange color)
        window.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
        window.statusBarColor = Color.parseColor("#FF6600")

        // 3. Grid setup (2 Columns)
        setupWallpaperGrid()

        // 4. Menu Button (Drawer open karne ke liye)
        binding.ivMenu.setOnClickListener {
            // Right side se drawer khulne ke liye GravityCompat.END
            binding.drawerLayout.openDrawer(GravityCompat.END)
        }

        binding.ivBackLogo.setOnClickListener {
            finish()
        }

        // 6. Language Selector Logic
        binding.tvLanguage.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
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
    private fun setupDrawerClicks() {
        // 1. Dashboard / Home par jaane ke liye
        binding.navDrawerDashboard.setOnClickListener {
            val intent = Intent(this, HanumanChalisaActivity::class.java)
            startActivity(intent)
            finish() // Current activity band karne ke liye
        }

        // 2. Paath Activity par jaane ke liye
        binding.navDrawerPaath.setOnClickListener {
            val intent = Intent(this, PaathActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 3. 108 Naam Activity par jaane ke liye
        binding.navDrawer108Naam.setOnClickListener {
            val intent = Intent(this, OneZeroEightNaamActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 4. Isi page (Wallpaper) par hai to drawer close kar dein
        binding.navDrawerWallpaper.setOnClickListener {
            binding.drawerLayout.closeDrawer(GravityCompat.END)
        }
        binding.navDrawerBhajan.setOnClickListener {
            val intent = Intent(this, BhajanActivity::class.java)
            startActivity(intent)
            finish()
        }
        binding.navDrawerHindiCalander.setOnClickListener {
            val intent = Intent(this, HindiCalendarActivity::class.java)
            startActivity(intent)
            finish()
        }
        binding.navDrawerRaamNaam.setOnClickListener {
            val intent = Intent(this, RaamNaamActivity::class.java)
            startActivity(intent)
            finish()
        }
        binding.navDrawerSticker.setOnClickListener {
            val intent = Intent(this, StickerActivity::class.java)
             startActivity(intent)
           finish()
        }

        binding.navDrawerPrivacyPolicy.setOnClickListener {
            val intent = Intent(this, PrivacyPolicyActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.drawerLayout.closeDrawers()
    }

    private fun setupWallpaperGrid() {
        // Apni photos ke naam drawable folder se check kar lein
        val wallpaperList = listOf(
            R.drawable.wall1,
            R.drawable.wall2,
            R.drawable.wall3,
            R.drawable.wall4 ,
            R.drawable.wall5,
            R.drawable.wall6,
            R.drawable.wall7,
            R.drawable.wall8

        )
        val adapter = WallpaperAdapter(wallpaperList)
        binding.rvWallpapers.layoutManager = GridLayoutManager(this, 2)
        binding.rvWallpapers.adapter = WallpaperAdapter(wallpaperList)

        // 3. Status Bar ke niche content na dabe isliye padding add karein (Optional fix)
        binding.rvWallpapers.setPadding(0, 120, 0, 0) // Agar wall1 upar chup raha hai
        binding.rvWallpapers.clipToPadding = false
    }

    private fun setLanguageHindi() {
        binding.navDrawerDashboard.text = "डैशबोर्ड"
        binding.navDrawerPaath.text = "पाठ"
        binding.navDrawerBhajan.text = "भजन"
        binding.navDrawerHindiCalander.text = "हिंदी कैलेंडर"
        binding.navDrawer108Naam.text = "१०८ नाम"
        binding.navDrawerWallpaper.text = "वॉलपेपर"
        binding.navDrawerSticker.text = "स्टिकर"
        binding.navDrawerRaamNaam.text = "राम नाम"
        binding.navDrawerPrivacyPolicy.text = "गोपनीयता नीति"
    }

    private fun setLanguageEnglish() {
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