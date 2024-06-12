package com.susaidsekuad.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityStuntingBinding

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

        val videoStunting =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.edu_stunting)
        binding.vvStunting.setVideoURI(videoStunting)

        binding.vvStunting.setOnClickListener {
            binding.vvStunting.requestFocus()
            if (binding.vvStunting.isPlaying) {
                binding.vvStunting.pause()
                binding.playStunting.visibility = View.VISIBLE
            } else {
                binding.vvStunting.start()
                binding.playStunting.visibility = View.GONE
            }
        }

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

        binding.vvStunting.setOnCompletionListener {
            binding.vvStunting.start()
        }

        val videoPenyebab =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.edu_penyebab_stunting)
        binding.vvPenyebab.setVideoURI(videoPenyebab)

        binding.vvPenyebab.setOnClickListener {
            binding.vvPenyebab.requestFocus()
            if (binding.vvPenyebab.isPlaying) {
                binding.vvPenyebab.pause()
                binding.playPenyebab.visibility = View.VISIBLE
            } else {
                binding.vvPenyebab.start()
                binding.playPenyebab.visibility = View.GONE
            }
        }

        binding.sourcePenyebab.setOnClickListener {
            val videoId = "sqdEVB9j0eg?si=K1fQ430P-C5pwl3zVid"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            intent.putExtra("VIDEO_ID", videoId)

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
                startActivity(intent)
            }
        }

        binding.vvPenyebab.setOnCompletionListener {
            binding.vvPenyebab.start()
        }
    }

    private fun theme() {
        if (intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.main.setBackgroundColor(ContextCompat.getColor(this, R.color.bgCewe))

            binding.back.setCardBackgroundColor(ContextCompat.getColor(this, R.color.darkPink))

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
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}