package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.app.ActionBar
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.Window
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.DataAnakAdapter
import com.skidotrack.skidotrack.databinding.ActivityDataAnakBinding
import com.skidotrack.skidotrack.databinding.DialogDataAnakBinding
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import com.skidotrack.skidotrack.datas.DataAnak
import com.skidotrack.skidotrack.functions.capitalizeWord
import com.skidotrack.skidotrack.functions.compareDate
import com.skidotrack.skidotrack.functions.hideKeyboard
import com.skidotrack.skidotrack.functions.totalMonths
import com.skidotrack.skidotrack.functions.totalMonths24
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.toDataAnak
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppNavigator
import com.skidotrack.skidotrack.ui.AppTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class DataAnakActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDataAnakBinding

    private lateinit var dataAnak: ArrayList<DataAnak>
    private lateinit var adapter: DataAnakAdapter

    private var pUri: Uri? = null
    private var jkAnak: String? = null
    private var activeDialogBinding: DialogDataAnakBinding? = null

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDataAnakBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val api = ApiClient.getService(this)
        val session = SessionManager(this)
        val fromHome = intent.getBooleanExtra(EXTRA_FROM_HOME, false)

        if (fromHome) {
            binding.back.visibility = View.GONE
            binding.btnBack.visibility = View.VISIBLE
            binding.btnBack.setOnClickListener { finish() }
        } else {
            binding.btnBack.visibility = View.GONE
            binding.back.visibility = View.VISIBLE
            binding.back.setOnClickListener {
                AppTheme.confirmDialog(
                    context = this,
                    title = "Keluar dari Akun?",
                    message = "Apakah Anda yakin ingin keluar dari akun ini?",
                    positiveLabel = "Keluar"
                ) {
                    session.clear()
                    val intent = Intent(this, MainActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(intent)
                    finish()
                }
            }
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        dataAnak = ArrayList()
        adapter = DataAnakAdapter(this, dataAnak, showDelete = true)
        binding.recyclerView.adapter = adapter
        loadChildren()

        adapter.setOnClickCallback(object : DataAnakAdapter.OnItemClickCallback {
            override fun onItemClicked(data: DataAnak) {
                AppTheme.confirmDialog(
                    context = this@DataAnakActivity,
                    title = "Hapus Profil ${data.namaLengkap}?",
                    message = "Semua data pertumbuhan anak ini juga akan ikut dihapus secara permanen.",
                    positiveLabel = "Hapus"
                ) {
                    lifecycleScope.launch {
                        try {
                            api.deleteChild(data.id)
                            if (session.getSelectedChildId() == data.id) {
                                session.saveSelectedChildId(null)
                            }
                            Toast.makeText(
                                this@DataAnakActivity,
                                "Profil anak berhasil dihapus",
                                Toast.LENGTH_SHORT
                            ).show()
                            loadChildren()
                        } catch (e: Exception) {
                            Log.e("DataAnakActivity", "Failed to delete child", e)
                            Toast.makeText(
                                this@DataAnakActivity,
                                ApiClient.extractErrorMessage(e, "Gagal menghapus data"),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        })

        adapter.setOnCardClickCallback(object : DataAnakAdapter.OnCardClickCallback {
            override fun onCardClicked(data: DataAnak) {
                session.saveSelectedChildId(data.id)
                val intent = AppNavigator.childHomeIntent(
                    context = this@DataAnakActivity,
                    childId = data.id,
                    namaAnak = data.namaLengkap,
                    jkAnak = data.jenisKelamin,
                )
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                startActivity(intent)
                finish()
            }
        })

        binding.fab.setOnClickListener {
            showAddChildDialog(api)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun showAddChildDialog(api: com.skidotrack.skidotrack.network.ApiService) {
        pUri = null
        jkAnak = null

        val view: View = layoutInflater.inflate(R.layout.dialog_data_anak, null)
        val bind: DialogDataAnakBinding = DialogDataAnakBinding.bind(view)
        activeDialogBinding = bind

        val dialog = Dialog(this)
        dialog.create()
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(view)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            ActionBar.LayoutParams.MATCH_PARENT,
            ActionBar.LayoutParams.WRAP_CONTENT
        )
        dialog.setOnDismissListener { activeDialogBinding = null }
        dialog.show()

        bind.back.setOnClickListener { dialog.dismiss() }

        bind.tanggalLahir.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePickerDialog = DatePickerDialog(
                this, { _, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                    val selectedDate = Calendar.getInstance()
                    selectedDate.set(year, monthOfYear, dayOfMonth)
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    bind.tanggalLahir.setText(dateFormat.format(selectedDate.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
        }

        bind.fotoAnak.setOnClickListener {
            picker.launch("image/*")
        }

        bind.lihatFoto.setOnClickListener {
            val selected = pUri
            if (selected == null) {
                Toast.makeText(this, "Foto belum dipilih", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dialogLayout = layoutInflater.inflate(R.layout.dialog_foto, null)
            val lihatFoto = DialogFotoBinding.bind(dialogLayout)
            android.app.AlertDialog.Builder(this).setView(dialogLayout).show()
            lihatFoto.foto.setImageURI(selected)
        }

        bind.radioGroup.setOnCheckedChangeListener { _, checkedId ->
            val radio: RadioButton = dialog.findViewById(checkedId)
            jkAnak = radio.text.toString()
        }

        bind.btnAdd.setOnClickListener {
            hideKeyboard()
            val namaAnak = bind.namaAnak.text.toString().trim().capitalizeWord()
            val tanggalLahir = bind.tanggalLahir.text.toString().trim()
            val beratBadan = bind.bb.text.toString().trim()
            val tinggiBadan = bind.tb.text.toString().trim()
            val gender = jkAnak.orEmpty()

            if (namaAnak.isEmpty() || gender.isEmpty() || tanggalLahir.isEmpty() ||
                beratBadan.isEmpty() || tinggiBadan.isEmpty()
            ) {
                Toast.makeText(this, "Mohon lengkapi nama, jenis kelamin, tanggal lahir, berat, dan tinggi anak", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!namaAnak.all { it.isLetter() || it.isWhitespace() }) {
                Toast.makeText(this, "Nama anak hanya boleh mengandung huruf", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val months = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                totalMonths24(tanggalLahir, this)
            } else {
                totalMonths(tanggalLahir)
            }

            if (months !in 0..60) {
                Toast.makeText(this, "Usia anak harus antara 0 hingga 5 tahun", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!compareDate(tanggalLahir)) {
                Toast.makeText(this, "Tanggal lahir tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            bind.btnAdd.isEnabled = false
            bind.btnAdd.text = "Menyimpan..."

            lifecycleScope.launch {
                try {
                    val photoPart = pUri?.let { uriToImagePart(this@DataAnakActivity, it, "fotoAnak") }
                    api.createChild(
                        namaLengkap = namaAnak.toTextPart(),
                        jenisKelamin = gender.toTextPart(),
                        tanggalLahir = tanggalLahir.toTextPart(),
                        beratBadan = beratBadan.toTextPart(),
                        tinggiBadan = tinggiBadan.toTextPart(),
                        fotoAnak = photoPart
                    )
                    Toast.makeText(
                        this@DataAnakActivity,
                        "Profil $namaAnak berhasil ditambahkan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    dialog.dismiss()
                    loadChildren()
                } catch (e: Exception) {
                    Log.e("DataAnakActivity", "Failed to add child", e)
                    Toast.makeText(
                        this@DataAnakActivity,
                        ApiClient.extractErrorMessage(e, "Gagal menyimpan profil anak"),
                        Toast.LENGTH_SHORT
                    ).show()
                    bind.btnAdd.isEnabled = true
                    bind.btnAdd.text = "Simpan Profil Anak"
                }
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                activeDialogBinding?.lihatFoto?.visibility = View.VISIBLE
                activeDialogBinding?.fotoAnak?.text = "Ganti Foto Anak"
            }
        }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadChildren() {
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyState.visibility = View.GONE
        lifecycleScope.launch {
            try {
                val children = ApiClient.getService(this@DataAnakActivity).listChildren().children
                dataAnak.clear()
                dataAnak.addAll(children.map { it.toDataAnak() })
                adapter.notifyDataSetChanged()
                binding.fab.visibility = if (dataAnak.size >= 5) View.GONE else View.VISIBLE
                binding.emptyState.visibility = if (dataAnak.isEmpty()) View.VISIBLE else View.GONE
                binding.tvSubtitle.visibility = if (dataAnak.isEmpty()) View.GONE else View.VISIBLE
            } catch (e: Exception) {
                Log.e("DataAnakActivity", "Failed to load children", e)
                Toast.makeText(
                    this@DataAnakActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat data anak"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    companion object {
        const val EXTRA_FROM_HOME = "fromHome"
    }
}
