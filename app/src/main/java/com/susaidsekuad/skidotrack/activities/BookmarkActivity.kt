package com.susaidsekuad.skidotrack.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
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
import com.susaidsekuad.skidotrack.adapters.BookmarkAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityBookmarkBinding
import com.susaidsekuad.skidotrack.datas.Bookmark

class BookmarkActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookmarkBinding

    private var db = Firebase.firestore
    private var str = Firebase.storage.reference
    private var auth = FirebaseAuth.getInstance()

    private lateinit var dataAnak: ArrayList<Bookmark>
    private lateinit var adapter: BookmarkAdapter

    private var idForum = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityBookmarkBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        dataAnak = ArrayList()
        adapter = BookmarkAdapter(this, dataAnak, intent.extras?.getString("jkAnak").toString())
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        adapter.setOnClickCallback(object : BookmarkAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Bookmark) {
                val intent = Intent(this@BookmarkActivity, ForumActivity::class.java)
                intent.putExtra("idForum", data.idForum!!)
                intent.putExtra("jkAnak", intent.extras?.getString("jkAnak").toString())
                startActivity(intent)
            }
        })

        adapter.setBookmarkCallback(object : BookmarkAdapter.OnBookmarkClickCallback {
            @SuppressLint("NotifyDataSetChanged")
            override fun onBookmarkClicked(data: Bookmark) {
                val saved = Firebase.database.reference.child("Forum")
                    .child(data.idForum.toString())
                    .child("BookmarkedBy")
                    .child(FirebaseAuth.getInstance().currentUser!!.uid)
                saved.get().addOnSuccessListener {
                    if (it.exists()) {
                        saved.removeValue().addOnSuccessListener {
                            dataAnak.removeAt(dataAnak.indexOf(data))
                            adapter.notifyDataSetChanged()
                        }
                    }
                }
            }
        })
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onStart() {
        super.onStart()
        theme()
        adapter.notifyDataSetChanged()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        Firebase.database.reference.child("Forum")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        for (dc in snapshot.children) {
                            Firebase.database.reference.child("Forum")
                                .child(dc.key.toString())
                                .child("BookmarkedBy")
                                .child(FirebaseAuth.getInstance().currentUser!!.uid)
                                .get().addOnSuccessListener {
                                    if (it.exists()) {
                                        dataAnak.add(dc.getValue(Bookmark::class.java)!!)
                                        adapter.notifyDataSetChanged()
                                    }
                                }
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.d("DataAnak", "Error: ${error.message}")
                }

            })
    }

    private fun theme() {
        if (intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.main.background = AppCompatResources.getDrawable(this, R.color.bgCewe)
            binding.back.backgroundTintList =
                ColorStateList.valueOf(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        //        Do Nothing
    }
}