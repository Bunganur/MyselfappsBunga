package com.example.myselfappsnaufal

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.myselfappsnaufal.databinding.ActivitySplashScreenBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashScreenActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val slideInAnim = AnimationUtils.loadAnimation(this, R.anim.slide_in)
        binding.txtLoading.startAnimation(slideInAnim)
        binding.txtNamaAplikasi.startAnimation(slideInAnim)

        lifecycleScope.launch {
            delay(5000)

            val sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE)
            val alreadySeen = sharedPref.getBoolean("walkthroughFinished", false)

            if (alreadySeen) {
                startActivity(Intent(this@SplashScreenActivity, MainActivity::class.java))
            } else {
                startActivity(Intent(this@SplashScreenActivity, WalkthroughActivity::class.java))
            }

            finish()

        }

    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2