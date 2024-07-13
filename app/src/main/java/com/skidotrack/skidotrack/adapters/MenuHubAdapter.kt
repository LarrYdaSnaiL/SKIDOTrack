package com.skidotrack.skidotrack.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.MenuHub

class MenuHubAdapter(
    private val context: Context,
    private val list: List<MenuHub>,
    private val jkAnak: String
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_menu, parent, false)
        return ViewHolder(itemView)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val menuHub = list[position]

        val viewHolder = holder as ViewHolder

        if (jkAnak != "Laki-Laki") {
            viewHolder.namaMasakan.setTextColor(ContextCompat.getColor(context, R.color.darkPink))
        }

        viewHolder.namaMasakan.text = "${menuHub.id}. ${menuHub.namaMasakan}"

        viewHolder.videoYoutube.settings.javaScriptEnabled = true

        val videoId = menuHub.linkYoutube.toString().replace("https://youtu.be/", "")
        viewHolder.videoYoutube.loadData(
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/$videoId\" frameborder=\"0\" allowfullscreen></iframe>",
            "text/html",
            "utf-8"
        )
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val namaMasakan: TextView = itemView.findViewById(R.id.title)
        val videoYoutube: WebView = itemView.findViewById(R.id.videoYoutube)
    }
}