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
import com.skidotrack.skidotrack.databinding.ActivityMpasiBinding
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import java.io.OutputStream

class MpasiActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMpasiBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityMpasiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.back.setOnClickListener {
            finish()
        }

        val vid =
            "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/H2O_V4pSTrI?si=1GrlRxJ5uohQvnza\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
        binding.webSyarat.loadData(vid, "text/html", "utf-8")
        binding.webSyarat.settings.javaScriptEnabled = true
        binding.webSyarat.webChromeClient = WebChromeClient()

        binding.sourceSyarat.setOnClickListener {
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

        binding.mpasi.setOnClickListener {
            val builder = android.app.AlertDialog.Builder(this)
            val inflater = layoutInflater
            val dialogLayout = inflater.inflate(R.layout.dialog_foto, null)
            val lihatFoto = DialogFotoBinding.bind(dialogLayout)
            val dialogFoto = builder.create()
            dialogFoto.setView(dialogLayout)
            dialogFoto.show()

            lihatFoto.foto.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.edu_mpasi))
            saveImageToGallery(R.drawable.edu_mpasi)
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

            binding.sourceSyarat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))

            binding.titleSyarat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
            binding.isiSyarat.setTextColor(ContextCompat.getColor(this, R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}