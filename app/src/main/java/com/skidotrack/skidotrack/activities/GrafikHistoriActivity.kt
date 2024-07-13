package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.HistoriAdapter
import com.skidotrack.skidotrack.databinding.ActivityGrafikHistoriBinding
import com.skidotrack.skidotrack.datas.Histori

class GrafikHistoriActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGrafikHistoriBinding

    private val db = Firebase.firestore

    private lateinit var data: ArrayList<Histori>
    private lateinit var adapter: HistoriAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak").toString() == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityGrafikHistoriBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.back.setOnClickListener {
            finish()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        data = ArrayList()
        adapter = HistoriAdapter(this, data, intent.extras?.getString("jkAnak").toString())
        binding.recyclerView.adapter = adapter
        eventChangeListener()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        db.collection("Users").document(FirebaseAuth.getInstance().currentUser!!.uid)
            .collection("DataAnak")
            .document(intent.extras?.getString("namaAnak").toString())
            .collection("DataMingguan")
            .orderBy("id", Query.Direction.DESCENDING)
            .addSnapshotListener { value, _ ->
                for (dc: DocumentChange in value!!.documentChanges) {
                    if (dc.type == DocumentChange.Type.ADDED) {
                        val datas = dc.document.toObject(Histori::class.java)
                        data.add(datas)
                    }
                }
                adapter.notifyDataSetChanged()
            }
    }

    private fun theme() {
        if (intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.tvDialog.setTextColor(getColor(R.color.darkPink))
            binding.back.setCardBackgroundColor(getColor(R.color.pink))
            binding.main.setBackgroundColor(getColor(R.color.bgCewe))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}