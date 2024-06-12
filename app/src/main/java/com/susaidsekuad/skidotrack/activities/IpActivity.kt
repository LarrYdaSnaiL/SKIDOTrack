package com.susaidsekuad.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityIpBinding

class IpActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIpBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        if(intent.extras?.getString("jkAnak") == "Laki-Laki") {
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

        val videoAsi =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.edu_isipiringku)
        binding.vvIp.setVideoURI(videoAsi)

        binding.vvIp.setOnClickListener {
            binding.vvIp.requestFocus()
            if (binding.vvIp.isPlaying) {
                binding.vvIp.pause()
                binding.playIp.visibility = View.VISIBLE
            } else {
                binding.vvIp.start()
                binding.playIp.visibility = View.GONE
            }
        }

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

        binding.vvIp.setOnCompletionListener {
            binding.vvIp.start()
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
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}