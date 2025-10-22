package com.example.myselfappsbunga

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myselfappsbunga.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = binding.root
        binding.txtHi.text = "Selamat Datang, Bunga"
        binding.txtNIMHeader.text = "10122200 | IF-6"
        binding.txtDescription.text = "Bunga Nur Haliza (10122200), mahasiswa kelas IF-6, memiliki antusiasme tinggi di bidang peristirahatan (Tidur)."

        binding.txtTagHobby.text = "HOBBY"
        binding.txtContentHobby.text = "Tidur adalah hobi utama. Menghabiskan waktu di kasur adalah prioritas utama."

        binding.txtTagInterest.text = "INTEREST"
        binding.txtContentInterest.text = "Membaca buku adalah minat utama. Terutama buku-buku non-fiksi ringan."

        binding.txtTagMakes.text = "MAKES"
        binding.txtContentMakes.text = "Merasa sangat senang dan berenergi saat bisa tidur tanpa gangguan di waktu luang."

        binding.txtTagMikes.text = "MIKES"
        binding.txtContentMikes.text = "Sangat tidak suka sayur, terutama yang berdaun hijau dan memiliki bau yang menyengat."

        binding.txtTagCitaCita.text = "CITA-CITA"
        binding.txtContentCitaCita.text = "Menjadi orang sukses di masa depan dengan pekerjaan yang tidak menguras banyak energi."


        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}