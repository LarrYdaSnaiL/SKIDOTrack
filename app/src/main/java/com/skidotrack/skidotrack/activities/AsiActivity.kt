package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityAsiBinding

class AsiActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAsiBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityAsiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.back.setOnClickListener {
            finish()
        }

        val vid1 =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/7BxU-82r0vA?si=439C6sAF-YbnF-rg\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webAsi.loadData(vid1, "text/html", "utf-8")
        binding.webAsi.settings.javaScriptEnabled = true
        binding.webAsi.webChromeClient = WebChromeClient()

        binding.sourceAsi.setOnClickListener {
            val videoId = "7BxU-82r0vA?si=439C6sAF-YbnF-rg"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            intent.putExtra("VIDEO_ID", videoId)

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
                startActivity(intent)
            }
        }

        val vid2 =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/0K1BpuivBXA?si=WjfYzEDetUwG2A7S\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webKandungan.loadData(vid2, "text/html", "utf-8")
        binding.webKandungan.settings.javaScriptEnabled = true
        binding.webKandungan.webChromeClient = WebChromeClient()

        binding.sourceKandungan.setOnClickListener {
            val videoId = "0K1BpuivBXA?si=WjfYzEDetUwG2A7S"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            intent.putExtra("VIDEO_ID", videoId)

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
                startActivity(intent)
            }
        }

        val vid3 =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/d3woR3_BpME?si=xUXLGlMKibde_smy\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webPosisi.loadData(vid2, "text/html", "utf-8")
        binding.webPosisi.settings.javaScriptEnabled = true
        binding.webPosisi.webChromeClient = WebChromeClient()

        binding.sourcePosisi.setOnClickListener {
            val videoId = "d3woR3_BpME?si=xUXLGlMKibde_smy"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            intent.putExtra("VIDEO_ID", videoId)

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
                startActivity(intent)
            }
        }
    }

    private fun theme() {
        if (intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.main.setBackgroundColor(ContextCompat.getColor(this, R.color.bgCewe))
            binding.back.setCardBackgroundColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.title.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.sourceAsi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.sourcePosisi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.sourceKandungan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleAsi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiAsi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleManfaat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiManfaat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleKandungan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiKandungan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titlePosisi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPosisi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPosisi2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleMemerah.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleMenyimpan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}