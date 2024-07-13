package com.skidotrack.skidotrack.activities

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityEditHubBinding

class EditHubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditHubBinding

    private lateinit var url: Uri
    private var value = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditHubBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }

        Firebase.firestore.collection("HUB")
            .document(intent.getStringExtra("hubId").toString())
            .get().addOnSuccessListener {
                binding.fotoPesan.visibility = View.VISIBLE
                binding.namaBahan.setText(it.getString("namaBahan"))
                Glide.with(this).load(it.getString("fotoBahan")).into(binding.fotoPesan)
            }

        binding.gallery.setOnClickListener {
            picker.launch("image/*")
        }

        binding.kirim.setOnClickListener {
            binding.kirim.isEnabled = false

            if (binding.namaBahan.text.toString().isNotEmpty()) {
                if (value) {
                    val ref = Firebase.storage.reference.child("HUB")
                        .child(intent.getStringExtra("hubId").toString())

                    ref.putFile(url)
                        .addOnSuccessListener {
                            ref.downloadUrl.addOnSuccessListener { url ->
                                Firebase.firestore.collection("HUB")
                                    .document(intent.getStringExtra("hubId").toString())
                                    .update(
                                        mapOf(
                                            "namaBahan" to binding.namaBahan.text.toString(),
                                            "fotoBahan" to url.toString()
                                        )
                                    ).addOnSuccessListener {
                                        Toast.makeText(
                                            this,
                                            "Data berhasil diubah!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        finish()
                                    }
                            }
                        }
                } else {
                    Firebase.firestore.collection("HUB")
                        .document(intent.getStringExtra("hubId").toString())
                        .update(
                            mapOf(
                                "namaBahan" to binding.namaBahan.text.toString()
                            )
                        ).addOnSuccessListener {
                            Toast.makeText(
                                this,
                                "Data berhasil diubah!",
                                Toast.LENGTH_SHORT
                            ).show()
                            finish()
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

                binding.fotoPesan.setImageURI(uri)
            }
        }
}