package com.susaidsekuad.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityAsiBinding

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

        val videoAsi =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.edu_asi)
        binding.vvAsi.setVideoURI(videoAsi)

        binding.vvAsi.setOnClickListener {
            binding.vvAsi.requestFocus()
            if (binding.vvAsi.isPlaying) {
                binding.vvAsi.pause()
                binding.playAsi.visibility = View.VISIBLE
            } else {
                binding.vvAsi.start()
                binding.playAsi.visibility = View.GONE
            }
        }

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

        binding.vvAsi.setOnCompletionListener {
            binding.vvAsi.start()
        }

        val videoManfaat =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.edu_manfaat_asi)
        binding.vvManfaat.setVideoURI(videoManfaat)

        binding.vvManfaat.setOnClickListener {
            binding.vvManfaat.requestFocus()
            if (binding.vvManfaat.isPlaying) {
                binding.vvManfaat.pause()
                binding.playManfaat.visibility = View.VISIBLE
            } else {
                binding.vvManfaat.start()
                binding.playManfaat.visibility = View.GONE
            }
        }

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

        binding.vvManfaat.setOnCompletionListener {
            binding.vvManfaat.start()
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
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}