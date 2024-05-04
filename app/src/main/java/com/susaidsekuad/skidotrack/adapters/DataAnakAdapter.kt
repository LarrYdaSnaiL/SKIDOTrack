package com.susaidsekuad.skidotrack.adapters

import android.app.DatePickerDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.DataAnak
import java.util.Calendar

class DataAnakAdapter(private val context: Context, private val dataAnakList: ArrayList<DataAnak>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private lateinit var onItemClickCallback: DataAnakAdapter.OnItemClickCallback
    private lateinit var onCardClickCallback: DataAnakAdapter.OnCardClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_anak, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val anak = dataAnakList[position]

        anak.umur?.split("/")
        val viewHolder = holder as DataAnakAdapter.ViewHolder

        holder.namaLengkap.text = anak.namaLengkap
        holder.umur.text = anak.umur
        holder.jenisKelamin.text = anak.jenisKelamin
        Glide.with(context).load(anak.fotoAnak).into(holder.fotoAnak)

        if (holder.jenisKelamin.text == "Laki-Laki") {
            holder.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.blue))
        } else {
            holder.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pink))
        }

        holder.hapus.setOnClickListener {
            onItemClickCallback.onItemClicked(dataAnakList[holder.bindingAdapterPosition])
        }

        holder.click.setOnClickListener {
            onCardClickCallback.onCardClicked(dataAnakList[holder.bindingAdapterPosition])
        }
    }

    fun setOnClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    fun setOnCardClickCallback(onItemClickCallback: OnCardClickCallback) {
        this.onCardClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: DataAnak)
    }

    interface OnCardClickCallback {
        fun onCardClicked(data: DataAnak)
    }

    override fun getItemCount(): Int {
        return dataAnakList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.card)
        val click: LinearLayout = itemView.findViewById(R.id.clickMe)

        val namaLengkap: TextView = itemView.findViewById(R.id.namaLengkap)
        val fotoAnak: ImageView = itemView.findViewById(R.id.fotoAnak)
        val umur: TextView = itemView.findViewById(R.id.umur)
        val jenisKelamin: TextView = itemView.findViewById(R.id.jenisKelamin)
        val hapus: ImageView = itemView.findViewById(R.id.hapus)
    }

}