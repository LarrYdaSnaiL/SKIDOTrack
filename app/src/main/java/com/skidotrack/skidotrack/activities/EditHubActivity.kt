package com.skidotrack.skidotrack.activities

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.skidotrack.skidotrack.databinding.ActivityEditHubBinding
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class EditHubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditHubBinding
    private lateinit var palette: ThemePalette
    private var photoUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityEditHubBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        val hubId = intent.getIntExtra("hubId", -1)
        val api = ApiClient.getService(this)

        binding.back.setOnClickListener { finish() }

        if (hubId > 0) {
            binding.progressBar.visibility = View.VISIBLE
            lifecycleScope.launch {
                try {
                    val item = api.getHubDetail(hubId).item
                    binding.fotoPesan.visibility = View.VISIBLE
                    binding.namaBahan.setText(item.namaBahan)
                    Glide.with(this@EditHubActivity).load(item.fotoBahan).into(binding.fotoPesan)
                } catch (e: Exception) {
                    Log.e("EditHubActivity", "Failed to load HUB item", e)
                    Toast.makeText(
                        this@EditHubActivity,
                        ApiClient.extractErrorMessage(e, "Gagal memuat data HUB"),
                        Toast.LENGTH_SHORT
                    ).show()
                } finally {
                    binding.progressBar.visibility = View.GONE
                }
            }
        }

        binding.gallery.setOnClickListener { picker.launch("image/*") }
        binding.labelFoto.setOnClickListener { picker.launch("image/*") }

        binding.kirim.setOnClickListener {
            val namaBahan = binding.namaBahan.text.toString().trim()
            if (namaBahan.isEmpty() || hubId <= 0) {
                Toast.makeText(this, "Mohon isi nama bahan terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.kirim.isEnabled = false
            lifecycleScope.launch {
                try {
                    val photoPart = photoUri?.let { uriToImagePart(this@EditHubActivity, it, "fotoBahan") }
                    api.updateHubItem(
                        hubId = hubId,
                        namaBahan = namaBahan.toTextPart(),
                        fotoBahan = photoPart
                    )
                    Toast.makeText(
                        this@EditHubActivity,
                        "Data berhasil diubah!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } catch (e: Exception) {
                    Log.e("EditHubActivity", "Failed to update HUB item", e)
                    Toast.makeText(
                        this@EditHubActivity,
                        ApiClient.extractErrorMessage(e, "Gagal mengubah data"),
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
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(dark)
        binding.kirim.background = AppTheme.roundedFill(this, palette.primary, 10f)
        binding.namaBahan.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
        binding.namaBahan.setTextColor(dark)
        binding.namaBahan.setHintTextColor(hint)
        binding.gallery.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
        binding.gallery.imageTintList = palette.colorStateList(this, palette.dark)
        binding.labelFoto.setTextColor(hint)
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                photoUri = uri
                binding.fotoPesan.visibility = View.VISIBLE
                binding.fotoPesan.setImageURI(uri)
            }
        }
}
