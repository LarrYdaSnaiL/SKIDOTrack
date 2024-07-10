package com.susaidsekuad.skidotrack.adapters

import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.DataAnak
import com.susaidsekuad.skidotrack.functions.calculateAge
import com.susaidsekuad.skidotrack.functions.calculateAge24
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

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val anak = dataAnakList[position]

        val viewHolder = holder as DataAnakAdapter.ViewHolder

        val tanggalLahir = anak.tanggalLahir.toString()
        val arrayUmur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            calculateAge24(tanggalLahir, context)
        } else {
            calculateAge(tanggalLahir)
        }
        val year = arrayUmur[0].toString() + " Tahun"

        holder.namaLengkap.text = anak.namaLengkap
        holder.umur.text = year
        holder.jenisKelamin.text = anak.jenisKelamin
        Glide.with(context).load(anak.fotoAnak).into(holder.fotoAnak)

        if (holder.jenisKelamin.text != "Laki-Laki") {
            holder.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pink))
        }
        Firebase.firestore.collection("Users").document(Firebase.auth.currentUser!!.uid).get().addOnSuccessListener {
            if (!it.getBoolean("isUser").toString().toBoolean()) {
                holder.hapus.visibility = View.GONE
            }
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