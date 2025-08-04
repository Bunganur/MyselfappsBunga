package com.example.myselfappsnaufal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DailyFragment : Fragment() {

    private lateinit var rvDailyActivity: RecyclerView
    private lateinit var dailyList: ArrayList<DailyActivityModel>


    private lateinit var rvFriendsList: RecyclerView
    private lateinit var friendList: ArrayList<FriendModel>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_daily, container, false)


        rvDailyActivity = view.findViewById(R.id.rvDailyActivity)
        rvDailyActivity.layoutManager = LinearLayoutManager(requireContext())
        rvDailyActivity.setHasFixedSize(true)

        dailyList = ArrayList()
        dailyList.add(DailyActivityModel("Bangun Tidur", "05.30", R.drawable.foto_bangun))
        dailyList.add(DailyActivityModel("Mandi Pagi", "06.00", R.drawable.foto_mandi))
        dailyList.add(DailyActivityModel("Belajar", "07.00 - 10.00", R.drawable.icon_book))
        dailyList.add(DailyActivityModel("Makan Siang", "12.00", R.drawable.foto_makan))

        val adapter = DailyActivityAdapter(dailyList)
        rvDailyActivity.adapter = adapter


        rvFriendsList = view.findViewById(R.id.rvFriendsList)
        rvFriendsList.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvFriendsList.setHasFixedSize(true)

        friendList = ArrayList()
        friendList.add(FriendModel("Tonni", R.drawable.foto_toni))
        friendList.add(FriendModel("Tryana", R.drawable.foto_iyang))


        val friendAdapter = FriendAdapter(friendList)
        rvFriendsList.adapter = friendAdapter


        return view
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2

