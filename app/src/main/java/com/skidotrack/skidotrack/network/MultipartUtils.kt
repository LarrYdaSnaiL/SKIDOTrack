package com.skidotrack.skidotrack.network

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

private val TEXT_PLAIN = "text/plain".toMediaType()

fun String.toTextPart(): RequestBody = toRequestBody(TEXT_PLAIN)

suspend fun uriToImagePart(context: Context, uri: Uri, partName: String): MultipartBody.Part =
    withContext(Dispatchers.IO) {
        val resolver = context.contentResolver
        val mimeType = resolver.getType(uri) ?: "image/jpeg"
        val fileName = resolveFileName(context, uri) ?: "$partName.jpg"
        val bytes = resolver.openInputStream(uri)?.use { it.readBytes() }
            ?: throw IOException("Tidak dapat membaca file gambar yang dipilih")

        val requestBody = bytes.toRequestBody(mimeType.toMediaType())
        MultipartBody.Part.createFormData(partName, fileName, requestBody)
    }

private fun resolveFileName(context: Context, uri: Uri): String? {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
        ?.use { cursor ->
            if (cursor.moveToFirst()) {
                val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) return cursor.getString(idx)
            }
        }
    return null
}
