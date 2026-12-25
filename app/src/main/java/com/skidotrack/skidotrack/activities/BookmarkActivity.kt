package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.adapters.ForumAdapter
import com.skidotrack.skidotrack.databinding.ActivityBookmarkBinding
import com.skidotrack.skidotrack.datas.Forum
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toForum
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class BookmarkActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookmarkBinding
    private lateinit var palette: ThemePalette

    private lateinit var bookmarkedPosts: ArrayList<Forum>
    private lateinit var adapter: ForumAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityBookmarkBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        binding.back.setOnClickListener { finish() }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        bookmarkedPosts = ArrayList()
        adapter = ForumAdapter(
            this,
            bookmarkedPosts,
            palette,
            alwaysBookmarked = true
        )
        binding.recyclerView.adapter = adapter

        adapter.setOnClickCallback(object : ForumAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Forum) {
                val intent = Intent(this@BookmarkActivity, ForumActivity::class.java)
                intent.putExtra("postId", data.id)
                intent.putExtra("idForum", data.idForum)
                AppTheme.putThemeExtra(intent, palette.mode)
                startActivity(intent)
            }
        })

        adapter.setBookmarkCallback(object : ForumAdapter.OnBookmarkClickCallback {
            @SuppressLint("NotifyDataSetChanged")
            override fun onBookmarkClicked(data: Forum) {
                lifecycleScope.launch {
                    try {
                        val res = ApiClient.getService(this@BookmarkActivity).toggleBookmark(data.id)
                        if (!res.bookmarked) {
                            val idx = bookmarkedPosts.indexOfFirst { it.id == data.id }
                            if (idx >= 0) {
                                bookmarkedPosts.removeAt(idx)
                                adapter.notifyDataSetChanged()
                                binding.emptyState.visibility =
                                    if (bookmarkedPosts.isEmpty()) View.VISIBLE else View.GONE
                            }
                        }
                    } catch (e: Exception) {
                        Log.e("BookmarkActivity", "Failed to remove bookmark", e)
                        Toast.makeText(
                            this@BookmarkActivity,
                            ApiClient.extractErrorMessage(e, "Gagal menghapus bookmark"),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        })
    }

    override fun onResume() {
        super.onResume()
        loadBookmarks()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadBookmarks() {
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyState.visibility = View.GONE
        lifecycleScope.launch {
            try {
                val posts = ApiClient.getService(this@BookmarkActivity).listBookmarkedPosts().posts
                bookmarkedPosts.clear()
                bookmarkedPosts.addAll(posts.map { it.toForum() })
                adapter.notifyDataSetChanged()
                binding.emptyState.visibility =
                    if (bookmarkedPosts.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                Log.e("BookmarkActivity", "Failed to load bookmarks", e)
                Toast.makeText(
                    this@BookmarkActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat bookmark"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun applyTheme() {
        val darkColor = palette.darkColor(this)
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(darkColor)
        binding.title.setTextColor(darkColor)
        binding.emptyState.setTextColor(palette.darkHintColor(this))
    }
}
