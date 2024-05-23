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
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.datas.Forum

class ForumAdapter(
    private val context: Context,
    private val forumList: ArrayList<Forum>,
    private val jkAnak: String
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private lateinit var onItemClickCallback: ForumAdapter.OnItemClickCallback
    private lateinit var onBookmarkClickCallback: ForumAdapter.OnBookmarkClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_forum, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val forum = forumList[position]
        val v = holder as ForumAdapter.ViewHolder

        Glide.with(context)
            .load(forum.fotoOrtu)
            .into(v.fotoOrtu)

        v.id.text = forum.id.toString()
        v.idForum.text = forum.idForum
        v.namaOrtu.text = forum.namaOrtu
        v.jam.text = forum.jam
        v.tanggal.text = forum.tanggal
        v.isiPesan.text = forum.isiPesan
        Glide.with(context)
            .load(forum.fotoPesan)
            .into(v.fotoPesan)

        if (jkAnak != "Laki-Laki") {
            v.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.pink))
        }

        v.card.setOnClickListener {
            onItemClickCallback.onItemClicked(forumList[holder.bindingAdapterPosition])
        }

        v.comment.setOnClickListener {
            onItemClickCallback.onItemClicked(forumList[holder.bindingAdapterPosition])
        }

        Firebase.firestore.collection("Forum").addSnapshotListener { snapshot, _ ->
            if (snapshot != null) {
                for (dc in snapshot.documentChanges) {
                    if (dc.type == DocumentChange.Type.ADDED) {
                        val id = snapshot.documents[holder.bindingAdapterPosition].id
                        val saved = Firebase.firestore.collection("Users")
                            .document(FirebaseAuth.getInstance().currentUser!!.uid)
                            .collection("Bookmark").document(forum.id.toString())
                        saved.get().addOnSuccessListener {
                            if (it.exists()) {
                                v.bookmark.setImageResource(R.drawable.forum_bookmark_on)
                            } else {
                                v.bookmark.setImageResource(R.drawable.forum_bookmark_off)
                            }
                        }
                    }
                }
            }
        }

        v.bookmark.setOnClickListener {
            onBookmarkClickCallback.onBookmarkClicked(forumList[holder.bindingAdapterPosition])
        }
    }

    fun setOnClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Forum)
    }

    fun setBookmarkCallback(onBookmarkClickCallback: OnBookmarkClickCallback) {
        this.onBookmarkClickCallback = onBookmarkClickCallback
    }

    interface OnBookmarkClickCallback {
        fun onBookmarkClicked(data: Forum)
    }

    override fun getItemCount(): Int {
        return forumList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.card)

        val id: TextView = itemView.findViewById(R.id.id)
        val idForum: TextView = itemView.findViewById(R.id.idForum)
        val fotoOrtu: ImageView = itemView.findViewById(R.id.fotoOrtu)
        val namaOrtu: TextView = itemView.findViewById(R.id.namaOrtu)
        val jam: TextView = itemView.findViewById(R.id.jam)
        val tanggal: TextView = itemView.findViewById(R.id.tanggal)
        val isiPesan: TextView = itemView.findViewById(R.id.isiPesan)
        val fotoPesan: ImageView = itemView.findViewById(R.id.fotoPesan)

        val comment: ImageView = itemView.findViewById(R.id.comment)
        val bookmark: ImageView = itemView.findViewById(R.id.bookmark)
    }
}