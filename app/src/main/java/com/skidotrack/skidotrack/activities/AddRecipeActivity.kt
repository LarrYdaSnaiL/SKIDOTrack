package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.InputAdapter
import com.skidotrack.skidotrack.adapters.RecipeAdapter
import com.skidotrack.skidotrack.databinding.ActivityAddRecipeBinding
import com.skidotrack.skidotrack.datas.InputItem
import com.skidotrack.skidotrack.datas.InputMenu

class AddRecipeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddRecipeBinding

    @SuppressLint("NotifyDataSetChanged")
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Boy)
        super.onCreate(savedInstanceState)
        binding = ActivityAddRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }

        val inputItems = mutableListOf(InputMenu())
        val adapter = RecipeAdapter(inputItems)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.addButton.setOnClickListener {
            adapter.addItem()
            binding.recyclerView.scrollToPosition(inputItems.size - 1)
        }
        binding.removeButton.setOnClickListener {
            adapter.removeItem()
        }

        val inputNutrisi = mutableListOf(InputItem())
        val adapterNutrisi = InputAdapter(inputNutrisi)
        binding.nutrisiRecyclerView.adapter = adapterNutrisi
        binding.nutrisiRecyclerView.layoutManager = LinearLayoutManager(this)

        binding.addNutrisi.setOnClickListener {
            adapterNutrisi.addItem()
            binding.nutrisiRecyclerView.scrollToPosition(inputItems.size - 1)
        }
        binding.removeNutrisi.setOnClickListener {
            adapterNutrisi.removeItem()
        }

        Firebase.firestore.collection("HUB")
            .document(intent.getStringExtra("hubId").toString())
            .collection("Recipes").get().addOnSuccessListener {
                if (it.documents.isNotEmpty()) {
                    it.documents.forEach { document ->
                        val inputMenu = InputMenu(
                            document.getString("namaMasakan").toString(),
                            document.getString("linkYoutube").toString()
                        )
                        inputItems.add(inputMenu)
                    }
                    adapter.removeAt(0)
                    adapter.notifyDataSetChanged()
                }
            }

        Firebase.firestore.collection("HUB")
            .document(intent.getStringExtra("hubId").toString())
            .collection("Nutrisi").get().addOnSuccessListener {
                if (it.documents.isNotEmpty()) {
                    it.documents.forEach { document ->
                        val inputItem = InputItem(
                            document.getString("kandungan").toString(),
                            document.getString("jumlah").toString()
                        )
                        inputNutrisi.add(inputItem)
                    }
                    adapterNutrisi.removeAt(0)
                    adapterNutrisi.notifyDataSetChanged()
                }
            }

        binding.kirim.setOnClickListener {
            binding.kirim.isEnabled = false

            if (inputItems.any { it.namaMasakan.isEmpty() || it.linkYoutube.isEmpty() }) {
                Toast.makeText(this, "Mohon isi semua kolom!", Toast.LENGTH_SHORT).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            if (inputItems.any() { it.linkYoutube.isEmpty() } ||
                inputItems.any() { !it.linkYoutube.contains("https://youtu.be/") }
            ) {
                Toast.makeText(this, "Mohon masukkan link youtube yang valid!", Toast.LENGTH_SHORT)
                    .show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            if (inputNutrisi.any { it.kandungan.isEmpty() }) {
                Toast.makeText(this, "Mohon isi semua kolom nutrisi!", Toast.LENGTH_SHORT).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            if (inputNutrisi.any { it.jumlah.isEmpty() }) {
                Toast.makeText(this, "Mohon isi semua kolom kandungan!", Toast.LENGTH_SHORT).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            val db = Firebase.firestore
            db.collection("HUB")
                .document(intent.getStringExtra("hubId").toString())
                .get().addOnSuccessListener {
                    var index = 0
                    inputItems.forEach { inputMenu ->
                        val recipeMap = hashMapOf(
                            "id" to index,
                            "namaMasakan" to inputMenu.namaMasakan,
                            "linkYoutube" to inputMenu.linkYoutube
                        )
                        db.collection("HUB")
                            .document(intent.getStringExtra("hubId").toString())
                            .collection("Recipes")
                            .document(index.toString())
                            .set(recipeMap)
                        index++
                    }

                    var indexNutrisi = 0
                    inputNutrisi.forEach { inputItem ->
                        val nutrisiMap = hashMapOf(
                            "id" to indexNutrisi,
                            "kandungan" to inputItem.kandungan,
                            "jumlah" to inputItem.jumlah
                        )
                        db.collection("HUB")
                            .document(intent.getStringExtra("hubId").toString())
                            .collection("Nutrisi")
                            .document(indexNutrisi.toString())
                            .set(nutrisiMap)
                        indexNutrisi++
                    }

                    Toast.makeText(this, "Menu Mpasi Berhasil Ditambahkan!", Toast.LENGTH_SHORT)
                        .show()
                    finish()
                }
        }
    }
}