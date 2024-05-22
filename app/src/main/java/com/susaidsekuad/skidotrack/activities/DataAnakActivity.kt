package com.susaidsekuad.skidotrack.activities

import android.annotation.SuppressLint
import android.app.ActionBar
import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.Window
import android.view.inputmethod.InputMethodManager
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.documentfile.provider.DocumentFile
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.adapters.DataAnakAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityDataAnakBinding
import com.susaidsekuad.skidotrack.databinding.DialogDataAnakBinding
import com.susaidsekuad.skidotrack.datas.DataAnak
import com.susaidsekuad.skidotrack.functions.totalMonths
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class DataAnakActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDataAnakBinding

    private var db = Firebase.firestore
    private var str = Firebase.storage.reference

    private lateinit var dataAnak: ArrayList<DataAnak>
    private lateinit var adapter: DataAnakAdapter

    private lateinit var pUri: Uri
    private var value: Boolean = false

    private var jkAnak: String? = null

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDataAnakBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val ref = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)

        ref.get().addOnSuccessListener {
            if (!it.data?.get("isCheck").toString().toBoolean()) {
                val intent = Intent(this, IsiDataActivity::class.java)
                startActivity(intent)
            }
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        dataAnak = ArrayList()
        adapter = DataAnakAdapter(this, dataAnak)
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        val totalAnak = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .collection("DataAnak")

        totalAnak.get().addOnSuccessListener {
            if (it.size() > 4) {
                binding.fab.visibility = View.GONE
            }
        }

        adapter.setOnClickCallback(object : DataAnakAdapter.OnItemClickCallback {
            override fun onItemClicked(data: DataAnak) {
                val builder = android.app.AlertDialog.Builder(this@DataAnakActivity)
                builder.setTitle("Yakin Ingin Menghapus Data ${data.namaLengkap}?")
                builder.setMessage("Pilih Salah Satu dari Pilihan Dibawah!")

                builder.setPositiveButton("Yakin") { _, _ ->
                    db.collection("Users")
                        .document(FirebaseAuth.getInstance().currentUser!!.uid)
                        .collection("DataAnak")
                        .document("${data.namaLengkap}")
                        .delete()
                        .addOnSuccessListener {
                            Toast.makeText(
                                this@DataAnakActivity,
                                "Data Berhasil Dihapus!",
                                Toast.LENGTH_SHORT
                            ).show()
                            str.child(
                                "Foto/${FirebaseAuth.getInstance().currentUser!!.uid}/Foto Anak/${data.namaLengkap}/${data.namaLengkap}"
                            ).delete().addOnSuccessListener {
                                finish()
                                startActivity(intent)
                            }
                        }
                }

                builder.setNegativeButton("Batal") { _, _ ->
                    //  Do Something
                }
                builder.show()
            }
        })

        adapter.setOnCardClickCallback(object : DataAnakAdapter.OnCardClickCallback {
            override fun onCardClicked(data: DataAnak) {
                val intent = Intent(this@DataAnakActivity, HomeActivity::class.java)
                intent.putExtra("namaAnak", data.namaLengkap)
                intent.putExtra("jkAnak", data.jenisKelamin)
                startActivity(intent)
            }
        })

        binding.fab.setOnClickListener {
            val view: View = layoutInflater.inflate(R.layout.dialog_data_anak, null)
            val bind: DialogDataAnakBinding = DialogDataAnakBinding.bind(view)
            val dialog = Dialog(this@DataAnakActivity)
            dialog.create()
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            dialog.setCancelable(false)
            dialog.setContentView(view)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.window?.setLayout(
                ActionBar.LayoutParams.MATCH_PARENT,
                ActionBar.LayoutParams.WRAP_CONTENT
            )
            dialog.show()

            bind.back.setOnClickListener {
                dialog.dismiss()
            }

            bind.tanggalLahir.setOnClickListener {
                val calendar = Calendar.getInstance()
                val datePickerDialog = DatePickerDialog(
                    this, { _, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                        val selectedDate = Calendar.getInstance()
                        selectedDate.set(year, monthOfYear, dayOfMonth)
                        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        val formattedDate = dateFormat.format(selectedDate.time)
                        bind.tanggalLahir.setText(formattedDate)
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                )
                datePickerDialog.show()
            }

            bind.fotoAnak.setOnClickListener {
                picker.launch("image/*")
            }

            bind.radioGroup.setOnCheckedChangeListener(
                RadioGroup.OnCheckedChangeListener { _, checkedId ->
                    val radio: RadioButton = dialog.findViewById(checkedId)
                    jkAnak = radio.text.toString()
                }
            )

            bind.btnAdd.setOnClickListener {
                hideKeyboard()
                val namaAnak = bind.namaAnak.text.toString().capitalizeWord()
                val tanggalLahir = bind.tanggalLahir.text.toString()

                if (namaAnak.isNotEmpty() && jkAnak!!.isNotEmpty() && tanggalLahir.isNotEmpty() && value) {
                    totalAnak.document(namaAnak).get().addOnSuccessListener {
                        if (!it.exists()) {
                            if (totalMonths(tanggalLahir) <= 60) {
                                bind.btnAdd.setTextColor(Color.GRAY)
                                bind.btnAdd.isEnabled = false
                                val storage =
                                    str.child("Foto/${FirebaseAuth.getInstance().currentUser!!.uid}/Foto Anak/${namaAnak}/${namaAnak}")
                                storage.putFile(pUri).addOnSuccessListener {
                                    storage.downloadUrl
                                        .addOnSuccessListener { uri ->
                                            val dataAnak = hashMapOf(
                                                "namaLengkap" to namaAnak,
                                                "jenisKelamin" to jkAnak,
                                                "tanggalLahir" to tanggalLahir,
                                                "fotoAnak" to uri
                                            )

                                            db.collection("Users")
                                                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                                .collection("DataAnak")
                                                .document(namaAnak)
                                                .set(dataAnak)
                                                .addOnSuccessListener {
                                                    Toast.makeText(
                                                        this,
                                                        "Data Berhasil Ditambahkan!",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                    dialog.dismiss()
                                                    finish()
                                                    startActivity(intent)
                                                }
                                            bind.btnAdd.isEnabled = true
                                        }
                                }
                            } else {
                                Toast.makeText(
                                    this,
                                    "Usia Anak Tidak Boleh Lebih Dari 5 Tahun!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        } else {
                            Toast.makeText(this, "Data Sudah Ada!", Toast.LENGTH_SHORT).show()
                            bind.btnAdd.isEnabled = true
                        }
                    }
                } else {
                    Toast.makeText(this, "Data Tidak Boleh Kosong!", Toast.LENGTH_SHORT).show()
                    bind.btnAdd.isEnabled = true
                }
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                value = true
            }
        }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        db.collection("Users").document(FirebaseAuth.getInstance().currentUser!!.uid)
            .collection("DataAnak")
            .orderBy("namaLengkap", Query.Direction.ASCENDING)
            .addSnapshotListener { value, _ ->
                for (dc: DocumentChange in value!!.documentChanges) {
                    if (dc.type == DocumentChange.Type.ADDED) {
                        val datas = dc.document.toObject(DataAnak::class.java)
                        dataAnak.add(datas)
                    }
                }
                adapter.notifyDataSetChanged()
            }
    }

    //    Bikin Random String
    private fun getRandomString(): String {
        val allowedChars = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return (1..20)
            .map { allowedChars.random() }
            .joinToString("")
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

    override fun onBackPressed() {
        //        Do Nothing
    }
}