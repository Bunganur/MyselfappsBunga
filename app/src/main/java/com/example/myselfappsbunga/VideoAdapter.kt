package com.example.myselfappsbunga

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VideoAdapter(private val videoList: List<VideoModel>) :
    RecyclerView.Adapter<VideoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val thumbnail: ImageView = view.findViewById(R.id.imgVideoThumbnail)
        val title: TextView = view.findViewById(R.id.txtVideoTitle)
        val creator: TextView = view.findViewById(R.id.txtVideoCreator)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val video = videoList[position]
        holder.thumbnail.setImageResource(video.thumbnail)
        holder.title.text = video.title
        holder.creator.text = video.creator
    }

    override fun getItemCount(): Int = videoList.size
}