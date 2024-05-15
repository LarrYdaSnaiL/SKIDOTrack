package com.susaidsekuad.skidotrack.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.ProfilAnak

class ProfilAnakAdapter(
    private val context: Context,
    private val list: ArrayList<ProfilAnak>,
    private val jkAnak: String,
    private val currentAnak: String
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_profil, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val profilAnak = list[position]
        val v = holder as ViewHolder

        Glide.with(context)
            .load(profilAnak.fotoAnak)
            .into(v.fotoAnak)
        v.namaLengkap.text = profilAnak.namaLengkap
        v.jenisKelamin.text = profilAnak.jenisKelamin

        if (v.jenisKelamin.text != "Laki-Laki") {
            if (v.namaLengkap.text == currentAnak) {
                v.card.setCardBackgroundColor(
                    AppCompatResources.getColorStateList(
                        context,
                        R.color.pink
                    )
                )
            } else {
                v.card.setCardBackgroundColor(
                    AppCompatResources.getColorStateList(
                        context,
                        R.color.lightPink
                    )
                )
                v.card.setOnClickListener {
                    onItemClickCallback.onItemClicked(list[holder.bindingAdapterPosition])
                }
            }
        } else {
            if (v.namaLengkap.text == currentAnak) {
                v.card.setCardBackgroundColor(
                    AppCompatResources.getColorStateList(
                        context,
                        R.color.blue
                    )
                )
            } else {
                v.card.setCardBackgroundColor(
                    AppCompatResources.getColorStateList(
                        context,
                        R.color.lightBlue
                    )
                )
                v.card.setOnClickListener {
                    onItemClickCallback.onItemClicked(list[holder.bindingAdapterPosition])
                }
            }
        }
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: ProfilAnak)
    }

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.card)

        val namaLengkap: TextView = itemView.findViewById(R.id.namaAnak)
        val fotoAnak: ImageView = itemView.findViewById(R.id.fotoAnak)
        val jenisKelamin: TextView = itemView.findViewById(R.id.jenisKelamin)
    }
}