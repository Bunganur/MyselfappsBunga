package com.example.myselfappsnaufal

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.myselfappsnaufal.WalkthroughFragmentOne
import com.example.myselfappsnaufal.WalkthroughFragmentTwo
import com.example.myselfappsnaufal.WalkthroughFragmentThree


class WalkthroughAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int {
        return 3
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> WalkthroughFragmentOne()
            1 -> WalkthroughFragmentTwo()
            2 -> WalkthroughFragmentThree()
            else -> WalkthroughFragmentOne()
        }
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2