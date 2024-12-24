package com.skidotrack.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityMasukBinding

class MasukActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMasukBinding

    private var auth = FirebaseAuth.getInstance()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMasukBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.forgetPassword.setOnClickListener {
            //            Do Nothing
        }

        binding.btnLogin.setOnClickListener {
            hideKeyboard()
            val email = binding.loginEmail.text.toString()
            val password = binding.loginPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { login ->
                        if (login.isSuccessful) {
                            Firebase.firestore.collection("Users")
                                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                .get().addOnSuccessListener {
                                    if (it.data?.get("isUser").toString().toBoolean()) {
                                        if (it.data?.get("isCheck") == true) {
                                            Toast.makeText(
                                                this,
                                                "Berhasil Masuk!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            startActivity(
                                                Intent(
                                                    this,
                                                    DataAnakActivity::class.java
                                                )
                                            )
                                            finish()
                                        } else {
                                            startActivity(Intent(this, IsiDataActivity::class.java))
                                            finish()
                                        }
                                    } else {
                                        Toast.makeText(
                                            this,
                                            "Selamat Datang kembali ${
                                                it.data?.get("namaLengkap").toString()
                                            }!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        val intent = Intent(this, HomeAdminActivity::class.java)
                                        intent.putExtra("isUser", "false")
                                        intent.putExtra("jkAnak", "Laki-Laki")
                                        startActivity(intent)
                                        finish()
                                    }
                                }
                        } else {
                            Toast.makeText(
                                this,
                                "Gagal Masuk!",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            } else {
                Toast.makeText(
                    this,
                    "Email atau Password Kosong",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.loginPassword.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD

                binding.loginPassword.includeFontPadding = false
                binding.loginPassword.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinssemibold)

                binding.loginPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_on,
                    0,
                    0,
                    0
                )
            } else {
                binding.loginPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD

                binding.loginPassword.includeFontPadding = false
                binding.loginPassword.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinssemibold)

                binding.loginPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_off,
                    0,
                    0,
                    0
                )
            }
        }
    }

    //    Untuk Menyembunyikan Keyboard
    private fun hideKeyboard() {
        hideKeyboard(currentFocus ?: View(this))
    }

    private fun Context.hideKeyboard(view: View) {
        val imm = getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    override fun onBackPressed() {
        //        Do Nothing
    }
}