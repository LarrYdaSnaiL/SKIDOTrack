package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.app.ActionBar
import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.ContentValues.TAG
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
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.DataAnakAdapter
import com.skidotrack.skidotrack.databinding.ActivityDataAnakBinding
import com.skidotrack.skidotrack.databinding.DialogDataAnakBinding
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import com.skidotrack.skidotrack.datas.DataAnak
import com.skidotrack.skidotrack.functions.calculateAge
import com.skidotrack.skidotrack.functions.calculateAge24
import com.skidotrack.skidotrack.functions.compareDate
import com.skidotrack.skidotrack.functions.totalMonths
import com.skidotrack.skidotrack.functions.totalMonths24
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

        binding.back.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, MainActivity::class.java)
            intent.extras?.clear()
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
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
                    val docRef = db.collection("Users")
                        .document(FirebaseAuth.getInstance().currentUser!!.uid)
                        .collection("DataAnak")
                        .document("${data.namaLengkap}")

                    docRef.collection("DataMingguan").get()
                        .addOnSuccessListener {
                            for (document in it.documents) {
                                document.reference.delete()
                            }
                        }

                    docRef.delete().addOnSuccessListener {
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
                intent.putExtra("namaAnak", data.namaLengkap.toString())
                intent.putExtra("jkAnak", data.jenisKelamin.toString())
                startActivity(intent)
                finish()

                Log.d("NamaAnak", data.namaLengkap.toString())
                Log.d("NamaAnak", data.jenisKelamin.toString())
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
                bind.lihatFoto.visibility = View.VISIBLE
            }

            bind.lihatFoto.setOnClickListener {
                if (!value) {
                    Toast.makeText(this, "Foto Belum Dipilih!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val builder = android.app.AlertDialog.Builder(this)
                val inflater = layoutInflater
                val dialogLayout = inflater.inflate(R.layout.dialog_foto, null)
                val lihatFoto = DialogFotoBinding.bind(dialogLayout)
                val dialogFoto = builder.create()
                dialogFoto.setView(dialogLayout)
                dialogFoto.show()

                lihatFoto.foto.setImageURI(pUri)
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
                val beratBadan = bind.bb.text.toString()
                val tinggiBadan = bind.tb.text.toString()

                if (!namaAnak.all { it.isLetter() || it.isWhitespace() }) {
                    Toast.makeText(this, "Nama Anak Hanya Boleh Mengandung Huruf!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (namaAnak.isNotEmpty() && jkAnak!!.isNotEmpty() && tanggalLahir.isNotEmpty() && value) {
                    totalAnak.document(namaAnak).get().addOnSuccessListener {
                        if (!it.exists()) {
                            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                                if (totalMonths24(tanggalLahir, this) in 0..60) {
                                    if (compareDate(tanggalLahir)) {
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
                                                            db.collection("Users")
                                                                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                                                .collection("DataAnak")
                                                                .document(namaAnak)
                                                                .collection("DataMingguan")
                                                                .get()
                                                                .addOnSuccessListener { task ->
                                                                    val tanggal = SimpleDateFormat(
                                                                        "dd-MM-yyyy",
                                                                        Locale.getDefault()
                                                                    ).format(Calendar.getInstance().time)
                                                                    val umur = calculateAge24(
                                                                        tanggalLahir,
                                                                        this
                                                                    )
                                                                    val id = task.size()
                                                                    val dataMingguan = hashMapOf(
                                                                        "id" to id,
                                                                        "beratBadan" to beratBadan,
                                                                        "tinggiBadan" to tinggiBadan,
                                                                        "tanggal" to tanggal,
                                                                        "fotoAnak" to uri,
                                                                        "tanggalLahir" to tanggalLahir,
                                                                        "jenisKelamin" to jkAnak,
                                                                        "jenisUkur" to "Telentang",
                                                                        "umur" to "${umur[0]} Tahun ${umur[1]} Bulan ${umur[2]} Hari"
                                                                    )

                                                                    db.collection("Users")
                                                                        .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                                                        .collection("DataAnak")
                                                                        .document(namaAnak)
                                                                        .collection("DataMingguan")
                                                                        .document(tanggal)
                                                                        .set(dataMingguan)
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
                                                                }
                                                        }
                                                    bind.btnAdd.isEnabled = true
                                                }
                                        }
                                    } else {
                                        Toast.makeText(
                                            this,
                                            "Tanggal Lahir tidak Valid!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                } else {
                                    Toast.makeText(
                                        this,
                                        "Usia Anak Tidak Boleh Lebih Dari 5 Tahun!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            } else {
                                if (totalMonths(tanggalLahir) in 0..60) {
                                    if (compareDate(tanggalLahir)) {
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
                                                            db.collection("Users")
                                                                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                                                .collection("DataAnak")
                                                                .document(namaAnak)
                                                                .collection("DataMingguan")
                                                                .get()
                                                                .addOnSuccessListener { task ->
                                                                    val tanggal = SimpleDateFormat(
                                                                        "dd-MM-yyyy",
                                                                        Locale.getDefault()
                                                                    ).format(Calendar.getInstance().time)
                                                                    val umur =
                                                                        calculateAge(
                                                                            tanggalLahir
                                                                        )
                                                                    val id = task.size()
                                                                    val dataMingguan = hashMapOf(
                                                                        "id" to id,
                                                                        "beratBadan" to beratBadan,
                                                                        "tinggiBadan" to tinggiBadan,
                                                                        "tanggal" to tanggal,
                                                                        "fotoAnak" to uri,
                                                                        "tanggalLahir" to tanggalLahir,
                                                                        "jenisKelamin" to jkAnak,
                                                                        "jenisUkur" to "Telentang",
                                                                        "umur" to "${umur[0]} Tahun ${umur[1]} Bulan ${umur[2]} Hari"
                                                                    )

                                                                    db.collection("Users")
                                                                        .document(FirebaseAuth.getInstance().currentUser!!.uid)
                                                                        .collection("DataAnak")
                                                                        .document(namaAnak)
                                                                        .collection("DataMingguan")
                                                                        .document(tanggal)
                                                                        .set(dataMingguan)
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
                                                                }
                                                        }
                                                    bind.btnAdd.isEnabled = true
                                                }
                                        }
                                    } else {
                                        Toast.makeText(
                                            this,
                                            "Tanggal Lahir tidak Valid!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                } else {
                                    Toast.makeText(
                                        this,
                                        "Usia Anak Tidak Boleh Lebih Dari 5 Tahun!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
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
        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser != null) {
            db.collection("Users").document(currentUser.uid)
                .collection("DataAnak")
                .orderBy("namaLengkap", Query.Direction.ASCENDING)
                .addSnapshotListener { value, error ->
                    if (error != null) {
                        Log.w(TAG, "Listen failed.", error)
                        return@addSnapshotListener
                    }

                    if (value != null) {
                        val newDataList = ArrayList<DataAnak>()
                        for (dc in value.documentChanges) {
                            if (dc.type == DocumentChange.Type.ADDED) {
                                val datas = dc.document.toObject(DataAnak::class.java)
                                newDataList.add(datas)
                            }
                        }
                        dataAnak.clear()
                        dataAnak.addAll(newDataList)
                        adapter.notifyDataSetChanged()
                    }
                }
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