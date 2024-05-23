package com.susaidsekuad.skidotrack.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat.getColor
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.activities.AddForumActivity
import com.susaidsekuad.skidotrack.activities.BookmarkActivity
import com.susaidsekuad.skidotrack.activities.ForumActivity
import com.susaidsekuad.skidotrack.adapters.ForumAdapter
import com.susaidsekuad.skidotrack.databinding.FragmentForumBinding
import com.susaidsekuad.skidotrack.datas.DataAnak
import com.susaidsekuad.skidotrack.datas.Forum

class ForumFragment : Fragment() {
    private lateinit var binding: FragmentForumBinding

    private var db = Firebase.firestore
    private var str = Firebase.storage.reference
    private var auth = FirebaseAuth.getInstance()

    private lateinit var dataAnak: ArrayList<Forum>
    private lateinit var adapter: ForumAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentForumBinding.inflate(inflater, container, false)
        theme()

        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.setHasFixedSize(true)
        dataAnak = ArrayList()
        adapter = ForumAdapter(
            requireContext(),
            dataAnak,
            requireActivity().intent.extras?.getString("jkAnak")!!
        )
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        adapter.setOnClickCallback(object : ForumAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Forum) {
                activity?.let {
                    val intent = Intent(it, ForumActivity::class.java)
                    intent.putExtra("id", data.id.toString())
                    intent.putExtra("idForum", data.idForum.toString())
                    intent.putExtra(
                        "jkAnak",
                        requireActivity().intent.extras?.getString("jkAnak").toString()
                    )
                    it.startActivity(intent)
                }
            }
        })

        adapter.setBookmarkCallback(object : ForumAdapter.OnBookmarkClickCallback {
            @SuppressLint("NotifyDataSetChanged")
            override fun onBookmarkClicked(data: Forum) {
                val saved = Firebase.firestore.collection("Users")
                    .document(FirebaseAuth.getInstance().currentUser!!.uid)
                    .collection("Bookmark").document(data.id.toString())
                saved.get().addOnSuccessListener {
                    if (it.exists()) {
                        saved.delete()
                        adapter.notifyDataSetChanged()
                    } else {
                        saved.set(
                            hashMapOf(
                                "id" to data.id
                            )
                        )
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        })

        binding.fab.setOnClickListener {
            activity?.let {
                val intent = Intent(it, AddForumActivity::class.java)
                intent.putExtra(
                    "jkAnak",
                    requireActivity().intent.extras?.getString("jkAnak").toString()
                )
                it.startActivity(intent)
            }
        }

        binding.bookmark.setOnClickListener {
            activity?.let {
                val intent = Intent(it, BookmarkActivity::class.java)
                intent.putExtra(
                    "jkAnak",
                    requireActivity().intent.extras?.getString("jkAnak").toString()
                )
                it.startActivity(intent)
            }
        }

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        dataAnak.clear()

        db.collection("Forum")
            .orderBy("id", Query.Direction.DESCENDING)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Log.e("Error", error.message.toString())
                    return@addSnapshotListener
                }

                for (i in 0 until value!!.documentChanges.size) {
                    val dc = value.documentChanges[i]
                    if (dc.type == DocumentChange.Type.ADDED) {
                        dataAnak.add(dc.document.toObject(Forum::class.java))
                    }
                }
                adapter.notifyDataSetChanged()
            }
    }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.main.background =
                AppCompatResources.getDrawable(requireContext(), R.color.bgCewe)

            binding.search.background =
                AppCompatResources.getDrawable(requireContext(), R.drawable.inp_cewe)
            binding.bookmark.background =
                AppCompatResources.getDrawable(requireContext(), R.drawable.inp_cewe)
            binding.fab.backgroundTintList =
                ColorStateList.valueOf(getColor(requireContext(), R.color.lightPink))
        }
    }
}