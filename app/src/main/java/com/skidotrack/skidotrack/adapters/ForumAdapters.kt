package com.skidotrack.skidotrack.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.card.MaterialCardView
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.Comment
import com.skidotrack.skidotrack.datas.Forum
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette

class ForumAdapter(
    private val context: Context,
    private val forumList: ArrayList<Forum>,
    private val palette: ThemePalette,
    private val alwaysBookmarked: Boolean = false,
) : RecyclerView.Adapter<ForumAdapter.ViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback
    private lateinit var onBookmarkClickCallback: OnBookmarkClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_forum, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val forum = forumList[position]
        val dark = palette.darkColor(context)
        val hint = palette.darkHintColor(context)
        val primaryTint = palette.colorStateList(context, palette.primary)

        AppTheme.loadAvatar(holder.fotoOrtu, forum.fotoOrtu, palette, paddingDp = 10f)
        holder.id.text = forum.id.toString()
        holder.idForum.text = forum.idForum
        holder.namaOrtu.text = forum.namaOrtu
        holder.namaOrtu.setTextColor(dark)
        holder.jam.text = forum.jam
        holder.jam.setTextColor(hint)
        holder.sep.setTextColor(hint)
        holder.tanggal.text = forum.tanggal
        holder.tanggal.setTextColor(hint)

        if (!forum.status.isNullOrBlank()) {
            holder.status.visibility = View.VISIBLE
            holder.status.text = forum.status
            holder.status.background = AppTheme.roundedFill(context, palette.softSurface, 8f)
            holder.status.setTextColor(dark)
        } else {
            holder.status.visibility = View.GONE
        }

        holder.isiPesan.text = forum.isiPesan
        holder.commentCount.text = "${forum.commentCount} Komentar"
        holder.commentCount.setTextColor(dark)
        holder.comment.imageTintList = primaryTint
        holder.dividerBottom.setBackgroundColor(palette.borderColor(context))
        holder.card.strokeColor = palette.borderColor(context)

        if (!forum.fotoPesan.isNullOrBlank()) {
            holder.fotoPesan.visibility = View.VISIBLE
            Glide.with(context).load(forum.fotoPesan).into(holder.fotoPesan)
        } else {
            holder.fotoPesan.visibility = View.GONE
            Glide.with(context).clear(holder.fotoPesan)
        }

        val openForum = View.OnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onItemClickCallback.onItemClicked(forumList[pos])
            }
        }
        holder.card.setOnClickListener(openForum)
        holder.commentContainer.setOnClickListener(openForum)

        val bookmarked = alwaysBookmarked || forum.isBookmarked
        holder.bookmark.setImageResource(
            if (bookmarked) R.drawable.forum_bookmark_on else R.drawable.forum_bookmark_off
        )
        holder.bookmark.imageTintList = primaryTint
        holder.bookmarkLabel.text = if (bookmarked) "Tersimpan" else "Simpan"
        holder.bookmarkLabel.setTextColor(dark)

        holder.bookmarkContainer.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onBookmarkClickCallback.onBookmarkClicked(forumList[pos])
            }
        }
    }

    override fun getItemCount(): Int = forumList.size

    fun setOnClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    fun setBookmarkCallback(onBookmarkClickCallback: OnBookmarkClickCallback) {
        this.onBookmarkClickCallback = onBookmarkClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Forum)
    }

    interface OnBookmarkClickCallback {
        fun onBookmarkClicked(data: Forum)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.card)
        val id: TextView = itemView.findViewById(R.id.id)
        val idForum: TextView = itemView.findViewById(R.id.idForum)
        val fotoOrtu: ImageView = itemView.findViewById(R.id.fotoOrtu)
        val namaOrtu: TextView = itemView.findViewById(R.id.namaOrtu)
        val jam: TextView = itemView.findViewById(R.id.jam)
        val sep: TextView = itemView.findViewById(R.id.sep)
        val tanggal: TextView = itemView.findViewById(R.id.tanggal)
        val isiPesan: TextView = itemView.findViewById(R.id.isiPesan)
        val fotoPesan: ImageView = itemView.findViewById(R.id.fotoPesan)
        val status: TextView = itemView.findViewById(R.id.status)
        val dividerBottom: View = itemView.findViewById(R.id.dividerBottom)
        val commentContainer: LinearLayout = itemView.findViewById(R.id.commentContainer)
        val comment: ImageView = itemView.findViewById(R.id.comment)
        val commentCount: TextView = itemView.findViewById(R.id.commentCount)
        val bookmarkContainer: LinearLayout = itemView.findViewById(R.id.bookmarkContainer)
        val bookmark: ImageView = itemView.findViewById(R.id.bookmark)
        val bookmarkLabel: TextView = itemView.findViewById(R.id.bookmarkLabel)
    }
}

class CommentAdapter(
    private val context: Context,
    private val forumList: ArrayList<Comment>,
    private val palette: ThemePalette,
) : RecyclerView.Adapter<CommentAdapter.ViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_comment, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val comment = forumList[position]

        AppTheme.loadAvatar(holder.fotoOrtu, comment.fotoOrtu, palette, paddingDp = 10f)
        holder.idComment.text = comment.idComment
        holder.namaOrtu.text = comment.namaOrtu
        holder.jam.text = comment.jam
        holder.tanggal.text = comment.tanggal
        holder.isiPesan.text = comment.isiComment
        holder.repliedName.text = "@${comment.repliedName}"

        if (!comment.fotoComment.isNullOrBlank()) {
            holder.fotoPesan.visibility = View.VISIBLE
            Glide.with(context).load(comment.fotoComment).into(holder.fotoPesan)
        } else {
            holder.fotoPesan.visibility = View.GONE
            Glide.with(context).clear(holder.fotoPesan)
        }

        holder.card.setCardBackgroundColor(palette.primaryColor(context))

        holder.comment.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onItemClickCallback.onItemClicked(forumList[pos])
            }
        }
    }

    override fun getItemCount(): Int = forumList.size

    fun setOnClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Comment)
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
