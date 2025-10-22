package com.example.myselfappsbunga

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
        val btnSendMail = view.findViewById<Button>(R.id.btnSendMail)
        val btnSocialMedia = view.findViewById<Button>(R.id.btnSocialMedia)
        val btnFindMe = view.findViewById<Button>(R.id.btnFindMe)
        val btnAbout = view.findViewById<Button>(R.id.btnAbout)

        btnContactMe.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:081510873578")
            startActivity(intent)
        }

        btnSendMail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:bunga.10122200@mahasiswa.unikom.ac.id")
                putExtra(Intent.EXTRA_SUBJECT, "Pesan dari Aplikasi Bunga Apps")
            }
            startActivity(Intent.createChooser(intent, "Kirim email menggunakan..."))
        }

        btnSocialMedia.setOnClickListener {
            val uri = Uri.parse("https://www.instagram.com/bunga.nurhaliza.14")
            val webIntent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(webIntent)
        }

        btnFindMe.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:48.148159,11.565860?q=Lokasi+Bunga+Haliza")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)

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