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
import com.google.firebase.firestore.ktx.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.DataOrtu

class DataOrtuAdapter(private val context: Context, private val list: ArrayList<DataOrtu>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private lateinit var onCardClickCallback: DataOrtuAdapter.OnCardClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_ortu, parent, false)
        return ViewHolder(itemView)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val anak = list[position]

        val viewHolder = holder as DataOrtuAdapter.ViewHolder

        holder.namaLengkap.text = anak.namaLengkap
        holder.jenisKelamin.text = anak.jenisKelamin
        Glide.with(context).load(anak.fotoOrtu).into(holder.foto)

        Firebase.firestore.collection("Users")
            .document(anak.docId.toString())
            .collection("DataAnak")
            .get().addOnSuccessListener {
                holder.totalAnak.text = it.size().toString() + " Anak"
            }

        Firebase.firestore.collection("Users")
            .document(Firebase.auth.currentUser!!.uid)
            .get().addOnSuccessListener {
                if (it.getString("jenisKelamin") == "Laki-laki") {
                    holder.card.setCardBackgroundColor(
                        ContextCompat.getColor(
                            context,
                            R.color.blue
                        )
                    )
                } else {
                    holder.card.setCardBackgroundColor(
                        ContextCompat.getColor(
                            context,
                            R.color.pink
                        )
                    )
                }
            }

        holder.click.setOnClickListener {
            onCardClickCallback.onCardClicked(list[holder.bindingAdapterPosition])
        }
    }

    fun setOnCardClickCallback(onItemClickCallback: OnCardClickCallback) {
        this.onCardClickCallback = onItemClickCallback
    }

    interface OnCardClickCallback {
        fun onCardClicked(data: DataOrtu)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.card)
        val click: LinearLayout = itemView.findViewById(R.id.clickMe)

        val namaLengkap: TextView = itemView.findViewById(R.id.namaLengkap)
        val foto: ImageView = itemView.findViewById(R.id.foto)
        val jenisKelamin: TextView = itemView.findViewById(R.id.jenisKelamin)
        val totalAnak: TextView = itemView.findViewById(R.id.totalAnak)
    }
}