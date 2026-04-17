package com.example.hanumanchalisaapp

import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.example.hanumanchalisaapp.databinding.ActivityPrivacyPolicyBinding

class PrivacyPolicyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPrivacyPolicyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Status Bar Orange
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
        window.statusBarColor = Color.parseColor("#FF6600")
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = false

        binding = ActivityPrivacyPolicyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Back button click
        binding.ivBack.setOnClickListener {
            finish()
        }

        // 2. Google Login click
        binding.btnGoogleLogin.setOnClickListener {
            Toast.makeText(this, "Google Login Selected", Toast.LENGTH_SHORT).show()
            // Yahan Google Sign-in ka code aayega
        }

        // 3. Phone Login click
        binding.btnPhoneLogin.setOnClickListener {
            Toast.makeText(this, "Phone Login Selected", Toast.LENGTH_SHORT).show()
            // Yahan Phone Auth ka code aayega
        }
    }
}