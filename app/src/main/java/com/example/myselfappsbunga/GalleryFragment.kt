package com.example.myselfappsbunga

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_gallery, container, false)

        val rvGallery: RecyclerView = view.findViewById(R.id.rvGallery)
        rvGallery.layoutManager = GridLayoutManager(context, 3)
        val galleryList = listOf(
            GalleryModel(R.drawable.foto_profile),
            GalleryModel(R.drawable.foto_naufal2),
            GalleryModel(R.drawable.foto_laura),
            GalleryModel(R.drawable.foto_nabil),
            GalleryModel(R.drawable.trip),
            GalleryModel(R.drawable.game),
            GalleryModel(R.drawable.lagu_1),
            GalleryModel(R.drawable.lagu_2),
            GalleryModel(R.drawable.lagu_3)
        )

        // Set Adapter
        val galleryAdapter = GalleryAdapter(galleryList)
        rvGallery.adapter = galleryAdapter

        return view
    }
}