package com.susaidsekuad.skidotrack.activities

import android.annotation.SuppressLint
import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.adapters.DataAnakAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityDetailOrtuBinding
import com.susaidsekuad.skidotrack.datas.DataAnak

class DetailOrtuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailOrtuBinding

    private var db = Firebase.firestore

    private lateinit var list: ArrayList<DataAnak>
    private lateinit var adapter: DataAnakAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailOrtuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        list = ArrayList()
        adapter = DataAnakAdapter(this, list)
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        adapter.setOnCardClickCallback(object : DataAnakAdapter.OnCardClickCallback {
            override fun onCardClicked(data: DataAnak) {
                // Do something
            }
        })
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        db.collection("Users")
            .document(intent.getStringExtra("docId").toString())
            .collection("DataAnak")
            .orderBy("namaLengkap", Query.Direction.ASCENDING)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Log.w(TAG, "Listen failed.", error)
                    return@addSnapshotListener
                }

                if (value != null) {
                    for (dc in value.documentChanges) {
                        if (dc.type == DocumentChange.Type.ADDED) {
                            val datas = dc.document.toObject(DataAnak::class.java)
                            list.add(datas)
                        }
                    }
                    adapter.notifyDataSetChanged()
                }
            }
    }
}