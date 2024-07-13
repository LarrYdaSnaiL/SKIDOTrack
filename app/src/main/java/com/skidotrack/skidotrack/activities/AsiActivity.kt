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
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/4Lrr687R9tA?si=VrKxkHPNkelv4bPl\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.web1.loadData(vid1, "text/html", "utf-8")
        binding.web1.settings.javaScriptEnabled = true
        binding.web1.webChromeClient = WebChromeClient()

        binding.sourceAsi.setOnClickListener {
            val videoId = "4Lrr687R9tA?si=tR71OPjIME1A80Sl"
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
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/3JuamHP3wqc?si=19OQzhfbNBmsKP0d\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.web2.loadData(vid2, "text/html", "utf-8")
        binding.web2.settings.javaScriptEnabled = true
        binding.web2.webChromeClient = WebChromeClient()

        binding.sourceManfaat.setOnClickListener {
            val videoId = "3JuamHP3wqc?si=rGH_wLwpdzetqHSf"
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
            binding.sourceManfaat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleAsi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiAsi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleManfaat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiManfaat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleAlasan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiAlasan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleFaktor.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiFaktor.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleCara.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCara.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraA.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraB.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraC.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraD.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraE.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraF.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraG.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraG1.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraG2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraG3.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraG4.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraGG.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraH.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCaraI.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}