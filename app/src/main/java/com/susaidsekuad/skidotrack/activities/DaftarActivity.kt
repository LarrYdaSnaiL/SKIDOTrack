package com.susaidsekuad.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.res.ResourcesCompat
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityDaftarBinding
import com.susaidsekuad.skidotrack.databinding.ActivityMasukBinding

class DaftarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDaftarBinding

    private var auth = FirebaseAuth.getInstance()
    private var db = Firebase.firestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDaftarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnDaftar.setOnClickListener {
            hideKeyboard()
            val nama = binding.daftarNama.text.toString().capitalizeWord()
            val email = binding.daftarEmail.text.toString()
            val password = binding.daftarPassword.text.toString()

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
                                "namaLengkap" to nama,
                                "password" to password,
                                "uid" to uid,
                                "isUser" to true,
                                "isCheck" to false
                            )
                            db.collection("Users").document(uid).set(user)
                            startActivity(Intent(this, DataAnakActivity::class.java))
                            finish()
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
        }

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.daftarPassword.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD

                binding.daftarPassword.includeFontPadding = false
                binding.daftarPassword.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinssemibold)

                binding.daftarPassword.setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.app_password_on,
                    0,
                    0,
                    0
                )
            } else {
                binding.daftarPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD

                binding.daftarPassword.includeFontPadding = false
                binding.daftarPassword.typeface =
                    ResourcesCompat.getFont(this, R.font.poppinssemibold)

                binding.daftarPassword.setCompoundDrawablesWithIntrinsicBounds(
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

    //    Untuk Membuat Huruf Awal di Setiap Kata UpCase
    private fun String.capitalizeWord(): String =
        split(" ")
            .joinToString(" ") {
                it.lowercase().replaceFirstChar(Char::titlecase)
            }

    override fun onBackPressed() {
        //        Do Nothing
    }
}