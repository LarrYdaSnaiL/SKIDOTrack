package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityIsiDataBinding
import com.skidotrack.skidotrack.functions.capitalizeWord
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import kotlinx.coroutines.launch

class IsiDataActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIsiDataBinding
    private var pUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityIsiDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val api = ApiClient.getService(this)
        val session = SessionManager(this)

        val promptLogout = {
            AppTheme.confirmDialog(
                context = this,
                title = "Keluar dari Akun?",
                message = "Profil Anda belum selesai dilengkapi. Keluar sekarang untuk masuk dengan akun lain?",
                positiveLabel = "Keluar"
            ) {
                session.clear()
                val intent = Intent(this, MainActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                startActivity(intent)
                finish()
            }
        }

        binding.btnLogout.setOnClickListener { promptLogout() }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                promptLogout()
            }
        })

        lifecycleScope.launch {
            try {
                val user = api.getMyProfile().user
                session.updateUser(user)
                binding.dataNama.setText(user.namaLengkap)
            } catch (e: Exception) {
                Log.e("IsiDataActivity", "Failed to load profile", e)
            }
        }

        binding.unggahFoto.setOnClickListener {
            picker.launch("image/*")
        }

        binding.btnSimpanData.setOnClickListener {
            hideKeyboard()

            val jkValue = when (binding.rgJk.checkedRadioButtonId) {
                R.id.rbPria -> "Laki-laki"
                R.id.rbWanita -> "Perempuan"
                else -> ""
            }

            val nama = binding.dataNama.text.toString().trim().capitalizeWord()
            val alamat = binding.dataAlamat.text.toString().trim().capitalizeWord()
            val pekerjaan = binding.dataPekerjaan.text.toString().trim().capitalizeWord()
            val nomor = binding.noHp.text.toString().trim()

            if (jkValue.isEmpty()) {
                Toast.makeText(this, "Mohon pilih jenis kelamin terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (nama.isEmpty() || alamat.isEmpty() || pekerjaan.isEmpty() || nomor.isEmpty()) {
                Toast.makeText(this, "Mohon lengkapi semua kolom data diri", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            binding.btnSimpanData.isEnabled = false
            binding.btnSimpanData.text = "Menyimpan..."

            lifecycleScope.launch {
                try {
                    val photoPart = pUri?.let { uriToImagePart(this@IsiDataActivity, it, "fotoOrtu") }
                    val response = api.updateMyProfile(
                        namaLengkap = nama.toTextPart(),
                        jenisKelamin = jkValue.toTextPart(),
                        alamat = alamat.toTextPart(),
                        pekerjaan = pekerjaan.toTextPart(),
                        nomorTelepon = nomor.toTextPart(),
                        fotoOrtu = photoPart
                    )
                    session.updateUser(response.user)
                    Toast.makeText(
                        this@IsiDataActivity,
                        "Profil berhasil disimpan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    val intent = Intent(this@IsiDataActivity, DataAnakActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(intent)
                    finish()
                } catch (e: Exception) {
                    Log.e("IsiDataActivity", "Failed to save profile", e)
                    Toast.makeText(
                        this@IsiDataActivity,
                        ApiClient.extractErrorMessage(e, "Gagal menyimpan data, silakan coba lagi."),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.btnSimpanData.isEnabled = true
                    binding.btnSimpanData.text = "Simpan & Lanjut"
                }
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                binding.can.visibility = View.GONE
                binding.foto.visibility = View.VISIBLE
                binding.foto.setImageURI(uri)
            }
        }
}
