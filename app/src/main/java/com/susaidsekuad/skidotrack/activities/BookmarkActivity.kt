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
                startActivity(intent)
            }
        })

        adapter.setBookmarkCallback(object : BookmarkAdapter.OnBookmarkClickCallback {
            @SuppressLint("NotifyDataSetChanged")
            override fun onBookmarkClicked(data: Bookmark) {
                val saved = Firebase.firestore.collection("Users")
                    .document(FirebaseAuth.getInstance().currentUser!!.uid)
                    .collection("Bookmark").document(data.idForum!!)
                saved.get().addOnSuccessListener {
                    if (it.exists()) {
                        saved.delete()
                        adapter.notifyDataSetChanged()
                    } else {
                        saved.set(hashMapOf("id" to data.idForum))
                        adapter.notifyDataSetChanged()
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
        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .collection("Bookmark").get().addOnSuccessListener { docs ->
                for (document in docs) {
                    idForum.add(document.id)
                }

                if (idForum.isNotEmpty()) {
                    db.collection("Forum")
                        .whereIn("idForum", idForum)
                        .orderBy("jam", Query.Direction.DESCENDING)
                        .orderBy("tanggal", Query.Direction.DESCENDING)
                        .addSnapshotListener { value, error ->
                            if (error != null) {
                                Log.e("Error", error.message.toString())
                                return@addSnapshotListener
                            }

                            for (dc in value!!.documentChanges) {
                                if (dc.type == DocumentChange.Type.ADDED) {
                                    dataAnak.add(dc.document.toObject(Bookmark::class.java))
                                }
                            }
                            adapter.notifyDataSetChanged()
                        }
                }
            }
    }

    private fun theme() {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            binding.main.background = AppCompatResources.getDrawable(this, R.color.bgCowo)
            binding.back.backgroundTintList =
                ColorStateList.valueOf(ContextCompat.getColor(this, R.color.darkBlue))
        } else {
            binding.main.background = AppCompatResources.getDrawable(this, R.color.bgCewe)
            binding.back.backgroundTintList =
                ColorStateList.valueOf(ContextCompat.getColor(this, R.color.darkPink))
        }
    }
}