package com.example.hanumanchalisaapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hanumanchalisaapp.databinding.ActivityPhoneLoginBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PhoneLoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPhoneLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Setup UI
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityPhoneLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Status bar padding
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        // 3. Agar pehle se login hai to seedha main screen pe bhejo
        val prefs = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        if (prefs.getBoolean("is_logged_in", false)) {
            goToMain()
            return
        }

        // 4. Proceed button click
        binding.btnProceed.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()

            // Basic validation
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (phone.isEmpty() || phone.length < 10) {
                Toast.makeText(this, "Please enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // API call karo
            callLoginApi(name, phone)
        }
    }

    private fun callLoginApi(name: String, phone: String) {
        // Loading state
        binding.btnProceed.isEnabled = false
        binding.tvProceedText.text = "Please wait..."

        val request = LoginRequest(name = name, phone = phone, action = "proceed")

        Retrofitinstance.apiinterface.login(request).enqueue(object : Callback<responseDataClass> {

            override fun onResponse(call: Call<responseDataClass>, response: Response<responseDataClass>) {
                binding.btnProceed.isEnabled = true
                binding.tvProceedText.text = "Proceed"

                if (response.isSuccessful) {
                    val body = response.body()

                    // SharedPreferences mein save karo
                    val prefs = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
                    prefs.edit().apply {
                        putBoolean("is_logged_in", true)
                        putString("user_name", body?.data?.name ?: name)
                        putString("user_phone", body?.data?.phone ?: phone)
                        putString("user_id", body?.user_id ?: "")
                        apply()
                    }

                    Toast.makeText(this@PhoneLoginActivity, "🙏 Welcome, $name!", Toast.LENGTH_SHORT).show()
                    goToMain()

                } else {
                    // Server ne error diya — phir bhi locally save karo taaki app chale
                    saveLocally(name, phone)
                    Toast.makeText(this@PhoneLoginActivity, "🙏 Welcome, $name!", Toast.LENGTH_SHORT).show()
                    goToMain()
                }
            }

            override fun onFailure(call: Call<responseDataClass>, t: Throwable) {
                binding.btnProceed.isEnabled = true
                binding.tvProceedText.text = "Proceed"

                // Network error — locally save karo
                saveLocally(name, phone)
                Toast.makeText(this@PhoneLoginActivity, "🙏 Welcome, $name! (Offline mode)", Toast.LENGTH_SHORT).show()
                goToMain()
            }
        })
    }

    private fun saveLocally(name: String, phone: String) {
        val prefs = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        prefs.edit().apply {
            putBoolean("is_logged_in", true)
            putString("user_name", name)
            putString("user_phone", phone)
            apply()
        }
    }

    private fun goToMain() {
        startActivity(Intent(this, HanumanChalisaActivity::class.java))
        finish()
    }
}
