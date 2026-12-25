package com.skidotrack.skidotrack.network

import android.content.Context
import com.google.gson.Gson
import com.skidotrack.skidotrack.BuildConfig
import okhttp3.OkHttpClient
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

object ApiClient {
    private val gson = Gson()

    @Volatile
    private var apiService: ApiService? = null

    fun getService(context: Context): ApiService {
        return apiService ?: synchronized(this) {
            apiService ?: buildService(context.applicationContext).also { apiService = it }
        }
    }

    private fun buildService(appContext: Context): ApiService {
        val session = SessionManager(appContext)
        val okHttpClient = OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val original = chain.request()
                val token = session.getToken()
                val request = if (!token.isNullOrBlank()) {
                    original.newBuilder()
                        .header("Authorization", "Bearer $token")
                        .build()
                } else {
                    original
                }
                chain.proceed(request)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl(BuildConfig.API_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(ApiService::class.java)
    }

    fun isUnauthorized(error: Throwable): Boolean =
        error is HttpException && error.code() == 401

    fun extractErrorMessage(error: Throwable, fallback: String = "Terjadi kesalahan"): String {
        if (error is HttpException) {
            val raw = error.response()?.errorBody()?.string()
            if (!raw.isNullOrBlank()) {
                val parsed = runCatching { gson.fromJson(raw, ErrorResponse::class.java) }.getOrNull()
                if (!parsed?.error.isNullOrBlank()) {
                    return parsed!!.error!!
                }
            }
            return "$fallback (HTTP ${error.code()})"
        }
        if (error is IOException) {
            return "Gagal terhubung ke server. Periksa koneksi internet Anda."
        }
        return error.message ?: fallback
    }
}
