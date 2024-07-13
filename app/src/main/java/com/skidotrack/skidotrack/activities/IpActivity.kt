package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityIpBinding

class IpActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityIpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.back.setOnClickListener {
            finish()
        }

        val vid =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/H2O_V4pSTrI?si=1GrlRxJ5uohQvnza\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.web.loadData(vid, "text/html", "utf-8")
        binding.web.settings.javaScriptEnabled = true
        binding.web.webChromeClient = WebChromeClient()

        binding.sourceIp.setOnClickListener {
            val videoId = "H2O_V4pSTrI?si=pernH5615We6IRQT"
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

            binding.sourceIp.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleIp.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiIp.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleGizi.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.subGizi1.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiGizi1.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.subGizi2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiGizi2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.subGizi3.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiGizi3.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}