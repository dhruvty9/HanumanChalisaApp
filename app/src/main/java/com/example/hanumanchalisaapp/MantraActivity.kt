package com.example.hanumanchalisaapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hanumanchalisaapp.databinding.ActivityMantraBinding

class MantraActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMantraBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Edge-to-edge enable (Ab layout status bar ke niche tak jayega)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityMantraBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. STATUS BAR COLOR
        window.statusBarColor = Color.parseColor("#FF6600")

        // 3. Status bar ke height jitna gap handle karein
        ViewCompat.setOnApplyWindowInsetsListener(binding.appBar) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Existing padding (12dp) + status bar height
            view.setPadding(view.paddingLeft, systemBars.top + 20, view.paddingRight, view.paddingBottom)
            insets
        }

        binding.ivLogo.setOnClickListener { /* Static logo */ }

        // Default language set to Hindi as requested
        updateLanguageTexts("Hindi")
        binding.tvLanguage.text = "Hi▼"

        // Language Selector
        binding.tvLanguage.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menu.add("English")
            popup.menu.add("Hindi")
            popup.setOnMenuItemClickListener { menuItem ->
                val selectedLang = menuItem.title.toString()
                binding.tvLanguage.text = if (selectedLang == "Hindi") "Hi▼" else "En▼"
                updateLanguageTexts(selectedLang)
                true
            }
            popup.show()
        }
    }

    private fun updateLanguageTexts(language: String) {
        if (language == "Hindi") {
            binding.tvTitle.text = "श्री हनुमान मंत्र"
            binding.tvMantraIntro.text = "हनुमान जी के कुछ महत्वपूर्ण मंत्र, जिनसे सभी प्रकार के कष्टों का निवारण हो सकता है।"
            binding.tvMantra1Title.text = "श्री हनुमान मूल मंत्र"
            binding.tvMantra1Content.text = "॥ ॐ ह्रां ह्रीं ह्रूं ह्रैं ह्रौं ह्रः ॥"
            binding.tvMantra2Title.text = "द्वादशाक्षर हनुमान मंत्र"
            binding.tvMantra2Content.text = "॥ ॐ हुं हनुमंते रुद्रात्मकाय हुं फट् ॥"
            binding.tvMantra3Title.text = "दुख निवारण हनुमान मंत्र"
            binding.tvMantra3Content.text = "॥ ॐ हुं हनुमंताय नमः ॥"
            binding.tvMantra4Title.text = "संकट मोचन हनुमान मंत्र"
            binding.tvMantra4Content.text = "॥ ॐ नमो हनुमते रुद्रावताराय सर्वशत्रुसहारणाय हरय ॥\n॥ सर्ववशीकरणाय रामदूताय स्वाहा ॥"
            binding.tvMantra5Title.text = "मनोकामना पूर्ति मंत्र"
            binding.tvMantra5Content.text = "॥ ॐ हनुमते नमः ॥\n॥ ॐ वायु पुत्राय नमः ॥\n॥ ॐ रुद्राय नमः ॥"
            binding.tvMantra6Title.text = "भय नाशक हनुमान मंत्र"
            binding.tvMantra6Content.text = "॥ अंजनेयाय विद्महे वायुपुत्राय धीमहि।\nतन्नो हनुमत् प्रचोदयात् ॥"
            binding.tvMantra7Title.text = "कार्य सिद्धि हनुमान मंत्र"
            binding.tvMantra7Content.text = "॥ ॐ हनुमते नमः ॥"
        } else {
            binding.tvTitle.text = "Shree Hanuman Mantra"
            binding.tvMantraIntro.text = "Some important mantras of Hanuman ji, by which all kinds of suffering can be solved."
            binding.tvMantra1Title.text = "Shree Hanuman Mool Mantra"
            binding.tvMantra1Content.text = "II Om Hram Hrim Hram Hraim Hraum Hrah II"
            binding.tvMantra2Title.text = "Dwadasakshara Hanuman Mantra"
            binding.tvMantra2Content.text = "II OM HUM HANUMANTE\nRUDRATMAKAYA HUM PHAT II"
            binding.tvMantra3Title.text = "Trouble Removal Mantra"
            binding.tvMantra3Content.text = "II Om Hum Hanumantaaya Namah II"
            binding.tvMantra4Title.text = "Sankat Mochan Mantra"
            binding.tvMantra4Content.text = "II Om Namo Hanumate Rudravataraya Sarvashatrusaharanaya Haraya II"
            binding.tvMantra5Title.text = "Wish Fulfillment Mantra"
            binding.tvMantra5Content.text = "II Om Hanumate Namah II\nII Om Vayu Putray Namah II"
            binding.tvMantra6Title.text = "Fear Protection Mantra"
            binding.tvMantra6Content.text = "II Anjaneyaya Vidmahe\nVayuputraya Dhimahi\nTanno Hanumah Prachodayat II"
            binding.tvMantra7Title.text = "Karya Siddhi Mantra"
            binding.tvMantra7Content.text = "II Om Hanumate Namah II"
        }
    }
}
