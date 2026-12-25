package com.skidotrack.skidotrack.activities

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.databinding.ActivityAddForumBinding
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class AddForumActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddForumBinding
    private lateinit var palette: ThemePalette

    private var pUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityAddForumBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        binding.back.setOnClickListener { finish() }

        binding.gallery.setOnClickListener {
            picker.launch("image/*")
        }

        binding.kirim.setOnClickListener {
            hideKeyboard()
            val pesan = binding.isiPesan.text.toString().trim()
            if (pesan.isEmpty()) {
                binding.isiPesan.error = "Pesan Tidak Boleh Kosong!"
                return@setOnClickListener
            }

            binding.kirim.isEnabled = false
            binding.kirim.text = "Mengirim..."
            lifecycleScope.launch {
                try {
                    val photoPart = pUri?.let { uriToImagePart(this@AddForumActivity, it, "fotoPesan") }
                    ApiClient.getService(this@AddForumActivity).createForumPost(
                        isiPesan = pesan.toTextPart(),
                        fotoPesan = photoPart
                    )
                    finish()
                } catch (e: Exception) {
                    Log.e("AddForumActivity", "Failed to create forum post", e)
                    Toast.makeText(
                        this@AddForumActivity,
                        ApiClient.extractErrorMessage(e, "Gagal mengirim pesan"),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.kirim.isEnabled = true
                    binding.kirim.text = "Kirim"
                }
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                binding.fotoPesan.visibility = View.VISIBLE
                binding.fotoPesan.setImageURI(uri)
            }
        }

    private fun applyTheme() {
        val darkColor = palette.darkColor(this)
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(darkColor)
        binding.kirim.background = AppTheme.roundedFill(this, palette.dark, 18f)

        binding.isiPesan.background = AppTheme.roundedOutline(this, palette.dark, 12f, 1.5f)
        binding.isiPesan.setTextColor(darkColor)
        binding.isiPesan.setHintTextColor(palette.darkHintColor(this))

        binding.gallery.background = AppTheme.roundedOutline(this, palette.dark, 10f, 1.5f)
        binding.gallery.imageTintList = palette.colorStateList(this, palette.dark)
    }
}
