package com.example.myselfappsbunga

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.WindowManager // IMPORT KRUSIAL
import androidx.appcompat.app.AppCompatActivity
import com.example.myselfappsbunga.databinding.ActivityWalkthroughBinding
import com.google.android.material.tabs.TabLayoutMediator

class WalkthroughActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWalkthroughBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING)

        binding = ActivityWalkthroughBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val viewPager = binding.viewPager
        val adapter = WalkthroughAdapter(supportFragmentManager, lifecycle)
        viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayoutIndicator, binding.viewPager) { tab, position ->
            tab.text = ""
        }.attach()

        binding.btnLewati.visibility = View.GONE
    }

    fun goToMainActivity() {
        val sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putBoolean("walkthroughFinished", true)
        editor.apply()

        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}