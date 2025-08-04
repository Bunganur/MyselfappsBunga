package com.example.myselfappsnaufal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DailyActivityAdapter(
    private val activityList: List<DailyActivityModel>
) : RecyclerView.Adapter<DailyActivityAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgActivity: ImageView = view.findViewById(R.id.imgActivity)
        val txtActivityName: TextView = view.findViewById(R.id.txtActivityName)
        val txtActivityTime: TextView = view.findViewById(R.id.txtActivityTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_daily_activity, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = activityList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = activityList[position]
        holder.imgActivity.setImageResource(item.imageResId)
        holder.txtActivityName.text = item.name
        holder.txtActivityTime.text = item.time
    }
}

// Tanggal Pengerjaan : 4 Agustus 2025
// NIM : 10122078
// Nama : Muhammad Naufal Pratama
// Kelas : IF-2