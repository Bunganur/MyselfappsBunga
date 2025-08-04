package com.example.myselfappsnaufal

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)


        val btnContactMe = view.findViewById<Button>(R.id.btnContactMe)
        val btnFindMe = view.findViewById<Button>(R.id.btnFindMe)
        val btnAbout = view.findViewById<Button>(R.id.btnAbout)


        btnContactMe.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:082130302842") // Ganti dengan nomor kamu
            startActivity(intent)
        }

        btnFindMe.setOnClickListener {

            val gmmIntentUri = Uri.parse("geo:48.1351,11.5820?q=Munich,+Germany")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            //mapIntent.setPackage("com.google.android.apps.maps")


            if (mapIntent.resolveActivity(requireActivity().packageManager) != null) {
                startActivity(mapIntent)
            }
        }

        btnAbout.setOnClickListener {
            val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_about, null)

            val dialog = androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setView(dialogView)
                .setCancelable(true)
                .setPositiveButton("Tutup") { dialogInterface, _ ->
                    dialogInterface.dismiss()
                }
                .create()

            dialog.show()
        }


        return view
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2