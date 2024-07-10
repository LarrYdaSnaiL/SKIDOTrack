package com.susaidsekuad.skidotrack.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.adapters.HubAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityHubBinding
import com.susaidsekuad.skidotrack.datas.HUB

class HubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHubBinding

    private var db = Firebase.firestore

    private lateinit var hubAdapter: HubAdapter
    private var listHub = ArrayList<HUB>()

    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.getStringExtra("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityHubBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()
        checkAdmin()
        val jkAnak = intent.getStringExtra("jkAnak")

        binding.back.setOnClickListener {
            finish()
        }

        listHub = ArrayList()
        hubAdapter = HubAdapter(this, listHub, jkAnak.toString())
        binding.gridView.adapter = hubAdapter
        eventChangeListener()

        hubAdapter.setOnItemClickCallback(object : HubAdapter.OnItemClickCallback {
            override fun onItemClicked(data: HUB) {
                val intent = Intent(this@HubActivity, DetailHubActivity::class.java)
                intent.putExtra("hubId", data.namaBahan)
                intent.putExtra("jkAnak", jkAnak.toString())
                startActivity(intent)
                finish()
            }
        })
    }

    private fun eventChangeListener() {
        val ref = db.collection("HUB")
        ref.orderBy("namaBahan").addSnapshotListener { value, error ->
            if (error != null) {
                return@addSnapshotListener
            }

            listHub.clear()
            for (doc in value!!) {
                val hub = doc.toObject(HUB::class.java)
                listHub.add(hub)
            }

            hubAdapter.notifyDataSetChanged()
        }
    }

    private fun checkAdmin() {
        db.collection("Users")
            .document(Firebase.auth.currentUser!!.uid)
            .get().addOnSuccessListener {
                if (it.getBoolean("isUser") == false) {
                    binding.fab.visibility = View.VISIBLE
                    binding.fab.setOnClickListener {
                        val intent = Intent(this, AddHubActivity::class.java)
                        startActivity(intent)
                    }
                }
            }
    }

    private fun theme() {
        if (intent.getStringExtra("jkAnak") != "Laki-Laki") {
            binding.main.setBackgroundColor(
                ContextCompat.getColor(
                    this,
                    R.color.bgCewe
                )
            )
            binding.back.setCardBackgroundColor(
                ContextCompat.getColor(
                    this,
                    R.color.pink
                )
            )

            binding.title.setTextColor(
                ContextCompat.getColor(
                    this,
                    R.color.pink
                )
            )

            binding.fab.backgroundTintList =
                AppCompatResources.getColorStateList(this, R.color.lightPink)
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}