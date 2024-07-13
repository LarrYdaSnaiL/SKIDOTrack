package com.skidotrack.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityPengaturanAkunBinding

class PengaturanAkunActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPengaturanAkunBinding

    private val db = Firebase.firestore

    private lateinit var pUri: Uri
    private var value = false

    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak").toString() == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityPengaturanAkunBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        db.collection("Users").document(FirebaseAuth.getInstance().currentUser!!.uid).get()
            .addOnSuccessListener {
                binding.dataNama.setText(it.getString("namaLengkap"))
                binding.alamat.setText(it.getString("alamat"))
                binding.noHp.setText(it.getString("nomorTelepon").toString())
                binding.pekerjaan.setText(it.getString("pekerjaan"))
                binding.email.setText(it.getString("email"))
                Glide.with(this)
                    .load(it.getString("fotoOrtu"))
                    .into(binding.foto)
            }

        binding.back.setOnClickListener {
            finish()
        }

        binding.unggahFoto.setOnClickListener {
            picker.launch("image/*")
        }

        binding.btnSimpanData.setOnClickListener {
            val nama = binding.dataNama.text.toString().capitalizeWord()
            val alamat = binding.alamat.text.toString().capitalizeWord()
            val pekerjaan = binding.pekerjaan.text.toString().capitalizeWord()
            val email = binding.email.text.toString()
            val nomor = binding.noHp.text.toString()

            if (nama.isNotEmpty() && alamat.isNotEmpty() && pekerjaan.isNotEmpty() && email.isNotEmpty() && nomor.isNotEmpty()) {
                val data = hashMapOf(
                    "namaLengkap" to nama,
                    "alamat" to alamat,
                    "pekerjaan" to pekerjaan,
                    "email" to email,
                    "nomorTelepon" to nomor
                )

                db.collection("Users").document(FirebaseAuth.getInstance().currentUser!!.uid)
                    .set(data, SetOptions.merge())
                    .addOnSuccessListener {
                        Toast.makeText(this, "Data Berhasil Diubah!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
            } else if (nama.isNotEmpty() && alamat.isNotEmpty() && pekerjaan.isNotEmpty() && nomor.isNotEmpty() && value) {
                val fileName = "fotoProfil"
                val storage = Firebase.storage.reference
                    .child("Foto/${FirebaseAuth.getInstance().currentUser?.uid!!}/$fileName")
                storage.putFile(pUri).addOnSuccessListener {
                    storage.downloadUrl.addOnCompleteListener { task ->
                        val data = hashMapOf(
                            "namaLengkap" to nama,
                            "alamat" to alamat,
                            "pekerjaan" to pekerjaan,
                            "email" to email,
                            "nomorTelepon" to nomor,
                            "fotoOrtu" to task.result.toString()
                        )

                        db.collection("Users")
                            .document(FirebaseAuth.getInstance().currentUser!!.uid)
                            .set(data, SetOptions.merge())
                            .addOnSuccessListener {
                                Toast.makeText(this, "Data Berhasil Diubah!", Toast.LENGTH_SHORT)
                                    .show()
                                finish()
                            }
                    }
                }
            } else {
                Toast.makeText(this, "Data Tidak Boleh Kosong!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.hapusAkun.setOnClickListener {
            db.collection("Users").document(FirebaseAuth.getInstance().currentUser!!.uid).delete()
                .addOnCompleteListener {
                    Firebase.storage.reference.child("Foto/${FirebaseAuth.getInstance().currentUser!!.uid}/")
                        .delete()
                        .addOnCompleteListener {
                            Firebase.auth.currentUser!!.delete()
                                .addOnCompleteListener {
                                    Toast.makeText(
                                        this,
                                        "Akun Berhasil Dihapus!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                    startActivity(Intent(this, MainActivity::class.java))
                                    finish()
                                }
                        }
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

                binding.foto.setImageURI(pUri)
            }
        }

    private fun theme() {
        if (intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.back.setCardBackgroundColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.tvPengaturan.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.tvFoto.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )

            binding.dataNama.setBackgroundResource(R.drawable.profil_input_cewe)
            binding.dataNama.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.dataNama.setHintTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink70
                )
            )

            binding.alamat.setBackgroundResource(R.drawable.profil_input_cewe)
            binding.alamat.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.alamat.setHintTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink70
                )
            )

            binding.noHp.setBackgroundResource(R.drawable.profil_input_cewe)
            binding.noHp.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.noHp.setHintTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink70
                )
            )

            binding.pekerjaan.setBackgroundResource(R.drawable.profil_input_cewe)
            binding.pekerjaan.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.pekerjaan.setHintTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink70
                )
            )

            binding.email.setBackgroundResource(R.drawable.profil_input_cewe)
            binding.email.setTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink
                )
            )
            binding.email.setHintTextColor(
                AppCompatResources.getColorStateList(
                    this,
                    R.color.darkPink70
                )
            )

            binding.btnSimpanData.setBackgroundResource(R.drawable.profil_button_cewe)
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}