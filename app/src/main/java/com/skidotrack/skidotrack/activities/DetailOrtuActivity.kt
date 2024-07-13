package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.app.ActionBar
import android.app.Dialog
import android.content.ContentValues.TAG
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.Window
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.firebase.Firebase
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.DataAnakAdapter
import com.skidotrack.skidotrack.adapters.HistoriAdapter
import com.skidotrack.skidotrack.databinding.ActivityDetailOrtuBinding
import com.skidotrack.skidotrack.databinding.DialogGrafikAdminBinding
import com.skidotrack.skidotrack.databinding.DialogHistoriBinding
import com.skidotrack.skidotrack.databinding.DialogInfoGrafikBinding
import com.skidotrack.skidotrack.datas.DataAnak
import com.skidotrack.skidotrack.datas.Histori
import com.skidotrack.skidotrack.functions.calculateAge
import com.skidotrack.skidotrack.functions.calculateAge24
import com.skidotrack.skidotrack.functions.calculateBBPT
import com.skidotrack.skidotrack.functions.calculateBMIPA
import com.skidotrack.skidotrack.functions.calculateBPA
import com.skidotrack.skidotrack.functions.calculateTPA
import com.skidotrack.skidotrack.functions.getValueBBMT
import com.skidotrack.skidotrack.functions.getValueBBMU
import com.skidotrack.skidotrack.functions.getValueIMTMU
import com.skidotrack.skidotrack.functions.getValueTMU

class DetailOrtuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailOrtuBinding

    private var db = Firebase.firestore

    private lateinit var list: ArrayList<DataAnak>
    private lateinit var adapter: DataAnakAdapter

    private lateinit var dataHistori: ArrayList<Histori>
    private lateinit var adapterHistori: HistoriAdapter

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Boy)
        super.onCreate(savedInstanceState)
        binding = ActivityDetailOrtuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.back.setOnClickListener {
            finish()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        list = ArrayList()
        adapter = DataAnakAdapter(this, list)
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        adapter.setOnCardClickCallback(object : DataAnakAdapter.OnCardClickCallback {
            @SuppressLint("NotifyDataSetChanged")
            override fun onCardClicked(data: DataAnak) {
                val view: View = layoutInflater.inflate(R.layout.dialog_grafik_admin, null)
                val bind: DialogGrafikAdminBinding = DialogGrafikAdminBinding.bind(view)
                val dialog = Dialog(this@DetailOrtuActivity)
                dialog.create()
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
                dialog.setCancelable(false)
                dialog.setContentView(view)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                dialog.window?.setLayout(
                    ActionBar.LayoutParams.MATCH_PARENT,
                    ActionBar.LayoutParams.MATCH_PARENT
                )
                dialog.show()

                val tanggalLahir = data.tanggalLahir.toString()
                val umur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                    calculateAge24(tanggalLahir, this@DetailOrtuActivity)
                } else {
                    calculateAge(tanggalLahir)
                }

                bind.histori.setOnClickListener {
                    val viewH: View = layoutInflater.inflate(R.layout.dialog_histori, null)
                    val bindH: DialogHistoriBinding = DialogHistoriBinding.bind(viewH)
                    val dialogH = Dialog(this@DetailOrtuActivity)
                    dialogH.create()
                    dialogH.requestWindowFeature(Window.FEATURE_NO_TITLE)
                    dialogH.setCancelable(false)
                    dialogH.setContentView(viewH)
                    dialogH.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                    dialogH.window?.setLayout(
                        ActionBar.LayoutParams.MATCH_PARENT,
                        ActionBar.LayoutParams.MATCH_PARENT
                    )
                    dialogH.show()

                    bindH.back.setOnClickListener {
                        dialogH.dismiss()
                    }

                    bindH.recyclerView.layoutManager = LinearLayoutManager(this@DetailOrtuActivity)
                    bindH.recyclerView.setHasFixedSize(true)
                    dataHistori = ArrayList()
                    adapterHistori = HistoriAdapter(
                        this@DetailOrtuActivity,
                        dataHistori,
                        data.jenisKelamin.toString()
                    )
                    bindH.recyclerView.adapter = adapterHistori

                    db.collection("Users")
                        .document(intent.getStringExtra("docId").toString())
                        .collection("DataAnak")
                        .document(data.namaLengkap.toString())
                        .collection("DataMingguan")
                        .orderBy("id", Query.Direction.DESCENDING)
                        .addSnapshotListener { value, _ ->
                            for (dc: DocumentChange in value!!.documentChanges) {
                                if (dc.type == DocumentChange.Type.ADDED) {
                                    val datas = dc.document.toObject(Histori::class.java)
                                    dataHistori.add(datas)
                                }
                            }
                            adapterHistori.notifyDataSetChanged()
                        }

                    if (data.jenisKelamin.toString() != "Laki-Laki") {
                        bindH.back.setCardBackgroundColor(getColor(R.color.darkPink))
                        bindH.tvDialog.setTextColor(getColor(R.color.darkPink))
                        bindH.main.setBackgroundColor(getColor(R.color.bgCewe))
                    }
                }

                bind.tvDialog.text = data.namaLengkap
                bind.tvUmur.text =
                    umur[0].toString() + " Tahun   |   " + umur[1].toString() + " Bulan   |   " + umur[2].toString() + " Hari"

                bind.back.setOnClickListener {
                    dialog.dismiss()
                }

                Firebase.firestore.collection("Users")
                    .document(intent.getStringExtra("docId").toString())
                    .collection("DataAnak")
                    .document(data.namaLengkap.toString())
                    .collection("DataMingguan")
                    .orderBy("id")
                    .get().addOnSuccessListener { docs ->
                        if (!docs.isEmpty) {
                            val entriesTMU = ArrayList<Entry>()
                            val entriesBBMU = ArrayList<Entry>()
                            val entriesBBMT = ArrayList<Entry>()
                            val entriesIMTMU = ArrayList<Entry>()

                            for ((index, dc) in docs.withIndex()) {
                                val valueTMU = calculateTPA(
                                    dc["tinggiBadan"].toString().toFloat(),
                                    dc["tanggalLahir"].toString(),
                                    dc["tanggal"].toString(),
                                    dc["jenisKelamin"].toString(),
                                    this@DetailOrtuActivity
                                )
                                val valueBBMU = calculateBPA(
                                    dc["beratBadan"].toString().toFloat(),
                                    dc["tanggalLahir"].toString(),
                                    dc["tanggal"].toString(),
                                    dc["jenisKelamin"].toString(),
                                    this@DetailOrtuActivity
                                )
                                val valueBBMT = calculateBBPT(
                                    dc["tinggiBadan"].toString().toFloat(),
                                    dc["beratBadan"].toString().toFloat(),
                                    dc["tanggalLahir"].toString(),
                                    dc["tanggal"].toString(),
                                    dc["jenisKelamin"].toString(),
                                    this@DetailOrtuActivity
                                )
                                val valueIMTMU = calculateBMIPA(
                                    dc["tinggiBadan"].toString().toFloat(),
                                    dc["beratBadan"].toString().toFloat(),
                                    dc["tanggalLahir"].toString(),
                                    dc["tanggal"].toString(),
                                    dc["jenisKelamin"].toString(),
                                    this@DetailOrtuActivity
                                )

                                entriesTMU.add(
                                    Entry(
                                        index.toFloat(),
                                        valueTMU
                                    )
                                )

                                entriesBBMU.add(
                                    Entry(
                                        index.toFloat(),
                                        valueBBMU
                                    )
                                )

                                entriesBBMT.add(
                                    Entry(
                                        index.toFloat(),
                                        valueBBMT
                                    )
                                )

                                entriesIMTMU.add(
                                    Entry(
                                        index.toFloat(),
                                        valueIMTMU
                                    )
                                )

                                bind.statusTMU.text = getValueTMU(valueTMU)
                                bind.statusBBMU.text = getValueBBMU(valueBBMU)
                                bind.statusBBMT.text = getValueBBMT(valueBBMT)
                                bind.statusIMTMU.text = getValueIMTMU(valueIMTMU)
                            }

                            val datasetTMU = LineDataSet(entriesTMU, "Tinggi Badan menurut Umur")
                            val datasetBBMU = LineDataSet(entriesBBMU, "Berat Badan menurut Umur")
                            val datasetBBMT =
                                LineDataSet(entriesBBMT, "Berat Badan menurut Tinggi Badan")
                            val datasetIMTMU =
                                LineDataSet(entriesIMTMU, "Indeks Massa Tubuh menurut Umur")

                            val lineDataTMU = LineData(datasetTMU)
                            val lineDataBBMU = LineData(datasetBBMU)
                            val lineDataBBMT = LineData(datasetBBMT)
                            val lineDataIMTMU = LineData(datasetIMTMU)

                            if (data.jenisKelamin.toString() == "Laki-Laki") {
                                datasetTMU.color = getColor(R.color.darkBlue)
                                datasetBBMU.color = getColor(R.color.darkBlue)
                                datasetBBMT.color = getColor(R.color.darkBlue)
                                datasetIMTMU.color = getColor(R.color.darkBlue)

                                datasetTMU.valueTextColor = getColor(R.color.lightBlue)
                                datasetBBMU.valueTextColor = getColor(R.color.lightBlue)
                                datasetBBMT.valueTextColor = getColor(R.color.lightBlue)
                                datasetIMTMU.valueTextColor = getColor(R.color.lightBlue)

                                lineDataTMU.setValueTextColor(getColor(R.color.darkBlue))
                                lineDataBBMU.setValueTextColor(getColor(R.color.darkBlue))
                                lineDataBBMT.setValueTextColor(getColor(R.color.darkBlue))
                                lineDataIMTMU.setValueTextColor(getColor(R.color.darkBlue))

                                lineDataTMU.setValueTextSize(12f)
                                lineDataBBMU.setValueTextSize(12f)
                                lineDataBBMT.setValueTextSize(12f)
                                lineDataIMTMU.setValueTextSize(12f)

                                lineDataTMU.setDrawValues(false)
                                lineDataBBMU.setDrawValues(false)
                                lineDataBBMT.setDrawValues(false)
                                lineDataIMTMU.setDrawValues(false)

                                lineDataTMU.setValueTextColor(getColor(R.color.darkBlue))
                                lineDataBBMU.setValueTextColor(getColor(R.color.darkBlue))
                                lineDataBBMT.setValueTextColor(getColor(R.color.darkBlue))
                                lineDataIMTMU.setValueTextColor(getColor(R.color.darkBlue))
                            } else {
                                bind.back.setCardBackgroundColor(getColor(R.color.darkPink))
                                bind.tvDialog.setTextColor(getColor(R.color.darkPink))
                                bind.tvUmur.setTextColor(getColor(R.color.darkPink))
                                bind.main.setBackgroundColor(getColor(R.color.bgCewe))
                                bind.histori.backgroundTintList =
                                    AppCompatResources.getColorStateList(
                                        this@DetailOrtuActivity,
                                        R.color.lightPink
                                    )

                                datasetTMU.color = getColor(R.color.darkPink)
                                datasetBBMU.color = getColor(R.color.darkPink)
                                datasetBBMT.color = getColor(R.color.darkPink)
                                datasetIMTMU.color = getColor(R.color.darkPink)

                                datasetTMU.valueTextColor = getColor(R.color.lightPink)
                                datasetBBMU.valueTextColor = getColor(R.color.lightPink)
                                datasetBBMT.valueTextColor = getColor(R.color.lightPink)
                                datasetIMTMU.valueTextColor = getColor(R.color.lightPink)

                                lineDataTMU.setValueTextColor(getColor(R.color.darkPink))
                                lineDataBBMU.setValueTextColor(getColor(R.color.darkPink))
                                lineDataBBMT.setValueTextColor(getColor(R.color.darkPink))
                                lineDataIMTMU.setValueTextColor(getColor(R.color.darkPink))

                                lineDataTMU.setValueTextSize(12f)
                                lineDataBBMU.setValueTextSize(12f)
                                lineDataBBMT.setValueTextSize(12f)
                                lineDataIMTMU.setValueTextSize(12f)

                                lineDataTMU.setDrawValues(false)
                                lineDataBBMU.setDrawValues(false)
                                lineDataBBMT.setDrawValues(false)
                                lineDataIMTMU.setDrawValues(false)

                                lineDataTMU.setValueTextColor(getColor(R.color.darkPink))
                                lineDataBBMU.setValueTextColor(getColor(R.color.darkPink))
                                lineDataBBMT.setValueTextColor(getColor(R.color.darkPink))
                                lineDataIMTMU.setValueTextColor(getColor(R.color.darkPink))

                                bind.llTMU.setBackgroundResource(R.drawable.grafik_bg_cewe)
                                bind.llBBMU.setBackgroundResource(R.drawable.grafik_bg_cewe)
                                bind.llBBMT.setBackgroundResource(R.drawable.grafik_bg_cewe)
                                bind.llIMTMU.setBackgroundResource(R.drawable.grafik_bg_cewe)

                                bind.tvTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
                                bind.tvBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
                                bind.tvBBMT.setBackgroundResource(R.drawable.grafik_tv_cewe)
                                bind.tvIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)

                                bind.statusTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
                                bind.statusBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
                                bind.statusBBMT.setBackgroundResource(R.drawable.grafik_tv_cewe)
                                bind.statusIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)

                                bind.infoTMU.imageTintList =
                                    AppCompatResources.getColorStateList(
                                        this@DetailOrtuActivity,
                                        R.color.lightPink
                                    )
                                bind.infoBBMU.imageTintList =
                                    AppCompatResources.getColorStateList(
                                        this@DetailOrtuActivity,
                                        R.color.lightPink
                                    )
                                bind.infoBBMT.imageTintList =
                                    AppCompatResources.getColorStateList(
                                        this@DetailOrtuActivity,
                                        R.color.lightPink
                                    )
                                bind.infoIMTMU.imageTintList =
                                    AppCompatResources.getColorStateList(
                                        this@DetailOrtuActivity,
                                        R.color.lightPink
                                    )

                                bind.chartTMU.axisLeft.textColor = getColor(R.color.darkPink)
                                bind.chartTMU.axisLeft.axisLineColor =
                                    getColor(R.color.darkPink)

                                bind.chartBBMU.axisLeft.textColor = getColor(R.color.darkPink)
                                bind.chartBBMU.axisLeft.axisLineColor =
                                    getColor(R.color.darkPink)

                                bind.chartBBMT.axisLeft.textColor = getColor(R.color.darkPink)
                                bind.chartBBMT.axisLeft.axisLineColor =
                                    getColor(R.color.darkPink)

                                bind.chartIMTMU.axisLeft.textColor = getColor(R.color.darkPink)
                                bind.chartIMTMU.axisLeft.axisLineColor =
                                    getColor(R.color.darkPink)
                            }

                            //        Disable All Zoom
                            bind.chartTMU.isDoubleTapToZoomEnabled = false
                            bind.chartBBMU.isDoubleTapToZoomEnabled = false
                            bind.chartBBMT.isDoubleTapToZoomEnabled = false
                            bind.chartIMTMU.isDoubleTapToZoomEnabled = false
                            //        Disable All Zoom

                            //        Disable All Descriptions
                            bind.chartTMU.description.isEnabled = false
                            bind.chartBBMU.description.isEnabled = false
                            bind.chartBBMT.description.isEnabled = false
                            bind.chartIMTMU.description.isEnabled = false
                            //        Disable All Descriptions

                            //        Disable All X-Axis
                            bind.chartTMU.xAxis.isEnabled = false
                            bind.chartBBMU.xAxis.isEnabled = false
                            bind.chartBBMT.xAxis.isEnabled = false
                            bind.chartIMTMU.xAxis.isEnabled = false
                            //        Disable All X-Axis

                            //        Disable All Right-Axis
                            bind.chartTMU.axisRight.isEnabled = false
                            bind.chartBBMU.axisRight.isEnabled = false
                            bind.chartBBMT.axisRight.isEnabled = false
                            bind.chartIMTMU.axisRight.isEnabled = false
                            //        Disable All Right-Axis

                            //        Set Y-Grid line to White
                            bind.chartTMU.axisLeft.gridColor = getColor(R.color.white)
                            bind.chartBBMU.axisLeft.gridColor = getColor(R.color.white)
                            bind.chartBBMT.axisLeft.gridColor = getColor(R.color.white)
                            bind.chartIMTMU.axisLeft.gridColor = getColor(R.color.white)
                            //        Set Y-Grid Gridline to White

                            //        Set Y-Axis Minimum and Maximum
                            bind.chartTMU.axisLeft.textSize = 12f
                            bind.chartTMU.axisLeft.axisLineWidth = 2f
                            bind.chartTMU.axisLeft.axisMinimum = -10f
                            bind.chartTMU.axisLeft.axisMaximum = 10f

                            bind.chartBBMU.axisLeft.textSize = 12f
                            bind.chartBBMU.axisLeft.axisLineWidth = 2f
                            bind.chartBBMU.axisLeft.axisMinimum = -10f
                            bind.chartBBMU.axisLeft.axisMaximum = 10f

                            bind.chartBBMT.axisLeft.textSize = 12f
                            bind.chartBBMT.axisLeft.axisLineWidth = 2f
                            bind.chartBBMT.axisLeft.axisMinimum = -10f
                            bind.chartBBMT.axisLeft.axisMaximum = 10f

                            bind.chartIMTMU.axisLeft.textSize = 12f
                            bind.chartIMTMU.axisLeft.axisLineWidth = 2f
                            bind.chartIMTMU.axisLeft.axisMinimum = -10f
                            bind.chartIMTMU.axisLeft.axisMaximum = 10f
                            //        Set Y-Axis Minimum and Maximum

                            //        Set Data on Chart
                            bind.chartTMU.data = lineDataTMU
                            bind.chartBBMU.data = lineDataBBMU
                            bind.chartBBMT.data = lineDataBBMT
                            bind.chartIMTMU.data = lineDataIMTMU
                            //        Set Data on Chart

                            bind.chartTMU.invalidate()
                            bind.chartBBMU.invalidate()
                            bind.chartBBMT.invalidate()
                            bind.chartIMTMU.invalidate()

                            @RequiresApi(Build.VERSION_CODES.O)
                            fun handleInfoClick(view: View) {
                                val viewInfo: View =
                                    layoutInflater.inflate(R.layout.dialog_info_grafik, null)
                                val bindInfo: DialogInfoGrafikBinding =
                                    DialogInfoGrafikBinding.bind(viewInfo)
                                val dialogInfo = Dialog(this@DetailOrtuActivity)
                                dialogInfo.create()
                                dialogInfo.requestWindowFeature(Window.FEATURE_NO_TITLE)
                                dialogInfo.setCancelable(false)
                                dialogInfo.setContentView(viewInfo)
                                dialogInfo.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                                dialogInfo.window?.setLayout(
                                    ActionBar.LayoutParams.MATCH_PARENT,
                                    ActionBar.LayoutParams.WRAP_CONTENT
                                )
                                dialogInfo.show()

                                if (data.jenisKelamin.toString() != "Laki-Laki") {
                                    bindInfo.tvStatus.setTextColor(getColor(R.color.darkPink))
                                    bindInfo.tvZScore.setTextColor(getColor(R.color.darkPink))
                                    bindInfo.zScore.setTextColor(getColor(R.color.darkPink))
                                    bindInfo.tvKlasifikasi.setTextColor(getColor(R.color.darkPink))
                                    bindInfo.btnTutup.setBackgroundResource(R.drawable.forum_btn_cewe)
                                }

                                bindInfo.btnTutup.setOnClickListener {
                                    dialogInfo.dismiss()
                                }

                                Firebase.firestore.collection("Users")
                                    .document(intent.getStringExtra("docId").toString())
                                    .collection("DataAnak")
                                    .document(
                                        data.namaLengkap.toString()
                                    )
                                    .collection("DataMingguan")
                                    .orderBy("id")
                                    .get().addOnSuccessListener { docs ->
                                        var id = 0
                                        var tb = 0.0f
                                        var bb = 0.0f
                                        for ((index, dc) in docs.withIndex()) {
                                            id = index
                                            tb = dc["tinggiBadan"].toString().toFloat()
                                            bb = dc["beratBadan"].toString().toFloat()
                                        }

                                        when (view.id) {
                                            R.id.infoTMU -> {
                                                bindInfo.tvStatus.text = getValueTMU(
                                                    calculateTPA(
                                                        tb,
                                                        docs.elementAt(id)["tanggalLahir"].toString(),
                                                        docs.elementAt(id)["tanggal"].toString(),
                                                        docs.elementAt(id)["jenisKelamin"].toString(),
                                                        this@DetailOrtuActivity
                                                    )
                                                )

                                                bindInfo.zScore.text = calculateTPA(
                                                    tb,
                                                    docs.elementAt(id)["tanggalLahir"].toString(),
                                                    docs.elementAt(id)["tanggal"].toString(),
                                                    docs.elementAt(id)["jenisKelamin"].toString(),
                                                    this@DetailOrtuActivity
                                                ).toString()

                                                when (bindInfo.tvStatus.text) {
                                                    "Sangat Pendek" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan tinggi badan menurut umur, anak Anda terklasifikasi dalam sangat pendek. Konsultasikan dengan dokter untuk mengetahui penyebab dan penanganan lebih lanjut."

                                                    "Pendek" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan tinggi badan menurut umur, anak Anda terklasifikasi dalam pendek. Pastikan anak mendapatkan asupan gizi yang cukup dan seimbang."

                                                    "Normal" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan tinggi badan menurut umur, anak Anda termasuk dalam kategori tinggi badan normal. Pastikan untuk terus memberikan asupan gizi yang seimbang setiap hari untuk mendukung pertumbuhan dan perkembangan optimal anak."

                                                    "Tinggi" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan tinggi badan menurut umur, anak Anda terklasifikasi dalam tinggi. Pastikan anak tetap mendapatkan gizi seimbang dan melakukan aktivitas fisik yang cukup."
                                                }
                                            }

                                            R.id.infoBBMU -> {
                                                bindInfo.tvStatus.text = getValueBBMU(
                                                    calculateBPA(
                                                        bb,
                                                        docs.elementAt(id)["tanggalLahir"].toString(),
                                                        docs.elementAt(id)["tanggal"].toString(),
                                                        docs.elementAt(id)["jenisKelamin"].toString(),
                                                        this@DetailOrtuActivity
                                                    )
                                                )

                                                bindInfo.zScore.text = calculateBPA(
                                                    bb,
                                                    docs.elementAt(id)["tanggalLahir"].toString(),
                                                    docs.elementAt(id)["tanggal"].toString(),
                                                    docs.elementAt(id)["jenisKelamin"].toString(),
                                                    this@DetailOrtuActivity
                                                ).toString()

                                                when (bindInfo.tvStatus.text) {
                                                    "Berat Badan Sangat Kurang" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut umur, anak Anda terklasifikasi dalam berat badan sangat kurang. Segera konsultasikan dengan tenaga medis untuk mendapatkan penanganan lebih lanjut."

                                                    "Berat Badan Kurang" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut umur, anak Anda terklasifikasi dalam berat badan kurang. Perhatikan asupan gizi anak dan konsultasikan dengan ahli gizi."

                                                    "Normal" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut umur, anak Anda tergolong memiliki berat badan yang normal. Pastikan anak tetap mendapatkan gizi yang seimbang setiap hari untuk mempertahankan kesehatan dan pertumbuhan optimal."

                                                    "Berisiko Berat Badan Lebih" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut umur, anak Anda terklasifikasi dalam risiko berat badan lebih. Pantau pola makan dan aktivitas fisik anak secara teratur."
                                                }
                                            }

                                            R.id.infoBBMT -> {
                                                bindInfo.tvStatus.text = getValueBBMT(
                                                    calculateBBPT(
                                                        tb,
                                                        bb,
                                                        docs.elementAt(id)["tanggalLahir"].toString(),
                                                        docs.elementAt(id)["tanggal"].toString(),
                                                        docs.elementAt(id)["jenisKelamin"].toString(),
                                                        this@DetailOrtuActivity
                                                    )
                                                )

                                                bindInfo.zScore.text = calculateBBPT(
                                                    tb,
                                                    bb,
                                                    docs.elementAt(id)["tanggalLahir"].toString(),
                                                    docs.elementAt(id)["tanggal"].toString(),
                                                    docs.elementAt(id)["jenisKelamin"].toString(),
                                                    this@DetailOrtuActivity
                                                ).toString()

                                                when (bindInfo.tvStatus.text) {
                                                    "Gizi Buruk" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut tinggi badan, anak Anda terklasifikasi dalam gizi buruk. Segera konsultasikan dengan tenaga medis untuk mendapatkan penanganan lebih lanjut."

                                                    "Gizi Kurang" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut tinggi badan, anak Anda terklasifikasi dalam gizi kurang. Perhatikan asupan gizi anak dan konsultasikan dengan ahli gizi."

                                                    "Normal" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut tinggi badan, anak Anda masuk dalam kategori gizi baik. Terus berikan asupan gizi yang seimbang setiap hari untuk mendukung kesehatan dan pertumbuhan anak secara optimal."

                                                    "Berisiko Gizi Lebih" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut tinggi badan, anak Anda terklasifikasi dalam berisiko gizi lebih. Pantau pola makan dan aktivitas fisik anak secara teratur."

                                                    "Gizi Lebih" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut tinggi badan, anak Anda terklasifikasi dalam gizi lebih. Kurangi makanan tinggi kalori dan pastikan anak melakukan aktivitas fisik yang cukup."

                                                    "Obesitas" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan berat badan menurut tinggi badan, anak Anda terklasifikasi dalam obesitas. Segera konsultasikan dengan tenaga medis untuk mendapatkan penanganan lebih lanjut."
                                                }
                                            }

                                            R.id.infoIMTMU -> {
                                                bindInfo.tvStatus.text = getValueIMTMU(
                                                    calculateBMIPA(
                                                        tb,
                                                        bb,
                                                        docs.elementAt(id)["tanggalLahir"].toString(),
                                                        docs.elementAt(id)["tanggal"].toString(),
                                                        docs.elementAt(id)["jenisKelamin"].toString(),
                                                        this@DetailOrtuActivity
                                                    )
                                                )

                                                bindInfo.zScore.text = calculateBMIPA(
                                                    tb,
                                                    bb,
                                                    docs.elementAt(id)["tanggalLahir"].toString(),
                                                    docs.elementAt(id)["tanggal"].toString(),
                                                    docs.elementAt(id)["jenisKelamin"].toString(),
                                                    this@DetailOrtuActivity
                                                ).toString()

                                                when (bindInfo.tvStatus.text) {
                                                    "Gizi Buruk" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan IMT menurut umur, anak Anda terklasifikasi dalam gizi buruk. Segera konsultasikan dengan tenaga medis untuk mendapatkan penanganan lebih lanjut."

                                                    "Gizi Kurang" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan IMT menurut umur, anak Anda terklasifikasi dalam gizi kurang. Perhatikan asupan gizi anak dan konsultasikan dengan ahli gizi."

                                                    "Normal" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan IMT menurut umur, anak Anda berada dalam kategori gizi baik. Pastikan anak tetap mendapatkan asupan gizi yang seimbang setiap hari untuk mendukung pertumbuhan dan kesehatannya secara optimal."

                                                    "Berisiko Gizi Lebih" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan IMT menurut umur, anak Anda terklasifikasi dalam berisiko gizi lebih. Pantau pola makan dan aktivitas fisik anak secara teratur."

                                                    "Gizi Lebih" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan IMT menurut umur, anak Anda terklasifikasi dalam gizi lebih. Kurangi makanan tinggi kalori dan pastikan anak melakukan aktivitas fisik yang cukup."

                                                    "Obesitas" -> bindInfo.tvKlasifikasi.text =
                                                        "Berdasarkan perhitungan IMT menurut umur, anak Anda terklasifikasi dalam obesitas. Segera konsultasikan dengan tenaga medis untuk mendapatkan penanganan lebih lanjut."
                                                }
                                            }
                                        }
                                    }
                            }

                            bind.infoTMU.setOnClickListener(::handleInfoClick)
                            bind.infoBBMU.setOnClickListener(::handleInfoClick)
                            bind.infoBBMT.setOnClickListener(::handleInfoClick)
                            bind.infoIMTMU.setOnClickListener(::handleInfoClick)
                        }
                    }
            }
        })
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        db.collection("Users")
            .document(intent.getStringExtra("docId").toString())
            .collection("DataAnak")
            .orderBy("namaLengkap", Query.Direction.ASCENDING)
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Log.w(TAG, "Listen failed.", error)
                    return@addSnapshotListener
                }

                if (value != null) {
                    for (dc in value.documentChanges) {
                        if (dc.type == DocumentChange.Type.ADDED) {
                            val datas = dc.document.toObject(DataAnak::class.java)
                            list.add(datas)
                        }
                    }
                    adapter.notifyDataSetChanged()
                }
            }
    }
}