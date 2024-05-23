package com.susaidsekuad.skidotrack.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getColor
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.Histori

class HistoriAdapter(
    private val context: Context,
    private val historiList: ArrayList<Histori>,
    private val jkAnak: String
) : RecyclerView.Adapter<HistoriAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoriAdapter.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_histori, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: HistoriAdapter.ViewHolder, position: Int) {
        val histori = historiList[position]

        holder.tanggal.text = histori.tanggal
        holder.beratBadan.text = histori.beratBadan
        holder.tinggiBadan.text = histori.tinggiBadan
        holder.umur.text = histori.umur
        Glide.with(context).load(histori.fotoAnak).into(holder.fotoAnak)

        if (jkAnak != "Laki-Laki") {
            holder.tanggal.setTextColor(getColor(context, R.color.darkPink))
            holder.card.setCardBackgroundColor(getColor(context, R.color.pink))
        }
    }

    override fun getItemCount(): Int {
        return historiList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.card)
        val tanggal: TextView = itemView.findViewById(R.id.tanggal)
        val fotoAnak: ImageView = itemView.findViewById(R.id.fotoAnak)
        val beratBadan: TextView = itemView.findViewById(R.id.beratBadan)
        val tinggiBadan: TextView = itemView.findViewById(R.id.tinggiBadan)
        val umur: TextView = itemView.findViewById(R.id.umur)
    }
}