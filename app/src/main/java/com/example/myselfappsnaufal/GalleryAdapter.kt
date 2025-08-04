package com.example.myselfappsnaufal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class GalleryAdapter(
    private val galleryList: List<GalleryModel>
) : RecyclerView.Adapter<GalleryAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgGallery: ImageView = view.findViewById(R.id.imgGallery)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_gallery, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = galleryList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.imgGallery.setImageResource(galleryList[position].imageResId)

    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2
