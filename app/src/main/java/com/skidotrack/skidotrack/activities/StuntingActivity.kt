package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityStuntingBinding

class StuntingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStuntingBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityStuntingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.back.setOnClickListener {
            finish()
        }

        val vid1 =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/ZuHRHv-_KXw?si=6P4zyKpmNguuh9O_\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.web1.loadData(vid1, "text/html", "utf-8")
        binding.web1.settings.javaScriptEnabled = true
        binding.web1.webChromeClient = WebChromeClient()

        binding.sourceStunting.setOnClickListener {
            val videoId = "ZuHRHv-_KXw?si=t-MKSTqfvHRT0BC2"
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
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/sqdEVB9j0eg?si=uZVwC4EZBrLQx8B8\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.web2.loadData(vid2, "text/html", "utf-8")
        binding.web2.settings.javaScriptEnabled = true
        binding.web2.webChromeClient = WebChromeClient()

        binding.sourcePenyebab.setOnClickListener {
            val videoId =
                "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/sqdEVB9j0eg?si=uZVwC4EZBrLQx8B8\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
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

            binding.sourceStunting.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.sourcePenyebab.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleStunting.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiStunting.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.titlePenyebab.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebab.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.penyebabA.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabA.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.penyebabB.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabB.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.penyebabC.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabC.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabD.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabE.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabF.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabG.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebabH.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleCiri.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiri.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiri2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriA.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriB.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriC.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriD.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriE.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriF.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriG.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriH.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriI.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriJ.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriK.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiCiriL.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titlePencegahan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanA.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanB.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanB1.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanB2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanB3.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanB4.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanC.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanD.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahanD1.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}