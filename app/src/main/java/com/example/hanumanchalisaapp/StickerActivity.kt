package com.example.hanumanchalisaapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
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
        // Drawing item clicks (Dashboard etc)
        binding.navDrawerDashboard.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
        }
        binding.navDrawerPaath.setOnClickListener {
            startActivity(Intent(this, PaathActivity::class.java))
            finish()
        }
        binding.navDrawerBhajan.setOnClickListener {
            startActivity(Intent(this, BhajanActivity::class.java))
            finish()
        }
        binding.navDrawerHindiCalendar.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
        }
        binding.navDrawerDashboard.setOnClickListener {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
        }

    }

}