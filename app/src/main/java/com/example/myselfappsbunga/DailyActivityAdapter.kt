package com.example.myselfappsbunga

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DailyActivityAdapter(private val activityList: List<DailyActivityModel>) :
    RecyclerView.Adapter<DailyActivityAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val photo: ImageView = view.findViewById(R.id.imgActivity)
        val title: TextView = view.findViewById(R.id.txtTitleActivity)
        val time: TextView = view.findViewById(R.id.txtTimeActivity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_daily_activity, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val activity = activityList[position]
        holder.photo.setImageResource(activity.photo)
        holder.title.text = activity.title
        holder.time.text = activity.time
    }

    override fun getItemCount(): Int = activityList.size
}