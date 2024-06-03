package com.susaidsekuad.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityIsiDataBinding

class IsiDataActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIsiDataBinding

    private lateinit var pUri: Uri
    private var value = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityIsiDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser?.uid.toString()).get()
            .addOnSuccessListener {
                binding.dataNama.setText(it.getString("namaLengkap"))
            }

        binding.unggahFoto.setOnClickListener {
            picker.launch("image/*")
        }

        binding.btnSimpanData.setOnClickListener {
            hideKeyboard()
            binding.btnSimpanData.isEnabled = false

            val jk = binding.rgJk.checkedRadioButtonId
            val jkValue = if (jk == R.id.rbPria) "Laki-laki" else "Perempuan"

            val nama = binding.dataNama.text.toString().capitalizeWord()
            val alamat = binding.dataAlamat.text.toString().capitalizeWord()
            val pekerjaan = binding.dataPekerjaan.text.toString().capitalizeWord()
            val nomor = binding.noHp.text.toString()

            if (
                nama.isNotEmpty() &&
                jkValue.isNotEmpty() &&
                alamat.isNotEmpty() &&
                pekerjaan.isNotEmpty() &&
                nomor.isNotEmpty() &&
                value
            ) {
                val fileName = "fotoProfil"
                val storage = Firebase.storage.reference
                    .child("Foto/${FirebaseAuth.getInstance().currentUser?.uid!!}/$fileName")
                storage.putFile(pUri).addOnSuccessListener {
                    storage.downloadUrl.addOnCompleteListener { task ->
                        val data = hashMapOf(
                            "namaLengkap" to nama,
                            "jenisKelamin" to jkValue,
                            "alamat" to alamat,
                            "pekerjaan" to pekerjaan,
                            "nomorTelepon" to nomor,
                            "isCheck" to true,
                            "fotoOrtu" to task.result.toString()
                        )
                        Firebase.firestore.collection("Users")
                            .document(FirebaseAuth.getInstance().currentUser!!.uid)
                            .set(data, SetOptions.merge())
                            .addOnSuccessListener {
                                Toast.makeText(this, "Data Berhasil Disimpan!", Toast.LENGTH_SHORT)
                                    .show()
                                val intent = Intent(this, DataAnakActivity::class.java)
                                startActivity(intent)
                                finish()
                            }
                            .addOnFailureListener {
                                Log.e("IsiDataActivity", "Error: ${it.message}")
                                Toast.makeText(
                                    this,
                                    "Gagal Menyimpan Data, Coba Lagi!",
                                    Toast.LENGTH_SHORT
                                ).show()
                                binding.btnSimpanData.isEnabled = true
                            }
                    }
                }
            } else {
                Toast.makeText(this, "Mohon Isi Semua Bagian yang Kosong!", Toast.LENGTH_SHORT)
                    .show()
                binding.btnSimpanData.isEnabled = true
            }
        }
    }

    //    Untuk Membuat Huruf Awal di Setiap Kata UpCase
    private fun String.capitalizeWord(): String =
        split(" ")
            .joinToString(" ") {
                it.lowercase().replaceFirstChar(Char::titlecase)
            }

    //    Untuk Menyembunyikan Keyboard
    private fun hideKeyboard() {
        hideKeyboard(currentFocus ?: View(this))
    }

    private fun Context.hideKeyboard(view: View) {
        val imm = getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                value = true

                binding.can.visibility = View.GONE
                binding.foto.visibility = View.VISIBLE
                binding.foto.setImageURI(pUri)
            }
        }
}