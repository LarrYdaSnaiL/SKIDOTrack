package com.skidotrack.skidotrack.functions

import android.annotation.SuppressLint
import android.app.Activity
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat

fun Activity.hideKeyboard() {
    val view = currentFocus ?: View(this)
    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.hideSoftInputFromWindow(view.windowToken, 0)
}

fun String.capitalizeWord(): String =
    split(" ").joinToString(" ") {
        it.lowercase().replaceFirstChar(Char::titlecase)
    }

@SuppressLint("SetJavaScriptEnabled")
fun WebView.loadYouTubeEmbed(videoId: String) {
    val html =
        "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/$videoId\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe>"
    loadData(html, "text/html", "utf-8")
    settings.javaScriptEnabled = true
    webChromeClient = WebChromeClient()
}

fun Context.openYouTubeVideo(videoId: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId")).apply {
        putExtra("VIDEO_ID", videoId)
    }
    if (intent.resolveActivity(packageManager) != null) {
        startActivity(intent)
    } else {
        intent.data = Uri.parse("https://www.youtube.com/watch?v=$videoId")
        startActivity(intent)
    }
}

fun Context.saveImageToGallery(@DrawableRes drawableId: Int) {
    val bitmap = (ContextCompat.getDrawable(this, drawableId) as BitmapDrawable).bitmap
    val contentValues = ContentValues().apply {
        put(MediaStore.Images.Media.DISPLAY_NAME, "stunting_imunisasi_${System.currentTimeMillis()}.jpg")
        put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES)
    }
    val uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
    uri?.let {
        contentResolver.openOutputStream(it)?.use { stream ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)
            Toast.makeText(this, "Image saved to gallery", Toast.LENGTH_SHORT).show()
        }
    }
}
