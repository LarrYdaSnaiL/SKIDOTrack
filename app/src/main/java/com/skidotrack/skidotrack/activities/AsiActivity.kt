package com.skidotrack.skidotrack.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.skidotrack.skidotrack.databinding.ActivityAsiBinding
import com.skidotrack.skidotrack.functions.loadYouTubeEmbed
import com.skidotrack.skidotrack.functions.openYouTubeVideo
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette

class AsiActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAsiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityAsiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme(palette)

        binding.back.setOnClickListener { finish() }

        val asiVideoId = "7BxU-82r0vA?si=439C6sAF-YbnF-rg"
        binding.webAsi.loadYouTubeEmbed(asiVideoId)
        binding.sourceAsi.setOnClickListener { openYouTubeVideo(asiVideoId) }

        val kandunganVideoId = "0K1BpuivBXA?si=WjfYzEDetUwG2A7S"
        binding.webKandungan.loadYouTubeEmbed(kandunganVideoId)
        binding.sourceKandungan.setOnClickListener { openYouTubeVideo(kandunganVideoId) }

        val posisiVideoId = "d3woR3_BpME?si=xUXLGlMKibde_smy"
        binding.webPosisi.loadYouTubeEmbed(posisiVideoId)
        binding.sourcePosisi.setOnClickListener { openYouTubeVideo(posisiVideoId) }
    }

    private fun applyTheme(palette: ThemePalette) {
        val dark = palette.darkColor(this)
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(dark)

        listOf(
            binding.title,
            binding.sourceAsi, binding.sourcePosisi, binding.sourceKandungan,
            binding.titleAsi, binding.isiAsi,
            binding.titleManfaat, binding.isiManfaat,
            binding.titleKandungan, binding.isiKandungan,
            binding.titlePosisi, binding.isiPosisi, binding.isiPosisi2,
            binding.titleMemerah, binding.titleMenyimpan,
        ).forEach { it.setTextColor(dark) }
    }
}
