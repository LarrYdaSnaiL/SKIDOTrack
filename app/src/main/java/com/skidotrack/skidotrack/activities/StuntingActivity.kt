package com.skidotrack.skidotrack.activities

import android.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityStuntingBinding
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import com.skidotrack.skidotrack.functions.loadYouTubeEmbed
import com.skidotrack.skidotrack.functions.openYouTubeVideo
import com.skidotrack.skidotrack.functions.saveImageToGallery
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette

class StuntingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStuntingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityStuntingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme(palette)

        binding.back.setOnClickListener { finish() }

        val stuntingVideoId = "HwEka4xz_sc?si=uW_UQZQdiQ4icaNc"
        binding.webStunting.loadYouTubeEmbed(stuntingVideoId)
        binding.sourceStunting.setOnClickListener { openYouTubeVideo(stuntingVideoId) }

        val dampakVideoId = "nMbskCQ6N7M?si=BsbMIZQRccT8TURK"
        binding.webDampak.loadYouTubeEmbed(dampakVideoId)
        binding.sourceDampak.setOnClickListener { openYouTubeVideo(dampakVideoId) }

        val pencegahanVideoId = "AHzG3AHSFW4?si=pf6MFxmFZsDKpUUi"
        binding.webPencegahan.loadYouTubeEmbed(pencegahanVideoId)
        binding.sourcePencegahan.setOnClickListener { openYouTubeVideo(pencegahanVideoId) }

        binding.jadwalImunisasi.setOnClickListener {
            val dialogLayout = layoutInflater.inflate(R.layout.dialog_foto, null)
            val lihatFoto = DialogFotoBinding.bind(dialogLayout)
            lihatFoto.foto.setImageDrawable(
                ContextCompat.getDrawable(this, R.drawable.edu_stunting_imunisasi)
            )

            AlertDialog.Builder(this)
                .setView(dialogLayout)
                .setPositiveButton("Simpan ke Galeri") { _, _ ->
                    saveImageToGallery(R.drawable.edu_stunting_imunisasi)
                }
                .setNegativeButton("Tutup", null)
                .show()
        }
    }

    private fun applyTheme(palette: ThemePalette) {
        val dark = palette.darkColor(this)
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(dark)

        listOf(
            binding.title,
            binding.sourceStunting, binding.sourceDampak, binding.sourcePencegahan,
            binding.titleStunting, binding.isiStunting,
            binding.titlePenyebab, binding.isiPenyebab,
            binding.titlePencegahan, binding.isiPencegahan, binding.isiPencegahan2,
            binding.titleDampak, binding.isiDampak,
            binding.titlePenanganan, binding.isiPenanganan,
        ).forEach { it.setTextColor(dark) }
    }
}
