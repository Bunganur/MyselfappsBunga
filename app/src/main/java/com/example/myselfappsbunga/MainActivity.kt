package com.example.myselfappsbunga

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.myselfappsbunga.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navView: BottomNavigationView = binding.bottomNavigation

        navView.setOnItemSelectedListener { item ->
            var selectedFragment: Fragment? = null
            when (item.itemId) {
                R.id.menu_home -> selectedFragment = HomeFragment()
                R.id.menu_daily -> selectedFragment = DailyFragment()
                R.id.menu_gallery -> selectedFragment = GalleryFragment()
                R.id.menu_music -> selectedFragment = MusicFragment()
                R.id.menu_profile -> selectedFragment = ProfileFragment()
            }

            if (selectedFragment != null) {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, selectedFragment)
                    .commit()
            }

            true
        }

        if (savedInstanceState == null) {
        //    navView.selectedItemId = R.id.menu_home
        }
    }
}