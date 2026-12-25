package com.skidotrack.skidotrack.fragments

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.activities.AddForumActivity
import com.skidotrack.skidotrack.activities.BookmarkActivity
import com.skidotrack.skidotrack.activities.ForumActivity
import com.skidotrack.skidotrack.adapters.ForumAdapter
import com.skidotrack.skidotrack.databinding.FragmentForumBinding
import com.skidotrack.skidotrack.datas.Forum
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toForum
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ForumFragment : Fragment() {
    private lateinit var binding: FragmentForumBinding
    private lateinit var palette: ThemePalette

    private lateinit var dataForum: ArrayList<Forum>
    private lateinit var adapter: ForumAdapter
    private var searchJob: Job? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentForumBinding.inflate(inflater, container, false)
        palette = AppTheme.resolve(requireActivity().intent)
        applyTheme()

        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.setHasFixedSize(true)
        dataForum = ArrayList()
        adapter = ForumAdapter(requireContext(), dataForum, palette)
        binding.recyclerView.adapter = adapter

        adapter.setOnClickCallback(object : ForumAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Forum) {
                activity?.let { act ->
                    val intent = Intent(act, ForumActivity::class.java)
                    intent.putExtra("postId", data.id)
                    intent.putExtra("idForum", data.idForum)
                    AppTheme.putThemeExtra(intent, palette.mode)
                    act.startActivity(intent)
                }
            }
        })

        adapter.setBookmarkCallback(object : ForumAdapter.OnBookmarkClickCallback {
            override fun onBookmarkClicked(data: Forum) {
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val res = ApiClient.getService(requireContext()).toggleBookmark(data.id)
                        val idx = dataForum.indexOfFirst { it.id == data.id }
                        if (idx >= 0) {
                            dataForum[idx].isBookmarked = res.bookmarked
                            adapter.notifyItemChanged(idx)
                        }
                    } catch (e: Exception) {
                        Log.e("ForumFragment", "Failed to toggle bookmark", e)
                        Toast.makeText(
                            context,
                            ApiClient.extractErrorMessage(e, "Gagal memperbarui bookmark"),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        })

        binding.search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s?.toString()?.trim().orEmpty()
                searchJob?.cancel()
                searchJob = viewLifecycleOwner.lifecycleScope.launch {
                    delay(250)
                    loadForumPosts(query.ifEmpty { null })
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        binding.search.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val imm =
                    activity?.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(v.windowToken, 0)
                true
            } else {
                false
            }
        }

        binding.fab.setOnClickListener {
            activity?.let { act ->
                val intent = Intent(act, AddForumActivity::class.java)
                AppTheme.putThemeExtra(intent, palette.mode)
                act.startActivity(intent)
            }
        }

        binding.bookmark.setOnClickListener {
            activity?.let { act ->
                val intent = Intent(act, BookmarkActivity::class.java)
                AppTheme.putThemeExtra(intent, palette.mode)
                act.startActivity(intent)
            }
        }

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        val query = binding.search.text?.toString()?.trim().orEmpty()
        loadForumPosts(query.ifEmpty { null })
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadForumPosts(query: String?) {
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyState.visibility = View.GONE
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val posts = ApiClient.getService(requireContext()).listForumPosts(query).posts
                dataForum.clear()
                dataForum.addAll(posts.map { it.toForum() })
                adapter.notifyDataSetChanged()
                if (dataForum.isEmpty()) {
                    binding.emptyState.text = if (query.isNullOrBlank()) {
                        "Belum ada diskusi di forum.\nKetuk tombol \"Tulis Diskusi\" di bawah untuk mulai bertanya."
                    } else {
                        "Tidak ada diskusi yang cocok dengan \"$query\"."
                    }
                    binding.emptyState.visibility = View.VISIBLE
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("ForumFragment", "Failed to load forum posts", e)
                Toast.makeText(
                    context,
                    ApiClient.extractErrorMessage(e, "Gagal memuat forum"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun applyTheme() {
        val ctx = requireContext()
        val dark = palette.darkColor(ctx)
        val hint = palette.darkHintColor(ctx)
        val primaryTint = palette.colorStateList(ctx, palette.primary)

        binding.main.setBackgroundColor(palette.bgColor(ctx))
        binding.search.background = AppTheme.cardSurface(ctx, palette, 14f)
        binding.search.setTextColor(dark)
        binding.search.setHintTextColor(hint)
        androidx.core.widget.TextViewCompat.setCompoundDrawableTintList(binding.search, primaryTint)

        binding.bookmark.background = AppTheme.roundedOutline(ctx, palette.border, 12f, 1f, palette.softSurface)
        binding.bookmark.setTextColor(dark)
        androidx.core.widget.TextViewCompat.setCompoundDrawableTintList(binding.bookmark, primaryTint)

        binding.fab.backgroundTintList = primaryTint
        binding.emptyState.setTextColor(hint)
    }
}
