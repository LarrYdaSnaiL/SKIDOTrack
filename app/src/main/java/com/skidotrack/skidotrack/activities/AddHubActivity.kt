package com.skidotrack.skidotrack.activities

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.InputAdapter
import com.skidotrack.skidotrack.databinding.ActivityAddHubBinding
import com.skidotrack.skidotrack.datas.InputItem

class AddHubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddHubBinding

    private lateinit var url: Uri
    private var value = false

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Boy)
        super.onCreate(savedInstanceState)
        binding = ActivityAddHubBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }

        val inputItems = mutableListOf(InputItem())
        val adapter = InputAdapter(inputItems)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.addButton.setOnClickListener {
            adapter.addItem()
            binding.recyclerView.scrollToPosition(inputItems.size - 1)
        }

        binding.removeButton.setOnClickListener {
            adapter.removeItem()
        }

        binding.gallery.setOnClickListener {
            picker.launch("image/*")
        }

        binding.kirim.setOnClickListener {
            binding.kirim.isEnabled = false

            if (!value) {
                Toast.makeText(
                    this,
                    "Mohon pilih foto terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            if (binding.namaBahan.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    "Mohon isi nama bahan terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            if (inputItems.any { it.kandungan.isEmpty() || it.jumlah.isEmpty() }) {
                Toast.makeText(
                    this,
                    "Mohon isi semua kandungan dan nilai terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                binding.kirim.isEnabled = true
                return@setOnClickListener
            }

            val str = Firebase.storage.reference.child("HUB/${binding.namaBahan.text}.jpg")
            str.putFile(url).addOnSuccessListener {
                str.downloadUrl.addOnSuccessListener {
                    val url = it.toString()
                    val db = Firebase.firestore
                    val hubMap = hashMapOf(
                        "namaBahan" to binding.namaBahan.text.toString(),
                        "fotoBahan" to url
                    )
                    db.collection("HUB")
                        .document(binding.namaBahan.text.toString())
                        .set(hubMap)
                        .addOnSuccessListener {
                            db.collection("HUB")
                                .document(binding.namaBahan.text.toString())
                                .collection("Nutrisi")
                                .get()
                                .addOnSuccessListener { documents ->
                                    var index = documents.size()

                                    inputItems.forEach { inputMenu ->
                                        val nutrisiMap = hashMapOf(
                                            "id" to index,
                                            "kandungan" to inputMenu.kandungan,
                                            "jumlah" to inputMenu.jumlah
                                        )
                                        db.collection("HUB")
                                            .document(binding.namaBahan.text.toString())
                                            .collection("Nutrisi")
                                            .document(index.toString())
                                            .set(nutrisiMap)
                                        index++
                                    }

                                    Toast.makeText(
                                        this,
                                        "Healty Under Budget Berhasil Ditambahkan!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    finish()
                                }
                        }
                }
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                url = uri
                value = true
            }
        }

}