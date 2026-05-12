package com.example.hanumanchalisaapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hanumanchalisaapp.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth
import retrofit2.Call

import android.content.Intent

import android.widget.Toast

import retrofit2.Callback
import retrofit2.Response
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            view.setPadding(0, statusBarHeight, 0, 0)
            insets
        }

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Check if user is already logged in via SharedPreferences
        val prefs = getSharedPreferences("user_prefs", android.content.Context.MODE_PRIVATE)
        if (prefs.getBoolean("is_logged_in", false)) {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
            return
        }

        // Firebase check as fallback
        if (auth.currentUser != null) {
            startActivity(Intent(this, HanumanChalisaActivity::class.java))
            finish()
            return
        }

        // Set up click listeners
        binding.btnPhoneLogin.setOnClickListener {
            startActivity(Intent(this, PhoneLoginActivity::class.java))
        }
    }


    companion object {
        private const val TAG = "LoginActivity"
    }
}
