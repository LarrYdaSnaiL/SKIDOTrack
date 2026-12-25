package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.TextViewCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.skidotrack.skidotrack.databinding.ActivityPengaturanAkunBinding
import com.skidotrack.skidotrack.functions.capitalizeWord
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class PengaturanAkunActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPengaturanAkunBinding
    private lateinit var palette: ThemePalette

    private var pUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityPengaturanAkunBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        val api = ApiClient.getService(this)
        val session = SessionManager(this)

        lifecycleScope.launch {
            try {
                val user = api.getMyProfile().user
                session.updateUser(user)
                binding.dataNama.setText(user.namaLengkap)
                binding.alamat.setText(user.alamat.orEmpty())
                binding.noHp.setText(user.nomorTelepon.orEmpty())
                binding.pekerjaan.setText(user.pekerjaan.orEmpty())
                binding.email.setText(user.email)
                if (!user.fotoOrtu.isNullOrBlank()) {
                    binding.foto.setPadding(0, 0, 0, 0)
                    binding.foto.imageTintList = null
                    Glide.with(this@PengaturanAkunActivity)
                        .load(user.fotoOrtu)
                        .into(binding.foto)
                }
            } catch (e: Exception) {
                Log.e("PengaturanAkunActivity", "Failed to load profile", e)
                Toast.makeText(
                    this@PengaturanAkunActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat profil"),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.back.setOnClickListener { finish() }

        binding.unggahFoto.setOnClickListener {
            picker.launch("image/*")
        }

        binding.btnSimpanData.setOnClickListener {
            val nama = binding.dataNama.text.toString().trim().capitalizeWord()
            val alamat = binding.alamat.text.toString().trim().capitalizeWord()
            val pekerjaan = binding.pekerjaan.text.toString().trim().capitalizeWord()
            val email = binding.email.text.toString().trim()
            val nomor = binding.noHp.text.toString().trim()

            if (nama.isEmpty() || email.isEmpty() ||
                (session.isUser() && (alamat.isEmpty() || pekerjaan.isEmpty() || nomor.isEmpty()))
            ) {
                Toast.makeText(this, "Data Tidak Boleh Kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnSimpanData.isEnabled = false
            binding.btnSimpanData.text = "Menyimpan..."
            lifecycleScope.launch {
                try {
                    val photoPart = pUri?.let {
                        uriToImagePart(this@PengaturanAkunActivity, it, "fotoOrtu")
                    }
                    val response = api.updateMyProfile(
                        namaLengkap = nama.toTextPart(),
                        email = email.toTextPart(),
                        alamat = alamat.takeIf { it.isNotEmpty() }?.toTextPart(),
                        pekerjaan = pekerjaan.takeIf { it.isNotEmpty() }?.toTextPart(),
                        nomorTelepon = nomor.takeIf { it.isNotEmpty() }?.toTextPart(),
                        fotoOrtu = photoPart
                    )
                    session.updateUser(response.user)
                    Toast.makeText(
                        this@PengaturanAkunActivity,
                        "Data Berhasil Diubah!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } catch (e: Exception) {
                    Log.e("PengaturanAkunActivity", "Failed to update profile", e)
                    Toast.makeText(
                        this@PengaturanAkunActivity,
                        ApiClient.extractErrorMessage(e, "Gagal mengubah data"),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.btnSimpanData.isEnabled = true
                    binding.btnSimpanData.text = "Simpan Data"
                }
            }
        }

        binding.hapusAkun.setOnClickListener {
            AppTheme.confirmDialog(
                context = this,
                title = "Hapus Akun Permanen?",
                message = "Tindakan ini tidak dapat dibatalkan. Seluruh data profil, anak, dan riwayat pertumbuhan akan dihapus permanen.",
                positiveLabel = "Hapus Akun"
            ) {
                binding.hapusAkun.isEnabled = false
                lifecycleScope.launch {
                    try {
                        api.deleteMyAccount()
                        session.clear()
                        Toast.makeText(
                            this@PengaturanAkunActivity,
                            "Akun Berhasil Dihapus!",
                            Toast.LENGTH_SHORT
                        ).show()
                        val intent = Intent(this@PengaturanAkunActivity, MainActivity::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                        startActivity(intent)
                        finish()
                    } catch (e: Exception) {
                        Log.e("PengaturanAkunActivity", "Failed to delete account", e)
                        Toast.makeText(
                            this@PengaturanAkunActivity,
                            ApiClient.extractErrorMessage(e, "Gagal menghapus akun"),
                            Toast.LENGTH_SHORT
                        ).show()
                        binding.hapusAkun.isEnabled = true
                    }
                }
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                binding.foto.setPadding(0, 0, 0, 0)
                binding.foto.imageTintList = null
                binding.foto.setImageURI(uri)
            }
        }

    private fun applyTheme() {
        val darkColor = palette.darkColor(this)
        val hintColor = palette.darkHintColor(this)
        val darkTint = palette.colorStateList(this, palette.dark)

        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(darkColor)
        binding.tvPengaturan.setTextColor(darkColor)
        binding.tvFoto.setTextColor(darkColor)
        if (pUri == null && binding.foto.imageTintList != null) {
            binding.foto.imageTintList = palette.colorStateList(this, palette.primary)
        }
        binding.btnSimpanData.background = AppTheme.roundedFill(this, palette.dark, 12f)

        listOf(binding.email, binding.dataNama, binding.noHp, binding.alamat, binding.pekerjaan).forEach { edit ->
            edit.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
            edit.setTextColor(darkColor)
            edit.setHintTextColor(hintColor)
            TextViewCompat.setCompoundDrawableTintList(edit, darkTint)
        }
    }
}
