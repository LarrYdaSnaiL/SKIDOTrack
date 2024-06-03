package com.susaidsekuad.skidotrack.fragments

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat.getColor
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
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
import com.susaidsekuad.skidotrack.datas.Forum

class ForumFragment : Fragment() {
    private lateinit var binding: FragmentForumBinding

    private var db = Firebase.firestore
    private var dbRef = Firebase.database.reference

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
        onRealtimeDatabase()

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
                val saved = Firebase.database.reference.child("Forum")
                    .child(data.idForum.toString())
                    .child("BookmarkedBy")
                    .child(FirebaseAuth.getInstance().currentUser!!.uid)
                saved.get().addOnSuccessListener {
                    if (it.exists()) {
                        saved.removeValue()
                        adapter.notifyDataSetChanged()
                    } else {
                        saved.setValue(
                            hashMapOf(
                                "id" to FirebaseAuth.getInstance().currentUser!!.uid
                            )
                        )
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        })

        binding.search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // Do nothing
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (!s.isNullOrEmpty()) {
                    searchForumPosts(s.toString())
                } else {
                    onRealtimeDatabase()
                }
            }

            override fun afterTextChanged(s: Editable?) {
                // Do nothing
            }
        })

        binding.search.setOnEditorActionListener { v, actionId, event ->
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

    private fun searchForumPosts(query: String) {
        dbRef.child("Forum")
            .orderByChild("isiPesan") // Replace "isiPesan" with the name of the field you want to search by.
            .startAt(query)
            .endAt(query + "\uf8ff")
            .addValueEventListener(object : ValueEventListener {
                @SuppressLint("NotifyDataSetChanged")
                override fun onDataChange(snapshot: DataSnapshot) {
                    dataAnak.clear()
                    if (snapshot.exists()) {
                        for (postSnapshot in snapshot.children) {
                            val message = postSnapshot.getValue(Forum::class.java)
                            if (message != null) {
                                dataAnak.add(message)
                            }
                        }
                        adapter.notifyDataSetChanged()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    // Handle the error
                    Log.e("DataAnak", "Error: ${error.message}")
                }
            })
    }

    private fun onRealtimeDatabase() {
        dbRef.child("Forum").orderByChild("id")
            .addValueEventListener(object : ValueEventListener {
                @SuppressLint("NotifyDataSetChanged")
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        dataAnak.clear()

                        for (postSnapshot in snapshot.children) {
                            val message = postSnapshot.getValue(Forum::class.java)
                            if (message != null) {
                                dataAnak.add(message)
                            }
                        }
                        dataAnak.reverse()
                        adapter.notifyDataSetChanged()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    // Handle the error
                    Log.e("DataAnak", "Error: ${error.message}")
                }
            })
    }

    //    Bikin Random String
    private fun getRandomString(): String {
        val allowedChars = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return (1..20)
            .map { allowedChars.random() }
            .joinToString("")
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