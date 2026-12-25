package com.skidotrack.skidotrack.activities

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.InputType
import android.util.Log
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityForgotPasswordBinding
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.ForgotPasswordRequest
import com.skidotrack.skidotrack.network.ResetPasswordRequest
import com.skidotrack.skidotrack.network.VerifyResetOtpRequest
import kotlinx.coroutines.launch

class ForgotPasswordActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_EMAIL = "extra_email"
    }

    private enum class Step { EMAIL, OTP, NEW_PASSWORD }

    private lateinit var binding: ActivityForgotPasswordBinding
    private var currentStep = Step.EMAIL
    private var targetEmail = ""
    private var verifiedOtp = ""
    private var resendTimer: CountDownTimer? = null
    private var isCooldownActive = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefilled = intent.getStringExtra(EXTRA_EMAIL).orEmpty().trim()
        if (prefilled.isNotEmpty()) {
            binding.etEmail.setText(prefilled)
        }

        binding.back.setOnClickListener { handleBack() }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                handleBack()
            }
        })

        binding.btnSendOtp.setOnClickListener { requestOtp(isResend = false) }
        binding.btnResendOtp.setOnClickListener {
            if (!isCooldownActive) {
                requestOtp(isResend = true)
            }
        }
        binding.btnChangeEmail.setOnClickListener { showStep(Step.EMAIL) }
        binding.btnVerifyOtp.setOnClickListener { verifyOtp() }
        binding.btnResetPassword.setOnClickListener { submitNewPassword() }

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            togglePasswordField(binding.etNewPassword, isChecked)
            togglePasswordField(binding.etConfirmPassword, isChecked)
        }

        showStep(Step.EMAIL)
    }

    override fun onDestroy() {
        resendTimer?.cancel()
        super.onDestroy()
    }

    private fun handleBack() {
        when (currentStep) {
            Step.NEW_PASSWORD -> showStep(Step.OTP)
            Step.OTP -> showStep(Step.EMAIL)
            Step.EMAIL -> finish()
        }
    }

    private fun showStep(step: Step) {
        currentStep = step
        binding.stepEmail.visibility = if (step == Step.EMAIL) View.VISIBLE else View.GONE
        binding.stepOtp.visibility = if (step == Step.OTP) View.VISIBLE else View.GONE
        binding.stepNewPassword.visibility = if (step == Step.NEW_PASSWORD) View.VISIBLE else View.GONE

        binding.tvStepIndicator.text = when (step) {
            Step.EMAIL -> "Langkah 1 dari 3 • Masukkan Email"
            Step.OTP -> "Langkah 2 dari 3 • Verifikasi Kode OTP"
            Step.NEW_PASSWORD -> "Langkah 3 dari 3 • Buat Kata Sandi Baru"
        }
    }

    private fun requestOtp(isResend: Boolean) {
        hideKeyboard()
        val email = if (isResend) targetEmail else binding.etEmail.text.toString().trim()
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Masukkan alamat email yang valid", Toast.LENGTH_SHORT).show()
            return
        }

        if (isResend) {
            binding.btnResendOtp.isEnabled = false
            binding.btnResendOtp.text = "Mengirim..."
        } else {
            binding.btnSendOtp.isEnabled = false
            binding.btnSendOtp.text = "Mengirim..."
        }

        lifecycleScope.launch {
            try {
                val res = ApiClient.getService(this@ForgotPasswordActivity)
                    .forgotPassword(ForgotPasswordRequest(email = email))
                targetEmail = email
                verifiedOtp = ""
                binding.etOtp.text?.clear()
                binding.tvOtpInfo.text =
                    "Kode OTP 6 digit berlaku ${res.expiresInMinutes} menit telah dikirim ke $email."
                Toast.makeText(this@ForgotPasswordActivity, res.message, Toast.LENGTH_LONG).show()
                startResendCooldown(res.resendCooldownSeconds)
                showStep(Step.OTP)
            } catch (e: Exception) {
                Log.e("ForgotPasswordActivity", "Failed to request OTP", e)
                Toast.makeText(
                    this@ForgotPasswordActivity,
                    ApiClient.extractErrorMessage(e, "Gagal mengirim kode OTP"),
                    Toast.LENGTH_LONG
                ).show()
                if (isResend) {
                    binding.btnResendOtp.isEnabled = true
                    binding.btnResendOtp.text = "Kirim Ulang Kode"
                }
            } finally {
                binding.btnSendOtp.isEnabled = true
                binding.btnSendOtp.text = "Kirim Kode OTP"
            }
        }
    }

    private fun verifyOtp() {
        hideKeyboard()
        val otp = binding.etOtp.text.toString().trim()
        if (otp.length != 6 || !otp.all { it.isDigit() }) {
            Toast.makeText(this, "Kode OTP harus berupa 6 digit angka", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnVerifyOtp.isEnabled = false
        binding.btnVerifyOtp.text = "Memverifikasi..."
        lifecycleScope.launch {
            try {
                val res = ApiClient.getService(this@ForgotPasswordActivity)
                    .verifyResetOtp(VerifyResetOtpRequest(email = targetEmail, otp = otp))
                if (res.valid) {
                    verifiedOtp = otp
                    showStep(Step.NEW_PASSWORD)
                } else {
                    Toast.makeText(this@ForgotPasswordActivity, res.message, Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("ForgotPasswordActivity", "OTP verification failed", e)
                Toast.makeText(
                    this@ForgotPasswordActivity,
                    ApiClient.extractErrorMessage(e, "Kode OTP tidak valid"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.btnVerifyOtp.isEnabled = true
                binding.btnVerifyOtp.text = "Verifikasi Kode"
            }
        }
    }

    private fun submitNewPassword() {
        hideKeyboard()
        val newPassword = binding.etNewPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()

        if (newPassword.length < 6) {
            Toast.makeText(this, "Kata sandi baru minimal 6 karakter", Toast.LENGTH_SHORT).show()
            return
        }
        if (newPassword != confirmPassword) {
            Toast.makeText(this, "Konfirmasi kata sandi tidak cocok", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnResetPassword.isEnabled = false
        binding.btnResetPassword.text = "Menyimpan..."
        lifecycleScope.launch {
            try {
                val res = ApiClient.getService(this@ForgotPasswordActivity).resetPassword(
                    ResetPasswordRequest(
                        email = targetEmail,
                        otp = verifiedOtp,
                        newPassword = newPassword,
                    )
                )
                Toast.makeText(this@ForgotPasswordActivity, res.message, Toast.LENGTH_LONG).show()
                setResult(Activity.RESULT_OK, Intent().putExtra(EXTRA_EMAIL, targetEmail))
                finish()
            } catch (e: Exception) {
                Log.e("ForgotPasswordActivity", "Password reset failed", e)
                Toast.makeText(
                    this@ForgotPasswordActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memperbarui kata sandi"),
                    Toast.LENGTH_LONG
                ).show()
                binding.btnResetPassword.isEnabled = true
                binding.btnResetPassword.text = "Simpan Kata Sandi"
            }
        }
    }

    private fun startResendCooldown(seconds: Int) {
        resendTimer?.cancel()
        val safeSeconds = seconds.coerceAtLeast(1)
        isCooldownActive = true
        binding.btnResendOtp.isEnabled = false
        binding.btnResendOtp.alpha = 0.65f

        resendTimer = object : CountDownTimer(safeSeconds * 1000L, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                val sec = ((millisUntilFinished + 999) / 1000).toInt()
                binding.btnResendOtp.text = "Kirim ulang (${sec}d)"
            }

            override fun onFinish() {
                isCooldownActive = false
                binding.btnResendOtp.isEnabled = true
                binding.btnResendOtp.alpha = 1f
                binding.btnResendOtp.text = "Kirim Ulang Kode"
            }
        }.start()
    }

    private fun togglePasswordField(editText: EditText, visible: Boolean) {
        val selection = editText.selectionEnd
        if (visible) {
            editText.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            editText.setCompoundDrawablesWithIntrinsicBounds(R.drawable.app_password_on, 0, 0, 0)
        } else {
            editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            editText.setCompoundDrawablesWithIntrinsicBounds(R.drawable.app_password_off, 0, 0, 0)
        }
        editText.includeFontPadding = false
        editText.typeface = ResourcesCompat.getFont(this, R.font.poppinssemibold)
        if (selection >= 0) editText.setSelection(selection)
    }
}
