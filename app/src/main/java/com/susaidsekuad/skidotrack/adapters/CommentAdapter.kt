package com.susaidsekuad.skidotrack.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.Comment

class CommentAdapter(
    private val context: Context,
    private val forumList: ArrayList<Comment>,
    private val jkAnak: String
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private lateinit var onItemClickCallback: CommentAdapter.OnItemClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_comment, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val forum = forumList[position]
        val v = holder as CommentAdapter.ViewHolder

        Glide.with(context)
            .load(forum.fotoOrtu)
            .into(v.fotoOrtu)

        v.idComment.text = forum.idComment
        v.namaOrtu.text = forum.namaOrtu
        v.jam.text = forum.jam
        v.tanggal.text = forum.tanggal
        v.isiPesan.text = forum.isiComment
        v.repliedName.text = "@${forum.repliedName}"

        Glide.with(context)
            .load(forum.fotoComment)
            .into(v.fotoPesan)

        if (jkAnak != "Laki-Laki") {
            v.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pink))
        }

        v.comment.setOnClickListener {
            onItemClickCallback.onItemClicked(forumList[holder.bindingAdapterPosition])
        }
    }

    fun setOnClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Comment)
    }

    override fun getItemCount(): Int {
        return forumList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.card)

        val idComment: TextView = itemView.findViewById(R.id.idComment)
        val fotoOrtu: ImageView = itemView.findViewById(R.id.fotoOrtu)
        val namaOrtu: TextView = itemView.findViewById(R.id.namaOrtu)
        val jam: TextView = itemView.findViewById(R.id.jam)
        val tanggal: TextView = itemView.findViewById(R.id.tanggal)
        val isiPesan: TextView = itemView.findViewById(R.id.isiPesan)
        val fotoPesan: ImageView = itemView.findViewById(R.id.fotoPesan)
        val repliedName: TextView = itemView.findViewById(R.id.repliedId)

        val comment: ImageView = itemView.findViewById(R.id.comment)
    }
}