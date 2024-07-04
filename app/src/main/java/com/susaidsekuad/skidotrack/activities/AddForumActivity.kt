package com.susaidsekuad.skidotrack.activities

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.documentfile.provider.DocumentFile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityAddForumBinding
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

class AddForumActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddForumBinding

    private var db = Firebase.firestore
    private var dbRef = Firebase.database.reference
    private var str = Firebase.storage.reference

    private var namaFile: String? = null
    private lateinit var pUri: Uri
    private var value: Boolean = false

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityAddForumBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.back.setOnClickListener {
            finish()
        }

        binding.gallery.setOnClickListener {
            picker.launch("image/*")
        }

        val ref = db.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .get()
        var foto: String? = null
        var nama: String? = null

        ref.addOnSuccessListener {
            nama = it.data?.get("namaLengkap")?.toString()
            foto = it.data?.get("fotoOrtu")?.toString()
        }

        binding.kirim.setOnClickListener {
            binding.kirim.isEnabled = false
            hideKeyboard()

            val pesan = binding.isiPesan.text.toString()

            val currentTime = SimpleDateFormat("HH:mm", Locale("in", "ID"))
            val formattedTime = currentTime.format(Date())

            val currentDate = SimpleDateFormat("dd MMMM yyyy", Locale("in", "ID"))
            val formattedDate = currentDate.format(Date())

            val forumId = getRandomString()
            dbRef.child("Forum").addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists() && forumId.isNotEmpty()) {
                        val size = snapshot.childrenCount.toInt()

                        if (pesan.isNotEmpty() && !value) {
                            Firebase.firestore.collection("Users")
                                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                .get().addOnSuccessListener { fs ->
                                    if (fs.data?.get("isUser").toString().toBoolean()) {
                                        val data = hashMapOf(
                                            "id" to size,
                                            "idForum" to forumId,
                                            "isiPesan" to pesan,
                                            "fotoOrtu" to foto,
                                            "namaOrtu" to nama,
                                            "fotoPesan" to null,
                                            "tanggal" to formattedDate,
                                            "jam" to formattedTime
                                        )
                                        dbRef.child("Forum").child(forumId).setValue(data)
                                            .addOnCompleteListener {
                                                finish()
                                                binding.kirim.isEnabled = true
                                            }
                                    } else {
                                        val data = hashMapOf(
                                            "id" to size,
                                            "idForum" to forumId,
                                            "isiPesan" to pesan,
                                            "fotoOrtu" to foto,
                                            "namaOrtu" to nama,
                                            "status" to fs.data?.get("status").toString(),
                                            "fotoPesan" to null,
                                            "tanggal" to formattedDate,
                                            "jam" to formattedTime
                                        )
                                        dbRef.child("Forum").child(forumId).setValue(data)
                                            .addOnCompleteListener {
                                                finish()
                                                binding.kirim.isEnabled = true
                                            }
                                    }
                                }
                        } else if (pesan.isNotEmpty() && value) {
                            val storage = str.child("Forum/${forumId}/$namaFile")
                            storage.putFile(pUri).addOnCompleteListener {
                                storage.downloadUrl.addOnCompleteListener { task ->
                                    Firebase.firestore.collection("Users")
                                        .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                        .get().addOnSuccessListener { fs ->
                                            if (fs.data?.get("isUser").toString().toBoolean()) {
                                                val data = hashMapOf(
                                                    "id" to size,
                                                    "idForum" to forumId,
                                                    "isiPesan" to pesan,
                                                    "fotoOrtu" to foto,
                                                    "namaOrtu" to nama,
                                                    "fotoPesan" to task.result.toString(),
                                                    "tanggal" to formattedDate,
                                                    "jam" to formattedTime
                                                )
                                                dbRef.child("Forum").child(forumId).setValue(data)
                                                    .addOnCompleteListener {
                                                        finish()
                                                        binding.kirim.isEnabled = true
                                                    }
                                            } else {
                                                val data = hashMapOf(
                                                    "id" to size,
                                                    "idForum" to forumId,
                                                    "isiPesan" to pesan,
                                                    "fotoOrtu" to foto,
                                                    "namaOrtu" to nama,
                                                    "status" to fs.data?.get("status").toString(),
                                                    "fotoPesan" to task.result.toString(),
                                                    "tanggal" to formattedDate,
                                                    "jam" to formattedTime
                                                )
                                                dbRef.child("Forum").child(forumId).setValue(data)
                                                    .addOnCompleteListener {
                                                        finish()
                                                        binding.kirim.isEnabled = true
                                                    }
                                            }
                                        }
                                }
                            }
                        } else {
                            binding.isiPesan.error = "Pesan Tidak Boleh Kosong!"
                        }
                    } else {
                        if (pesan.isNotEmpty() && !value) {
                            Firebase.firestore.collection("Users")
                                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                .get().addOnSuccessListener { fs ->
                                    if (fs.data?.get("isUser").toString().toBoolean()) {
                                        val data = hashMapOf(
                                            "id" to 0,
                                            "idForum" to forumId,
                                            "isiPesan" to pesan,
                                            "fotoOrtu" to foto,
                                            "namaOrtu" to nama,
                                            "fotoPesan" to null,
                                            "tanggal" to formattedDate,
                                            "jam" to formattedTime
                                        )
                                        dbRef.child("Forum").child(forumId).setValue(data)
                                            .addOnCompleteListener {
                                                finish()
                                            }
                                    } else {
                                        val data = hashMapOf(
                                            "id" to 0,
                                            "idForum" to forumId,
                                            "isiPesan" to pesan,
                                            "fotoOrtu" to foto,
                                            "namaOrtu" to nama,
                                            "status" to fs.data?.get("status").toString(),
                                            "fotoPesan" to null,
                                            "tanggal" to formattedDate,
                                            "jam" to formattedTime
                                        )
                                        dbRef.child("Forum").child(forumId).setValue(data)
                                            .addOnCompleteListener {
                                                finish()
                                            }
                                    }
                                }
                        } else if (pesan.isNotEmpty() && value) {
                            val storage = str.child("Forum/${forumId}/$namaFile")
                            storage.putFile(pUri).addOnCompleteListener {
                                storage.downloadUrl.addOnCompleteListener { task ->
                                    Firebase.firestore.collection("Users")
                                        .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                        .get().addOnSuccessListener { fs ->
                                            if (fs.data?.get("isUser").toString().toBoolean()) {
                                                val data = hashMapOf(
                                                    "id" to 0,
                                                    "idForum" to forumId,
                                                    "isiPesan" to pesan,
                                                    "fotoOrtu" to foto,
                                                    "namaOrtu" to nama,
                                                    "fotoPesan" to task.result.toString(),
                                                    "tanggal" to formattedDate,
                                                    "jam" to formattedTime
                                                )
                                                dbRef.child("Forum").child(forumId).setValue(data)
                                                    .addOnCompleteListener {
                                                        finish()
                                                    }
                                            } else {
                                                val data = hashMapOf(
                                                    "id" to 0,
                                                    "idForum" to forumId,
                                                    "isiPesan" to pesan,
                                                    "fotoOrtu" to foto,
                                                    "namaOrtu" to nama,
                                                    "status" to fs.data?.get("status").toString(),
                                                    "fotoPesan" to task.result.toString(),
                                                    "tanggal" to formattedDate,
                                                    "jam" to formattedTime
                                                )
                                                dbRef.child("Forum").child(forumId).setValue(data)
                                                    .addOnCompleteListener {
                                                        finish()
                                                    }
                                            }
                                        }
                                }
                            }
                        } else {
                            binding.isiPesan.error = "Pesan Tidak Boleh Kosong!"
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    // Handle the error
                    Log.e("DataAnak", "Error: ${error.message}")
                }
            })
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                value = true

                namaFile = uri.let { DocumentFile.fromSingleUri(this, it)?.name }

                binding.fotoPesan.visibility = View.VISIBLE
                binding.fotoPesan.setImageURI(uri)
            }
        }

    private fun theme() {
        if (intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.main.setBackgroundColor(getColor(R.color.bgCewe))

            binding.back.setCardBackgroundColor(getColor(R.color.darkPink))
            binding.kirim.backgroundTintList = ColorStateList.valueOf(getColor(R.color.darkPink))

            binding.isiPesan.background =
                AppCompatResources.getDrawable(this, R.drawable.forum_inp_cewe)
            binding.isiPesan.setTextColor(getColor(R.color.darkPink))
            binding.isiPesan.setHintTextColor(getColor(R.color.darkPink))

            binding.gallery.imageTintList = ColorStateList.valueOf(getColor(R.color.darkPink))
            binding.gallery.background =
                AppCompatResources.getDrawable(this, R.drawable.forum_inp_cewe)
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

    //    Bikin Random String
    private fun getRandomString(): String {
        val allowedChars = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return (1..20)
            .map { allowedChars.random() }
            .joinToString("")
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}