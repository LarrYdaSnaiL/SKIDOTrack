package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.CommentAdapter
import com.skidotrack.skidotrack.databinding.ActivityForumBinding
import com.skidotrack.skidotrack.datas.Comment
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toComment
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class ForumActivity : AppCompatActivity() {
    private lateinit var binding: ActivityForumBinding
    private lateinit var palette: ThemePalette

    private var pUri: Uri? = null
    private lateinit var adapter: CommentAdapter
    private lateinit var data: ArrayList<Comment>

    private var replyCommentId: Int? = null
    private var postId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityForumBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        postId = intent.getIntExtra("postId", -1)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.isNestedScrollingEnabled = false
        data = ArrayList()
        adapter = CommentAdapter(this, data, palette)
        binding.recyclerView.adapter = adapter

        if (postId > 0) {
            loadPostDetail()
        }

        adapter.setOnClickCallback(object : CommentAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Comment) {
                replyCommentId = data.id
                binding.inpComment.visibility = View.VISIBLE
                binding.message.requestFocus()
                binding.message.isFocusableInTouchMode = true

                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showSoftInput(binding.message, InputMethodManager.SHOW_IMPLICIT)

                binding.idOrtu.text = "@${data.namaOrtu}"
            }
        })

        binding.back.setOnClickListener { finish() }

        binding.bookmark.setOnClickListener {
            if (postId <= 0) return@setOnClickListener
            lifecycleScope.launch {
                try {
                    val res = ApiClient.getService(this@ForumActivity).toggleBookmark(postId)
                    binding.bookmark.setImageResource(
                        if (res.bookmarked) R.drawable.forum_bookmark_on else R.drawable.forum_bookmark_off
                    )
                } catch (e: Exception) {
                    Log.e("ForumActivity", "Failed to toggle bookmark", e)
                    Toast.makeText(
                        this@ForumActivity,
                        ApiClient.extractErrorMessage(e, "Gagal memperbarui bookmark"),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        binding.comment.setOnClickListener {
            replyCommentId = null
            binding.inpComment.visibility = View.VISIBLE
            binding.message.requestFocus()
            binding.message.isFocusableInTouchMode = true

            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.message, InputMethodManager.SHOW_IMPLICIT)

            binding.idOrtu.text = "@${binding.namaOrtu.text}"
        }

        binding.batal.setOnClickListener {
            hideKeyboard()
            replyCommentId = null
            pUri = null
            binding.fotoReply.visibility = View.GONE
            binding.inpComment.visibility = View.GONE
        }

        binding.btnPicture.setOnClickListener {
            picker.launch("image/*")
        }

        binding.btnSend.setOnClickListener {
            hideKeyboard()
            submitComment()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadPostDetail() {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val post = ApiClient.getService(this@ForumActivity).getForumPost(postId).post
                binding.namaOrtu.text = post.namaOrtu
                binding.jam.text = post.jam
                binding.tanggal.text = post.tanggal
                binding.isiPesan.text = post.isiPesan

                if (!post.status.isNullOrBlank()) {
                    binding.status.visibility = View.VISIBLE
                    binding.status.text = "Status: ${post.status}"
                } else {
                    binding.status.visibility = View.GONE
                }

                Glide.with(this@ForumActivity)
                    .load(post.fotoOrtu)
                    .into(binding.fotoOrtu)

                if (!post.fotoPesan.isNullOrBlank()) {
                    binding.fotoPesan.visibility = View.VISIBLE
                    Glide.with(this@ForumActivity)
                        .load(post.fotoPesan)
                        .into(binding.fotoPesan)
                } else {
                    binding.fotoPesan.visibility = View.GONE
                }

                binding.bookmark.setImageResource(
                    if (post.isBookmarked) R.drawable.forum_bookmark_on else R.drawable.forum_bookmark_off
                )

                data.clear()
                data.addAll(post.comments.map { it.toComment() })
                adapter.notifyDataSetChanged()
                binding.emptyComments.visibility = if (data.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                Log.e("ForumActivity", "Failed to load forum detail", e)
                Toast.makeText(
                    this@ForumActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat postingan"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun submitComment() {
        val commentText = binding.message.text.toString().trim()
        if (commentText.isEmpty()) {
            Toast.makeText(this, "Pesan Tidak Boleh Kosong!", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnSend.isEnabled = false
        lifecycleScope.launch {
            try {
                val photoPart = pUri?.let { uriToImagePart(this@ForumActivity, it, "fotoComment") }
                val newComment = ApiClient.getService(this@ForumActivity).createComment(
                    postId = postId,
                    isiComment = commentText.toTextPart(),
                    parentCommentId = replyCommentId?.toString()?.toTextPart(),
                    fotoComment = photoPart
                ).comment

                data.add(newComment.toComment())
                adapter.notifyDataSetChanged()
                binding.emptyComments.visibility = View.GONE

                binding.message.text.clear()
                replyCommentId = null
                pUri = null
                binding.fotoReply.visibility = View.GONE
                binding.inpComment.visibility = View.GONE
            } catch (e: Exception) {
                Log.e("ForumActivity", "Failed to send comment", e)
                Toast.makeText(
                    this@ForumActivity,
                    ApiClient.extractErrorMessage(e, "Gagal mengirim komentar"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.btnSend.isEnabled = true
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                binding.fotoReply.visibility = View.VISIBLE
                binding.fotoReply.setImageURI(uri)
            }
        }

    private fun applyTheme() {
        val darkColor = palette.darkColor(this)
        val darkTint = palette.colorStateList(this, palette.dark)

        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.inpComment.setCardBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(darkColor)
        binding.tvHeader.setTextColor(darkColor)

        listOf(
            binding.namaOrtu, binding.jam, binding.garis, binding.tanggal,
            binding.status, binding.isiPesan, binding.tvIdOrtu, binding.idOrtu, binding.batal
        ).forEach { it.setTextColor(darkColor) }

        binding.emptyComments.setTextColor(palette.darkHintColor(this))
        listOf(binding.garis2, binding.garis3, binding.garis4).forEach {
            it.setBackgroundColor(darkColor)
        }
        listOf(binding.comment, binding.bookmark, binding.btnPicture, binding.btnSend).forEach {
            it.imageTintList = darkTint
        }

        binding.message.background = AppTheme.roundedOutline(this, palette.dark, 20f, 1.5f)
        binding.message.setTextColor(darkColor)
        binding.message.setHintTextColor(palette.darkHintColor(this))
    }
}
