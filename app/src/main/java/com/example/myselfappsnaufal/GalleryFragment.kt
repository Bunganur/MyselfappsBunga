package com.example.myselfappsnaufal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryFragment : Fragment() {


    private lateinit var rvGallery: RecyclerView
    private lateinit var galleryList: ArrayList<GalleryModel>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_gallery, container, false)


        rvGallery = view.findViewById(R.id.rvGallery)
        rvGallery.layoutManager = GridLayoutManager(requireContext(), 2) // 2 kolom
        rvGallery.setHasFixedSize(true)


        galleryList = ArrayList()
        galleryList.add(GalleryModel(R.drawable.foto_profile))
        galleryList.add(GalleryModel(R.drawable.foto_naufal2))



        val adapter = GalleryAdapter(galleryList)
        rvGallery.adapter = adapter

        return view
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2
