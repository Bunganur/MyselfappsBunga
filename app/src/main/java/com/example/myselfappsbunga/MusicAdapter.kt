package com.example.myselfappsbunga

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MusicAdapter(private val musicList: List<MusicModel>) :
    RecyclerView.Adapter<MusicAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val photo: ImageView = view.findViewById(R.id.imgMusicCover)
        val title: TextView = view.findViewById(R.id.txtMusicTitle)
        val artist: TextView = view.findViewById(R.id.txtMusicArtist)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_music, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val music = musicList[position]
        holder.photo.setImageResource(music.photo)
        holder.title.text = music.title
        holder.artist.text = "${music.artist} • ${music.album}"
    }

    override fun getItemCount(): Int = musicList.size
}