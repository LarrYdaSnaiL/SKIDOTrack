package com.skidotrack.skidotrack.activities

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityMasukBinding
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.LoginRequest
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.ui.AppNavigator
import kotlinx.coroutines.launch

class MasukActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMasukBinding

    private val forgotPasswordLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val resetEmail = result.data?.getStringExtra(ForgotPasswordActivity.EXTRA_EMAIL)
                if (!resetEmail.isNullOrBlank()) {
                    binding.loginEmail.setText(resetEmail)
                }
                binding.loginPassword.text?.clear()
                binding.loginPassword.requestFocus()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMasukBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val session = SessionManager(this)
        val api = ApiClient.getService(this)

        binding.back.setOnClickListener { finish() }

        binding.tvGoDaftar.setOnClickListener {
            startActivity(Intent(this, DaftarActivity::class.java))
            finish()
        }

        binding.forgetPassword.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java).apply {
                putExtra(ForgotPasswordActivity.EXTRA_EMAIL, binding.loginEmail.text.toString().trim())
            }
            forgotPasswordLauncher.launch(intent)
        }

        binding.btnLogin.setOnClickListener {
            hideKeyboard()
            val email = binding.loginEmail.text.toString().trim()
            val password = binding.loginPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email atau Kata Sandi tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnLogin.isEnabled = false
            binding.btnLogin.text = "Memproses..."
            lifecycleScope.launch {
                try {
                    val response = api.login(LoginRequest(email = email, password = password))
                    session.saveSession(response.token, response.user)

                    val user = response.user
                    if (!user.isUser) {
                        Toast.makeText(
                            this@MasukActivity,
                            "Selamat datang kembali, ${user.namaLengkap}!",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(this@MasukActivity, "Berhasil masuk!", Toast.LENGTH_SHORT).show()
                    }

                    val nextIntent = AppNavigator.resolveAuthenticatedIntent(
                        context = this@MasukActivity,
                        api = api,
                        session = session,
                        user = user
                    )
                    nextIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(nextIntent)
                    finish()
                } catch (e: Exception) {
                    Log.e("MasukActivity", "Login failed", e)
                    Toast.makeText(
                        this@MasukActivity,
                        ApiClient.extractErrorMessage(e, "Gagal Masuk! Periksa email dan kata sandi."),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.btnLogin.isEnabled = true
                    binding.btnLogin.text = "Masuk"
                }
            }
        }

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            val selection = binding.loginPassword.selectionEnd
            if (isChecked) {
                binding.loginPassword.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                binding.loginPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_on, 0, 0, 0
                )
            } else {
                binding.loginPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                binding.loginPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_off, 0, 0, 0
                )
            }
            binding.loginPassword.includeFontPadding = false
            binding.loginPassword.typeface = ResourcesCompat.getFont(this, R.font.poppinsmedium)
            if (selection >= 0) binding.loginPassword.setSelection(selection)
        }
    }
}
