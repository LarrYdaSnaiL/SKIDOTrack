package com.susaidsekuad.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var jk: String? = null
    private var auth = FirebaseAuth.getInstance()
    private var db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.passwordLogin.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                binding.passwordDaftar.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD

                binding.passwordLogin.includeFontPadding = false
                binding.passwordDaftar.includeFontPadding = false
                binding.passwordLogin.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinsregular)
                binding.passwordDaftar.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinsregular)
            } else {
                binding.passwordLogin.inputType =
                    InputType.TYPE_TEXT_VARIATION_PASSWORD or InputType.TYPE_CLASS_TEXT
                binding.passwordDaftar.inputType =
                    InputType.TYPE_TEXT_VARIATION_PASSWORD or InputType.TYPE_CLASS_TEXT

                binding.passwordLogin.includeFontPadding = false
                binding.passwordDaftar.includeFontPadding = false
                binding.passwordLogin.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinsregular)
                binding.passwordDaftar.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinsregular)
            }
        }

        binding.btnLogin.setOnClickListener {
            hideKeyboard()

            if (binding.formLogin.isVisible) {
                val email = binding.emailLogin.text.toString()
                val password = binding.passwordLogin.text.toString()

                if (email.isNotEmpty() && password.isNotEmpty()) {
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { login ->
                            if (login.isSuccessful) {
                                Toast.makeText(
                                    this,
                                    "Login Berhasil!",
                                    Toast.LENGTH_SHORT
                                ).show()
                                startActivity(Intent(this, DataAnakActivity::class.java))
                            } else {
                                Toast.makeText(
                                    this,
                                    "Login Gagal!",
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
            } else {
                binding.formLogin.visibility = View.VISIBLE
                binding.formDaftar.visibility = View.GONE

                binding.emailLogin.setText("")
                binding.passwordLogin.setText("")
                binding.namaDaftar.setText("")
                binding.emailDaftar.setText("")
                binding.passwordDaftar.setText("")
            }
        }

        binding.btnDaftar.setOnClickListener {
            hideKeyboard()

            if (binding.formDaftar.isVisible) {
                val nama = binding.namaDaftar.text.toString()
                val email = binding.emailDaftar.text.toString()
                val password = binding.passwordDaftar.text.toString()

                if (nama.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { daftar ->
                            if (daftar.isSuccessful) {
                                Toast.makeText(
                                    this,
                                    "Pendaftaran Berhasil!",
                                    Toast.LENGTH_SHORT
                                ).show()

                                val uid = FirebaseAuth.getInstance().currentUser!!.uid
                                val user = hashMapOf(
                                    "email" to email,
                                    "password" to password,
                                    "uid" to uid,
                                    "isUser" to true,
                                    "isCheck" to false
                                )
                                db.collection("Users").document(uid).set(user)

                                startActivity(Intent(this, DataAnakActivity::class.java))
                            } else {
                                Toast.makeText(
                                    this,
                                    "Pendaftaran Gagal!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                } else {
                    Toast.makeText(
                        this,
                        "Pastikan Semua Bagian Terisi!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } else {
                binding.formDaftar.visibility = View.VISIBLE
                binding.formLogin.visibility = View.GONE

                binding.emailLogin.setText("")
                binding.passwordLogin.setText("")
                binding.namaDaftar.setText("")
                binding.emailDaftar.setText("")
                binding.passwordDaftar.setText("")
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

    override fun onStart() {
        super.onStart()

        if (FirebaseAuth.getInstance().currentUser != null) {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

    }
}