package com.example.myselfappsnaufal

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Fragment pertama saat dibuka
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }

        // Event saat menu ditekan
        bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_home -> replaceFragment(HomeFragment())
                R.id.menu_daily -> replaceFragment(DailyFragment())
                R.id.menu_gallery -> replaceFragment(GalleryFragment())
                R.id.menu_music -> replaceFragment(MusicFragment())
                R.id.menu_profile -> replaceFragment(ProfileFragment())
            }
            true
        }
    }

    // Fungsi ganti fragment
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2
