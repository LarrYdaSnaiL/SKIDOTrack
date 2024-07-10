package com.susaidsekuad.skidotrack.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.adapters.InputAdapter
import com.susaidsekuad.skidotrack.adapters.RecipeAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityAddRecipeBinding
import com.susaidsekuad.skidotrack.datas.InputItem
import com.susaidsekuad.skidotrack.datas.InputMenu

class AddRecipeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddRecipeBinding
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

        binding.kirim.setOnClickListener {
            binding.kirim.isEnabled = false

            if (inputItems.any { it.namaMasakan.isEmpty() || it.linkYoutube.isEmpty() }) {
                Toast.makeText(this, "Mohon isi semua kolom!", Toast.LENGTH_SHORT).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            if (inputItems.any() { !it.linkYoutube.contains("https://youtu.be/") }) {
                Toast.makeText(this, "Mohon masukkan link youtube yang valid!", Toast.LENGTH_SHORT)
                    .show()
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
                    Toast.makeText(this, "Menu Mpasi Berhasil Ditambahkan!", Toast.LENGTH_SHORT)
                        .show()
                    finish()
                }
        }
    }
}