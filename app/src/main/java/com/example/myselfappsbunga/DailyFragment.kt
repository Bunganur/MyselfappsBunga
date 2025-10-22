package com.example.myselfappsbunga

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DailyFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_daily, container, false)
        val rvDailyActivity: RecyclerView = view.findViewById(R.id.rvDailyActivity)
        rvDailyActivity.layoutManager = LinearLayoutManager(context)

        // Membuat daftar data Daily Activity
        val dailyActivityList = listOf(
            DailyActivityModel(R.drawable.foto_bangun, "Bangun Pagi", "05:00 AM"),
            DailyActivityModel(R.drawable.foto_mandi, "Mandi dan Bersiap", "06:00 AM"),
            DailyActivityModel(R.drawable.foto_makan, "Sarapan Ringan", "07:00 AM"),
            DailyActivityModel(R.drawable.foto_bangun, "Sesi Workout", "09:00 AM"),
            DailyActivityModel(R.drawable.foto_mandi, "Mengerjakan Tugas Kuliah", "11:00 AM"),
            DailyActivityModel(R.drawable.foto_makan, "Makan Siang", "01:00 PM")
        )
        // Set Adapter
        val dailyAdapter = DailyActivityAdapter(dailyActivityList)
        rvDailyActivity.adapter = dailyAdapter
        val rvFriends: RecyclerView = view.findViewById(R.id.rvFriends)
        rvFriends.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        // Membuat daftar data Teman
        val friendList = listOf(
            FriendModel(R.drawable.foto_laura, "Laura"),
            FriendModel(R.drawable.foto_nabil, "Nabil"),
            FriendModel(R.drawable.foto_laura, "Jamal"),
            FriendModel(R.drawable.foto_nabil, "Siti"),
            FriendModel(R.drawable.foto_laura, "Yanto")
        )
        // Set Adapter
        val friendAdapter = FriendAdapter(friendList)
        rvFriends.adapter = friendAdapter

        return view
    }
}