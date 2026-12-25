package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityDaftarBinding
import com.skidotrack.skidotrack.functions.capitalizeWord
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.RegisterRequest
import com.skidotrack.skidotrack.network.SessionManager
import kotlinx.coroutines.launch

class DaftarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDaftarBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDaftarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val session = SessionManager(this)
        val api = ApiClient.getService(this)

        binding.back.setOnClickListener { finish() }

        binding.tvGoMasuk.setOnClickListener {
            startActivity(Intent(this, MasukActivity::class.java))
            finish()
        }

        binding.btnDaftar.setOnClickListener {
            hideKeyboard()
            val nama = binding.daftarNama.text.toString().trim().capitalizeWord()
            val email = binding.daftarEmail.text.toString().trim()
            val password = binding.daftarPassword.text.toString()

            if (nama.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Pastikan semua kolom sudah terisi ya, Bunda", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.length < 6) {
                Toast.makeText(this, "Kata sandi minimal 6 huruf atau angka", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnDaftar.isEnabled = false
            binding.btnDaftar.text = "Mendaftar..."
            lifecycleScope.launch {
                try {
                    val response = api.register(
                        RegisterRequest(
                            namaLengkap = nama,
                            email = email,
                            password = password
                        )
                    )
                    session.saveSession(response.token, response.user)
                    Toast.makeText(this@DaftarActivity, "Pendaftaran berhasil!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@DaftarActivity, IsiDataActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(intent)
                    finish()
                } catch (e: Exception) {
                    Log.e("DaftarActivity", "Registration failed", e)
                    Toast.makeText(
                        this@DaftarActivity,
                        ApiClient.extractErrorMessage(e, "Pendaftaran gagal!"),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.btnDaftar.isEnabled = true
                    binding.btnDaftar.text = "Daftar"
                }
            }
        }

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            val selection = binding.daftarPassword.selectionEnd
            if (isChecked) {
                binding.daftarPassword.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                binding.daftarPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_on, 0, 0, 0
                )
            } else {
                binding.daftarPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                binding.daftarPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_off, 0, 0, 0
                )
            }
            binding.daftarPassword.includeFontPadding = false
            binding.daftarPassword.typeface = ResourcesCompat.getFont(this, R.font.poppinsmedium)
            if (selection >= 0) binding.daftarPassword.setSelection(selection)
        }
    }
}
