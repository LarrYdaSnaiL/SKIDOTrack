package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.database
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.DetailHubAdapter
import com.skidotrack.skidotrack.adapters.MenuHubAdapter
import com.skidotrack.skidotrack.databinding.ActivityDetailHubBinding
import com.skidotrack.skidotrack.datas.DetailHub
import com.skidotrack.skidotrack.datas.MenuHub

class DetailHubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailHubBinding

    private var db = Firebase.firestore

    private lateinit var listTabel: ArrayList<DetailHub>
    private lateinit var adapterTabel: DetailHubAdapter

    private lateinit var listMenu: ArrayList<MenuHub>
    private lateinit var adapterMenu: MenuHubAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.getStringExtra("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityDetailHubBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()
        checkAdmin()

        binding.back.setOnClickListener {
            finish()
        }

        db.collection("HUB").document(intent.getStringExtra("hubId").toString())
            .get()
            .addOnSuccessListener { result ->
                binding.title.text = result.getString("namaBahan").toString()
            }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        listTabel = ArrayList()
        adapterTabel = DetailHubAdapter(this, listTabel, intent.getStringExtra("jkAnak").toString())
        binding.recyclerView.adapter = adapterTabel
        eventChangeListener()

        binding.recyclerView2.layoutManager = LinearLayoutManager(this)
        binding.recyclerView2.setHasFixedSize(true)
        listMenu = ArrayList()
        adapterMenu = MenuHubAdapter(this, listMenu, intent.getStringExtra("jkAnak").toString())
        binding.recyclerView2.adapter = adapterMenu
        menuChangeListener()
    }

    private fun eventChangeListener() {
        db.collection("HUB")
            .document(intent.getStringExtra("hubId").toString())
            .collection("Nutrisi")
            .orderBy("id")
            .get()
            .addOnSuccessListener { result ->
                for (document in result.documentChanges) {
                    if (document.type == DocumentChange.Type.ADDED) {
                        val data = document.document.toObject(DetailHub::class.java)
                        listTabel.add(data)
                    }
                }
                adapterTabel.notifyDataSetChanged()
            }
    }

    private fun menuChangeListener() {
        db.collection("HUB")
            .document(intent.getStringExtra("hubId").toString())
            .collection("Recipes")
            .orderBy("id")
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    // Handle the error
                    return@addSnapshotListener
                }

                listMenu.clear() // Clear the existing data to avoid duplicates

                for (document in snapshots!!.documentChanges) {
                    when (document.type) {
                        DocumentChange.Type.ADDED, DocumentChange.Type.MODIFIED -> {
                            val data = document.document.toObject(MenuHub::class.java)
                            data.id = document.document["id"].toString().toInt() + 1
                            listMenu.add(data)
                        }
                        DocumentChange.Type.REMOVED -> {
                            // Handle document removal if necessary
                        }
                    }
                }
                adapterMenu.notifyDataSetChanged()
            }
    }

    private fun checkAdmin() {
        db.collection("Users")
            .document(Firebase.auth.currentUser!!.uid)
            .get().addOnSuccessListener {
                if (it.getBoolean("isUser") == false) {
                    binding.fab.visibility = View.VISIBLE
                    binding.fab.setOnClickListener {
                        val intent = Intent(this, AddRecipeActivity::class.java)
                        intent.putExtra("hubId", binding.title.text.toString())
                        startActivity(intent)
                    }
                }
            }
    }

    private fun theme() {
        if (intent.getStringExtra("jkAnak") != "Laki-Laki") {
            binding.main.setBackgroundColor(
                ContextCompat.getColor(this, R.color.bgCewe)
            )
            binding.back.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.pink)
            )
            binding.title.setTextColor(ContextCompat.getColor(this, R.color.pink))
            binding.nutrisi.setTextColor(ContextCompat.getColor(this, R.color.pink))
            binding.resep.setTextColor(ContextCompat.getColor(this, R.color.pink))
        }
    }
}