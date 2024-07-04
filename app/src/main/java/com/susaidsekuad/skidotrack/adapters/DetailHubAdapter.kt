package com.susaidsekuad.skidotrack.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.DetailHub

class DetailHubAdapter(
    private val context: Context,
    private val list: List<DetailHub>,
    private val jkAnak: String
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.table_nutrisi, parent, false)
        return ViewHolder(itemView)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val detailHub = list[position]

        val viewHolder = holder as ViewHolder

        viewHolder.kandungan.text = detailHub.kandungan
        viewHolder.besaran.text = detailHub.besaran

        if (jkAnak == "Perempuan") {
            viewHolder.kandungan.setBackgroundResource(R.drawable.hub_table_cewe)
            viewHolder.besaran.setBackgroundResource(R.drawable.hub_table_cewe)

            viewHolder.kandungan.setTextColor(ContextCompat.getColor(context, R.color.darkPink))
            viewHolder.besaran.setTextColor(ContextCompat.getColor(context, R.color.darkPink))
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val kandungan: TextView = itemView.findViewById(R.id.tvKandungan)
        val besaran: TextView = itemView.findViewById(R.id.tvBesaran)
    }
}