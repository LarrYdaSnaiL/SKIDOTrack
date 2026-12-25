package com.skidotrack.skidotrack.activities

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.skidotrack.skidotrack.adapters.InputAdapter
import com.skidotrack.skidotrack.databinding.ActivityAddHubBinding
import com.skidotrack.skidotrack.datas.InputItem
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class AddHubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddHubBinding
    private lateinit var palette: ThemePalette
    private var photoUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityAddHubBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        binding.back.setOnClickListener { finish() }

        val inputItems = mutableListOf(InputItem())
        val adapter = InputAdapter(inputItems, palette)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.isNestedScrollingEnabled = false
        binding.recyclerView.adapter = adapter

        binding.addButton.setOnClickListener { adapter.addItem() }
        binding.removeButton.setOnClickListener { adapter.removeItem() }

        binding.gallery.setOnClickListener { picker.launch("image/*") }
        binding.labelFoto.setOnClickListener { picker.launch("image/*") }

        binding.kirim.setOnClickListener {
            val selectedUri = photoUri
            if (selectedUri == null) {
                Toast.makeText(this, "Mohon pilih foto terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val namaBahan = binding.namaBahan.text.toString().trim()
            if (namaBahan.isEmpty()) {
                Toast.makeText(this, "Mohon isi nama bahan terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (inputItems.any { it.kandungan.trim().isEmpty() || it.jumlah.trim().isEmpty() }) {
                Toast.makeText(
                    this,
                    "Mohon isi semua kandungan dan nilai terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val cleanedNutrisi = inputItems.map {
                InputItem(it.kandungan.trim(), it.jumlah.trim())
            }

            binding.kirim.isEnabled = false
            lifecycleScope.launch {
                try {
                    val photoPart = uriToImagePart(this@AddHubActivity, selectedUri, "fotoBahan")
                    val nutrisiJson = Gson().toJson(cleanedNutrisi)
                    ApiClient.getService(this@AddHubActivity).createHubItem(
                        namaBahan = namaBahan.toTextPart(),
                        nutrisi = nutrisiJson.toTextPart(),
                        fotoBahan = photoPart
                    )
                    Toast.makeText(
                        this@AddHubActivity,
                        "Healthy Under Budget Berhasil Ditambahkan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } catch (e: Exception) {
                    Log.e("AddHubActivity", "Failed to add HUB item", e)
                    Toast.makeText(
                        this@AddHubActivity,
                        ApiClient.extractErrorMessage(e, "Gagal menambahkan HUB"),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.kirim.isEnabled = true
                }
            }
        }
    }

    private fun applyTheme() {
        val dark = palette.darkColor(this)
        val hint = palette.darkHintColor(this)
        val darkTint = palette.colorStateList(this, palette.dark)

        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(dark)
        binding.kirim.background = AppTheme.roundedFill(this, palette.primary, 10f)
        binding.namaBahan.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
        binding.namaBahan.setTextColor(dark)
        binding.namaBahan.setHintTextColor(hint)
        binding.labelNutrisi.setTextColor(dark)
        binding.labelFoto.setTextColor(hint)

        binding.addButton.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
        binding.addButton.imageTintList = darkTint
        binding.removeButton.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
        binding.removeButton.imageTintList = darkTint
        binding.gallery.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
        binding.gallery.imageTintList = darkTint
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                photoUri = uri
                binding.fotoPesan.visibility = View.VISIBLE
                binding.fotoPesan.setImageURI(uri)
                binding.labelFoto.text = "Ganti foto bahan"
            }
        }
}
