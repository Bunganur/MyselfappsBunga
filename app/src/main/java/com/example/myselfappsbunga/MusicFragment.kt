package com.example.myselfappsbunga

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MusicFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_music_video, container, false)

        val rvMusic: RecyclerView = view.findViewById(R.id.rvMusicList)
        rvMusic.layoutManager = LinearLayoutManager(context)
        rvMusic.isNestedScrollingEnabled = false

        val musicList = listOf(
            MusicModel(R.drawable.lagu_1, "Golden Hour", "Kacey Musgraves", "Golden Hour"),
            MusicModel(R.drawable.lagu_2, "Bohemian Rhapsody", "Queen", "A Night at the Opera"),
            MusicModel(R.drawable.lagu_3, "Shape of You", "Ed Sheeran", "÷ (Divide)"),
            MusicModel(R.drawable.lagu_1, "As It Was", "Harry Styles", "Harry's House"),
            MusicModel(R.drawable.lagu_2, "Blinding Lights", "The Weeknd", "After Hours")
        )
        val musicAdapter = MusicAdapter(musicList)
        rvMusic.adapter = musicAdapter

        val rvVideo: RecyclerView = view.findViewById(R.id.rvVideoList)
        rvVideo.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        val videoList = listOf(
            VideoModel(R.drawable.trip, "Me and Mom", "Bunga"),
            VideoModel(R.drawable.game, "OneState RP", "Bunga"),
            VideoModel(R.drawable.game, "Ravenclaw", "Noy"),
            VideoModel(R.drawable.trip, "Travel to Vietnam", "My Mom")
        )
        val videoAdapter = VideoAdapter(videoList)
        rvVideo.adapter = videoAdapter

        return view
    }
}