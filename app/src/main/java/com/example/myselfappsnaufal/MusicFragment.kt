package com.example.myselfappsnaufal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MusicFragment : Fragment() {

    private lateinit var rvMusic: RecyclerView
    private lateinit var rvVideo: RecyclerView
    private lateinit var musicList: ArrayList<MusicModel>
    private lateinit var videoList: ArrayList<VideoModel>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_music_video, container, false)


        rvMusic = view.findViewById(R.id.rvMusic)
        rvVideo = view.findViewById(R.id.rvVideo)


        rvMusic.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvMusic.setHasFixedSize(true)

        rvVideo.layoutManager = LinearLayoutManager(requireContext())
        rvVideo.setHasFixedSize(true)


        musicList = arrayListOf(
            MusicModel(R.drawable.lagu_1, "Yono Bakrie - Lahuful Mahfuz"),
            MusicModel(R.drawable.lagu_kedua, "Jedakelana - Bicara Waktu"),
            MusicModel(R.drawable.lagu_ketiga, "Yono Bakrie - Spongbob")
        )

        videoList = arrayListOf(
            VideoModel(R.drawable.daily_vlogs, "My Travel Vlog"),
            VideoModel(R.drawable.workout_routine, "Workout Routine"),
        )


        rvMusic.adapter = MusicAdapter(musicList)
        rvVideo.adapter = VideoAdapter(videoList)

        return view
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2
