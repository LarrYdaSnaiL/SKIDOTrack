package com.skidotrack.skidotrack.activities

import android.content.ContentValues
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.webkit.WebChromeClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityStuntingBinding
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import java.io.OutputStream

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
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/HwEka4xz_sc?si=uW_UQZQdiQ4icaNc\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webStunting.loadData(vid1, "text/html", "utf-8")
        binding.webStunting.settings.javaScriptEnabled = true
        binding.webStunting.webChromeClient = WebChromeClient()

        binding.sourceStunting.setOnClickListener {
            val videoId = "HwEka4xz_sc?si=uW_UQZQdiQ4icaNc"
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
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/67FI6DqVdNs?si=LkmHFdJAooZOFPLh\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webPenyebab.loadData(vid2, "text/html", "utf-8")
        binding.webPenyebab.settings.javaScriptEnabled = true
        binding.webPenyebab.webChromeClient = WebChromeClient()

        binding.sourcePenyebab.setOnClickListener {
            val videoId =
                "67FI6DqVdNs?si=LkmHFdJAooZOFPLh"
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
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/nMbskCQ6N7M?si=BsbMIZQRccT8TURK\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webDampak.loadData(vid3, "text/html", "utf-8")
        binding.webDampak.settings.javaScriptEnabled = true
        binding.webDampak.webChromeClient = WebChromeClient()

        binding.sourcePenyebab.setOnClickListener {
            val videoId =
                "nMbskCQ6N7M?si=BsbMIZQRccT8TURK"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            intent.putExtra("VIDEO_ID", videoId)

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
                startActivity(intent)
            }
        }

        val vid4 =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/AHzG3AHSFW4?si=pf6MFxmFZsDKpUUi\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webPencegahan.loadData(vid4, "text/html", "utf-8")
        binding.webPencegahan.settings.javaScriptEnabled = true
        binding.webPencegahan.webChromeClient = WebChromeClient()

        binding.sourcePenyebab.setOnClickListener {
            val videoId =
                "AHzG3AHSFW4?si=pf6MFxmFZsDKpUUi"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))
            intent.putExtra("VIDEO_ID", videoId)

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
                startActivity(intent)
            }
        }

        binding.jadwalImunisasi.setOnClickListener {
            val builder = android.app.AlertDialog.Builder(this)
            val inflater = layoutInflater
            val dialogLayout = inflater.inflate(R.layout.dialog_foto, null)
            val lihatFoto = DialogFotoBinding.bind(dialogLayout)
            val dialogFoto = builder.create()
            dialogFoto.setView(dialogLayout)
            dialogFoto.show()

            lihatFoto.foto.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.edu_stunting_imunisasi))
            saveImageToGallery(R.drawable.edu_stunting_imunisasi)
        }
    }

    private fun saveImageToGallery(drawableId: Int) {
        val drawable = ContextCompat.getDrawable(this, drawableId) as BitmapDrawable
        val bitmap = drawable.bitmap
        val contentValues = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "stunting_imunisasi_${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES)
        }

        val uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
        uri?.let {
            val outputStream: OutputStream? = contentResolver.openOutputStream(it)
            outputStream?.use { stream ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)
                Toast.makeText(this, "Image saved to gallery", Toast.LENGTH_SHORT).show()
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
            binding.sourceDampak.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.sourcePencegahan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleStunting.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiStunting.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titlePenyebab.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenyebab.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titlePencegahan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPencegahan2.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleDampak.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiDampak.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titlePenanganan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiPenanganan.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}