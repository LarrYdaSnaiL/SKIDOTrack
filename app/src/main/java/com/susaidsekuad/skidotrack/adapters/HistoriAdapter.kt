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
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_histori, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val histori = historiList[position]
        val v = holder as ViewHolder

        v.tanggal.text = histori.tanggal
        v.beratBadan.text = "${histori.beratBadan} kg"
        v.tinggiBadan.text = "${histori.tinggiBadan} cm"
        v.umur.text = histori.umur
        Glide.with(context).load(histori.fotoAnak).into(v.fotoAnak)

        if (jkAnak != "Laki-Laki") {
            v.tanggal.setTextColor(getColor(context, R.color.darkPink))
            v.card.setCardBackgroundColor(getColor(context, R.color.pink))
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