package com.skidotrack.skidotrack.activities

import android.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityMpasiBinding
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import com.skidotrack.skidotrack.functions.loadYouTubeEmbed
import com.skidotrack.skidotrack.functions.openYouTubeVideo
import com.skidotrack.skidotrack.functions.saveImageToGallery
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette

class MpasiActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMpasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityMpasiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme(palette)

        binding.back.setOnClickListener { finish() }

        binding.webSyarat.loadYouTubeEmbed("H2O_V4pSTrI?si=1GrlRxJ5uohQvnza")
        binding.sourceSyarat.setOnClickListener {
            openYouTubeVideo("H2O_V4pSTrI?si=pernH5615We6IRQT")
        }

        binding.mpasi.setOnClickListener {
            val dialogLayout = layoutInflater.inflate(R.layout.dialog_foto, null)
            val lihatFoto = DialogFotoBinding.bind(dialogLayout)
            lihatFoto.foto.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.edu_mpasi))

            AlertDialog.Builder(this)
                .setView(dialogLayout)
                .setPositiveButton("Simpan ke Galeri") { _, _ ->
                    saveImageToGallery(R.drawable.edu_mpasi)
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
            binding.sourceSyarat,
            binding.titleSyarat,
            binding.isiSyarat,
        ).forEach { it.setTextColor(dark) }
    }
}
