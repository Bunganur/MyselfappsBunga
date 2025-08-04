package com.example.myselfappsnaufal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import android.view.View

class WalkthroughActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_walkthrough)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val adapter = WalkthroughAdapter(this)
        viewPager.adapter = adapter


        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnSkip = findViewById<Button>(R.id.btnSkip)
        val btnMulai = findViewById<Button>(R.id.btnMulai)


        btnNext.setOnClickListener {
            val currentItem = viewPager.currentItem
            if (currentItem < 2) {
                viewPager.currentItem = currentItem + 1
            }
        }

        btnSkip.setOnClickListener {
            goToMainActivity()
        }

        btnMulai.setOnClickListener {
            goToMainActivity()
        }


        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)

                if (position == 2) {
                    btnNext.visibility = View.GONE
                    btnSkip.visibility = View.GONE
                    btnMulai.visibility = View.VISIBLE
                } else {
                    btnNext.visibility = View.VISIBLE
                    btnSkip.visibility = View.VISIBLE
                    btnMulai.visibility = View.GONE
                }
            }
        })

        // Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2




    }

    //Fungsi untuk pindah ke Main Activity
    private fun goToMainActivity() {

        //Agar Walkthrough hanya muncul sekali
        val sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putBoolean("walkthroughFinished", true)
        editor.apply()

        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

}