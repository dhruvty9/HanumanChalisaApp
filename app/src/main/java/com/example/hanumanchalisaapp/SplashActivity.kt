package com.example.hanumanchalisaapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Find the logo image view
        val logo: ImageView = findViewById(R.id.splash_logo)
        
        // Load and start animation
        val animation = AnimationUtils.loadAnimation(this, R.anim.splash_anim)
        logo.startAnimation(animation)

        // Delay for 2.5 seconds (2500 ms) and transition to main activity
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, HanumanChalisaActivity::class.java)
            startActivity(intent)
            finish() // Close splash activity so it's not in the back stack
        }, 2500)
    }
}
