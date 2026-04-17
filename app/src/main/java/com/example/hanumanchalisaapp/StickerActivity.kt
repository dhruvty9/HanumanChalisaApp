package com.example.hanumanchalisaapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.hanumanchalisaapp.databinding.ActivityStickerBinding

class StickerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStickerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStickerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Status bar perfect orange
        window.statusBarColor = Color.parseColor("#FF6600")

        setupStickerGrid()

        binding.ivMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.END)
        }
        binding.btnWhatsapp.setOnClickListener {
            val intent = Intent()
            intent.action = "com.whatsapp.intent.action.ENABLE_STICKER_PACK"
            intent.putExtra("sticker_pack_id", "hanuman_pack_1")
            intent.putExtra("sticker_pack_authority", "com.example.hanumanchalisaapp.sticker_content_provider")
            intent.putExtra("sticker_pack_name", "Hanuman Stickers")

            try {
                startActivityForResult(intent, 200)
            } catch (e: Exception) {
                Toast.makeText(this, "WhatsApp not installed!", Toast.LENGTH_SHORT).show()
            }
        }

        setupDrawer()
    }

    private fun setupStickerGrid() {
        // Apne stickers ke naam yahan add karein
        val stickerList = listOf(
            R.drawable.sticker1,
            R.drawable.sticker2,
            R.drawable.sticker3,
            R.drawable.sticker4,
            R.drawable.sticker5,
            R.drawable.sticker6,
            R.drawable.sticker7,
            R.drawable.sticker8,
            R.drawable.sticker9,


            // Jitne chahiye utne add karein
        )

        // 2. Adapter set karein
        val adapter = StickerAdapter(stickerList)
        binding.rvStickers.layoutManager = androidx.recyclerview.widget.GridLayoutManager(this, 3)
        binding.rvStickers.adapter = adapter
    }

    private fun setupDrawer() {
        // 1. Dashboard
        binding.navDrawerDashboard.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
        }

        // 2. Paath
        binding.navDrawerPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
            finish()
        }

        // 3. Bhajan
        binding.navDrawerBhajan.setOnClickListener {
            startActivity(Intent(this, BhajanActivity::class.java))
            finish()
        }

        // 4. Hindi Calendar
        binding.navDrawerHindiCalendar.setOnClickListener {
            startActivity(Intent(this, HindiCalendarActivity::class.java))
            finish()
        }

        // 5. 108 Naam
        binding.navDrawer108Naam.setOnClickListener {
            startActivity(Intent(this, OneZeroEightNaamActivity::class.java))
            finish()
        }

        // 6. Wallpaper
        binding.navDrawerWallpaper.setOnClickListener {
            startActivity(Intent(this, WallpaperActivity::class.java))
            finish()
        }

        // 7. Sticker (Isi page par hain to sirf drawer close karein)
        binding.navDrawerSticker.setOnClickListener {
            binding.drawerLayout.closeDrawers()
        }
        binding.navDrawerRaamNaam.setOnClickListener {
            startActivity(Intent(this, RaamNaamActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }
        binding.navDrawerPrivacyPolicy.setOnClickListener {
            startActivity(Intent(this, PrivacyPolicyActivity::class.java))
            binding.drawerLayout.closeDrawers()
        }

    }


}