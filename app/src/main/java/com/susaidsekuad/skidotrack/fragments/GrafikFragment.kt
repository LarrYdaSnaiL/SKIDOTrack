package com.susaidsekuad.skidotrack.fragments

import android.app.ActionBar
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.content.res.AppCompatResources
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.activities.GrafikHistoriActivity
import com.susaidsekuad.skidotrack.databinding.DialogGrafikBinding
import com.susaidsekuad.skidotrack.databinding.FragmentGrafikBinding
import com.susaidsekuad.skidotrack.functions.calculateAge
import com.susaidsekuad.skidotrack.functions.calculateAge24
import com.susaidsekuad.skidotrack.functions.calculateBMIMU
import com.susaidsekuad.skidotrack.functions.calculateBPT
import com.susaidsekuad.skidotrack.functions.calculateBPU
import com.susaidsekuad.skidotrack.functions.calculateTPU
import com.susaidsekuad.skidotrack.functions.getValueBBMT
import com.susaidsekuad.skidotrack.functions.getValueBBMU
import com.susaidsekuad.skidotrack.functions.getValueIMTMU
import com.susaidsekuad.skidotrack.functions.getValueTMU
import com.susaidsekuad.skidotrack.functions.totalMonths
import com.susaidsekuad.skidotrack.functions.totalMonths24
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class GrafikFragment : Fragment() {
    private lateinit var binding: FragmentGrafikBinding

    private lateinit var pUri: Uri
    private var value = false
    private var rbItem: String? = null
    private lateinit var list: ArrayList<Int>

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentGrafikBinding.inflate(inflater, container, false)
        theme()

        binding.histori.setOnClickListener {
            activity?.let {
                val intent = Intent(it, GrafikHistoriActivity::class.java)
                intent.putExtra("namaAnak", requireActivity().intent.extras?.getString("namaAnak"))
                intent.putExtra("jkAnak", requireActivity().intent.extras?.getString("jkAnak"))
                it.startActivity(intent)
            }
        }

        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser?.uid.toString())
            .collection("DataAnak")
            .document(requireActivity().intent.extras?.getString("namaAnak").toString())
            .get().addOnSuccessListener {
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                    if (totalMonths24(
                            it.data?.get("tanggalLahir").toString(),
                            requireActivity()
                        ) > 60
                    ) {
                        binding.fab.visibility = View.GONE
                    }
                } else {
                    if (totalMonths(it.data?.get("tanggalLahir").toString()) > 60) {
                        binding.fab.visibility = View.GONE
                    }
                }
            }

        binding.fab.setOnClickListener {
            val view: View = layoutInflater.inflate(R.layout.dialog_grafik, null)
            val bind: DialogGrafikBinding = DialogGrafikBinding.bind(view)
            val dialog = Dialog(requireContext())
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

            if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
                bind.back.setCardBackgroundColor(requireContext().getColor(R.color.darkPink))
                bind.tvDialog.setTextColor(requireContext().getColor(R.color.darkPink))
                bind.tanggal.setBackgroundResource(R.drawable.input_button_cewe)
                bind.beratBadan.setBackgroundResource(R.drawable.input_button_cewe)
                bind.tinggiBadan.setBackgroundResource(R.drawable.input_button_cewe)
                bind.tvUkur.setTextColor(requireContext().getColor(R.color.darkPink))
                bind.rbTelentang.buttonTintList =
                    AppCompatResources.getColorStateList(requireContext(), R.color.darkPink)
                bind.rbTelentang.setTextColor(requireContext().getColor(R.color.darkPink))
                bind.rbBerdiri.buttonTintList =
                    AppCompatResources.getColorStateList(requireContext(), R.color.darkPink)
                bind.rbBerdiri.setTextColor(requireContext().getColor(R.color.darkPink))
                bind.foto.setBackgroundResource(R.drawable.input_box_cewe)
                bind.btnAdd.setBackgroundResource(R.drawable.forum_btn_cewe)
            }

            bind.tanggal.setText(
                SimpleDateFormat(
                    "dd-MM-yyyy",
                    Locale.getDefault()
                ).format(Calendar.getInstance().time)
            )

            bind.back.setOnClickListener {
                dialog.dismiss()
            }

            bind.foto.setOnClickListener {
                picker.launch("image/*")
            }

            Firebase.firestore.collection("Users")
                .document(FirebaseAuth.getInstance().currentUser?.uid.toString())
                .collection("DataAnak")
                .document(requireActivity().intent.extras?.getString("namaAnak").toString())
                .get().addOnSuccessListener {
                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                        if (totalMonths24(
                                it.data?.get("tanggalLahir").toString(),
                                requireActivity()
                            ) > 24
                        ) {
                            bind.tvUkur.visibility = View.GONE
                            bind.rgUkur.visibility = View.GONE
                            rbItem = "Berdiri"
                        } else {
                            bind.rgUkur.setOnCheckedChangeListener(
                                RadioGroup.OnCheckedChangeListener { _, checkedId ->
                                    val radio: RadioButton = dialog.findViewById(checkedId)
                                    rbItem = radio.text.toString()
                                }
                            )
                        }
                    } else {
                        if (totalMonths(it.data?.get("tanggalLahir").toString()) > 24) {
                            bind.tvUkur.visibility = View.GONE
                            bind.rgUkur.visibility = View.GONE
                            rbItem = "Berdiri"
                        } else {
                            bind.rgUkur.setOnCheckedChangeListener(
                                RadioGroup.OnCheckedChangeListener { _, checkedId ->
                                    val radio: RadioButton = dialog.findViewById(checkedId)
                                    rbItem = radio.text.toString()
                                }
                            )
                        }
                    }
                }

            bind.btnAdd.setOnClickListener {
                Firebase.firestore.collection("Users")
                    .document(FirebaseAuth.getInstance().currentUser?.uid.toString())
                    .collection("DataAnak")
                    .document(requireActivity().intent.extras?.getString("namaAnak").toString())
                    .collection("DataMingguan").get().addOnSuccessListener { task ->
                        Firebase.firestore.collection("Users")
                            .document(FirebaseAuth.getInstance().currentUser?.uid.toString())
                            .collection("DataAnak")
                            .document(
                                requireActivity().intent.extras?.getString("namaAnak").toString()
                            )
                            .get().addOnSuccessListener {
                                val jenisKelamin = it.data?.get("jenisKelamin").toString()
                                val tanggalLahir = it.data?.get("tanggalLahir").toString()
                                val umur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                                    calculateAge24(tanggalLahir, requireContext())
                                } else {
                                    calculateAge(tanggalLahir)
                                }
                                val id = task.size()
                                val tanggal = bind.tanggal.text.toString()
                                val berat = bind.beratBadan.text.toString()
                                val tinggi = bind.tinggiBadan.text.toString()

                                if (tanggal.isNotEmpty() && berat.isNotEmpty() && tinggi.isNotEmpty() && value) {
                                    bind.btnAdd.isEnabled = false
                                    val storage = Firebase.storage.reference.child(
                                        "Foto/${FirebaseAuth.getInstance().currentUser?.uid}/Foto Anak/${
                                            requireActivity().intent.extras?.getString(
                                                "namaAnak"
                                            ).toString()
                                        }/Data Anak/$tanggal"
                                    )
                                    storage.putFile(pUri).addOnSuccessListener {
                                        storage.downloadUrl.addOnSuccessListener { task ->
                                            val data = hashMapOf(
                                                "id" to id,
                                                "tanggal" to tanggal,
                                                "beratBadan" to berat,
                                                "tinggiBadan" to tinggi,
                                                "fotoAnak" to task,
                                                "jenisKelamin" to jenisKelamin,
                                                "tanggalLahir" to tanggalLahir,
                                                "jenisUkur" to rbItem,
                                                "umur" to "${umur[0]} Tahun ${umur[1]} Bulan ${umur[2]} Hari"
                                            )

                                            Firebase.firestore.collection("Users")
                                                .document(FirebaseAuth.getInstance().currentUser?.uid.toString())
                                                .collection("DataAnak").document(
                                                    requireActivity().intent.extras?.getString("namaAnak")
                                                        .toString()
                                                ).collection("DataMingguan").document(tanggal)
                                                .set(data)
                                                .addOnCompleteListener {
                                                    Toast.makeText(
                                                        context,
                                                        "Data Berhasil Diinput!",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                    activity?.let { act ->
                                                        act.finish()
                                                        act.startActivity(act.intent)
                                                    }
                                                    dialog.dismiss()
                                                }
                                        }
                                    }
                                }
                            }
                    }
            }
        }

        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser?.uid.toString())
            .collection("DataAnak")
            .document(requireActivity().intent.extras?.getString("namaAnak").toString())
            .collection("DataMingguan")
            .orderBy("id")
            .get().addOnSuccessListener { docs ->
                if (!docs.isEmpty) {
                    val entriesTMU = ArrayList<Entry>()
                    val entriesBBMU = ArrayList<Entry>()
                    val entriesBBMT = ArrayList<Entry>()
                    val entriesIMTMU = ArrayList<Entry>()

                    for ((index, dc) in docs.withIndex()) {
                        val valueTMU = calculateTPU(
                            dc["tinggiBadan"].toString().toFloat(),
                            dc["tanggalLahir"].toString(),
                            dc["tanggal"].toString(),
                            dc["jenisKelamin"].toString(),
                            dc["jenisUkur"].toString(),
                            requireActivity()
                        )
                        val valueBBMU = calculateBPU(
                            dc["beratBadan"].toString().toFloat(),
                            dc["tanggalLahir"].toString(),
                            dc["tanggal"].toString(),
                            dc["jenisKelamin"].toString(),
                            requireActivity()
                        )
                        val valueBBMT = calculateBPT(
                            dc["beratBadan"].toString().toFloat(),
                            dc["tinggiBadan"].toString().toFloat(),
                            dc["tanggalLahir"].toString(),
                            dc["tanggal"].toString(),
                            dc["jenisKelamin"].toString(),
                            requireActivity()
                        )
                        val valueIMTMU = calculateBMIMU(
                            dc["beratBadan"].toString().toFloat(),
                            dc["tinggiBadan"].toString().toFloat(),
                            dc["tanggalLahir"].toString(),
                            dc["tanggal"].toString(),
                            dc["jenisKelamin"].toString(),
                            dc["jenisUkur"].toString(),
                            requireActivity()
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

                        binding.statusTMU.text = getValueTMU(valueTMU)
                        binding.statusBBMU.text = getValueBBMU(valueBBMU)
                        binding.statusBBMT.text = getValueBBMT(valueBBMT)
                        binding.statusIMTMU.text = getValueIMTMU(valueIMTMU)

                        Log.d("tvTMU", valueTMU.toString())
                        Log.d("tvBBMU", valueBBMU.toString())
                        Log.d("tvBBMT", valueBBMT.toString())
                        Log.d("tvIMTMU", valueIMTMU.toString())
                    }

                    val datasetTMU = LineDataSet(entriesTMU, "Tinggi Badan menurut Umur")
                    val datasetBBMU = LineDataSet(entriesBBMU, "Berat Badan menurut Umur")
                    val datasetBBMT = LineDataSet(entriesBBMT, "Berat Badan menurut Tinggi Badan")
                    val datasetIMTMU = LineDataSet(entriesIMTMU, "Indeks Massa Tubuh menurut Umur")

                    val lineDataTMU = LineData(datasetTMU)
                    val lineDataBBMU = LineData(datasetBBMU)
                    val lineDataBBMT = LineData(datasetBBMT)
                    val lineDataIMTMU = LineData(datasetIMTMU)

                    if (requireActivity().intent.extras?.getString("jkAnak") == "Laki-Laki") {
                        datasetTMU.color = requireContext().getColor(R.color.darkBlue)
                        datasetBBMU.color = requireContext().getColor(R.color.darkBlue)
                        datasetBBMT.color = requireContext().getColor(R.color.darkBlue)
                        datasetIMTMU.color = requireContext().getColor(R.color.darkBlue)

                        datasetTMU.valueTextColor = requireContext().getColor(R.color.lightBlue)
                        datasetBBMU.valueTextColor = requireContext().getColor(R.color.lightBlue)
                        datasetBBMT.valueTextColor = requireContext().getColor(R.color.lightBlue)
                        datasetIMTMU.valueTextColor = requireContext().getColor(R.color.lightBlue)

                        lineDataTMU.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                        lineDataBBMU.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                        lineDataBBMT.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                        lineDataIMTMU.setValueTextColor(requireContext().getColor(R.color.darkBlue))

                        lineDataTMU.setValueTextSize(12f)
                        lineDataBBMU.setValueTextSize(12f)
                        lineDataBBMT.setValueTextSize(12f)
                        lineDataIMTMU.setValueTextSize(12f)

                        lineDataTMU.setDrawValues(false)
                        lineDataBBMU.setDrawValues(false)
                        lineDataBBMT.setDrawValues(false)
                        lineDataIMTMU.setDrawValues(false)

                        lineDataTMU.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                        lineDataBBMU.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                        lineDataBBMT.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                        lineDataIMTMU.setValueTextColor(requireContext().getColor(R.color.darkBlue))
                    } else {
                        datasetTMU.color = requireContext().getColor(R.color.darkPink)
                        datasetBBMU.color = requireContext().getColor(R.color.darkPink)
                        datasetBBMT.color = requireContext().getColor(R.color.darkPink)
                        datasetIMTMU.color = requireContext().getColor(R.color.darkPink)

                        datasetTMU.valueTextColor = requireContext().getColor(R.color.lightPink)
                        datasetBBMU.valueTextColor = requireContext().getColor(R.color.lightPink)
                        datasetBBMT.valueTextColor = requireContext().getColor(R.color.lightPink)
                        datasetIMTMU.valueTextColor = requireContext().getColor(R.color.lightPink)

                        lineDataTMU.setValueTextColor(requireContext().getColor(R.color.darkPink))
                        lineDataBBMU.setValueTextColor(requireContext().getColor(R.color.darkPink))
                        lineDataBBMT.setValueTextColor(requireContext().getColor(R.color.darkPink))
                        lineDataIMTMU.setValueTextColor(requireContext().getColor(R.color.darkPink))

                        lineDataTMU.setValueTextSize(12f)
                        lineDataBBMU.setValueTextSize(12f)
                        lineDataBBMT.setValueTextSize(12f)
                        lineDataIMTMU.setValueTextSize(12f)

                        lineDataTMU.setDrawValues(false)
                        lineDataBBMU.setDrawValues(false)
                        lineDataBBMT.setDrawValues(false)
                        lineDataIMTMU.setDrawValues(false)

                        lineDataTMU.setValueTextColor(requireContext().getColor(R.color.darkPink))
                        lineDataBBMU.setValueTextColor(requireContext().getColor(R.color.darkPink))
                        lineDataBBMT.setValueTextColor(requireContext().getColor(R.color.darkPink))
                        lineDataIMTMU.setValueTextColor(requireContext().getColor(R.color.darkPink))
                    }

                    //        Disable All Zoom
                    binding.chartTMU.isDoubleTapToZoomEnabled = false
                    binding.chartBBMU.isDoubleTapToZoomEnabled = false
                    binding.chartBBMT.isDoubleTapToZoomEnabled = false
                    binding.chartIMTMU.isDoubleTapToZoomEnabled = false
                    //        Disable All Zoom

                    //        Disable All Descriptions
                    binding.chartTMU.description.isEnabled = false
                    binding.chartBBMU.description.isEnabled = false
                    binding.chartBBMT.description.isEnabled = false
                    binding.chartIMTMU.description.isEnabled = false
                    //        Disable All Descriptions

                    //        Disable All X-Axis
                    binding.chartTMU.xAxis.isEnabled = false
                    binding.chartBBMU.xAxis.isEnabled = false
                    binding.chartBBMT.xAxis.isEnabled = false
                    binding.chartIMTMU.xAxis.isEnabled = false
                    //        Disable All X-Axis

                    //        Disable All Right-Axis
                    binding.chartTMU.axisRight.isEnabled = false
                    binding.chartBBMU.axisRight.isEnabled = false
                    binding.chartBBMT.axisRight.isEnabled = false
                    binding.chartIMTMU.axisRight.isEnabled = false
                    //        Disable All Right-Axis

                    //        Set Y-Grid line to White
                    binding.chartTMU.axisLeft.gridColor = requireContext().getColor(R.color.white)
                    binding.chartBBMU.axisLeft.gridColor = requireContext().getColor(R.color.white)
                    binding.chartBBMT.axisLeft.gridColor = requireContext().getColor(R.color.white)
                    binding.chartIMTMU.axisLeft.gridColor = requireContext().getColor(R.color.white)
                    //        Set Y-Grid Gridline to White

                    //        Set Y-Axis Minimum and Maximum
                    binding.chartTMU.axisLeft.textSize = 12f
                    binding.chartTMU.axisLeft.axisLineWidth = 2f
                    binding.chartTMU.axisLeft.axisMinimum = -10f
                    binding.chartTMU.axisLeft.axisMaximum = 10f

                    binding.chartBBMU.axisLeft.textSize = 12f
                    binding.chartBBMU.axisLeft.axisLineWidth = 2f
                    binding.chartBBMU.axisLeft.axisMinimum = -10f
                    binding.chartBBMU.axisLeft.axisMaximum = 10f

                    binding.chartBBMT.axisLeft.textSize = 12f
                    binding.chartBBMT.axisLeft.axisLineWidth = 2f
                    binding.chartBBMT.axisLeft.axisMinimum = -10f
                    binding.chartBBMT.axisLeft.axisMaximum = 10f

                    binding.chartIMTMU.axisLeft.textSize = 12f
                    binding.chartIMTMU.axisLeft.axisLineWidth = 2f
                    binding.chartIMTMU.axisLeft.axisMinimum = -10f
                    binding.chartIMTMU.axisLeft.axisMaximum = 10f
                    //        Set Y-Axis Minimum and Maximum

                    //        Set Data on Chart
                    binding.chartTMU.data = lineDataTMU
                    binding.chartBBMU.data = lineDataBBMU
                    binding.chartBBMT.data = lineDataBBMT
                    binding.chartIMTMU.data = lineDataIMTMU
                    //        Set Data on Chart

                    binding.chartTMU.invalidate()
                    binding.chartBBMU.invalidate()
                    binding.chartBBMT.invalidate()
                    binding.chartIMTMU.invalidate()

                    binding.infoTMU.setOnClickListener {

                    }

                    binding.infoBBMU.setOnClickListener {

                    }

                    binding.infoBBMT.setOnClickListener {

                    }

                    binding.infoIMTMU.setOnClickListener {

                    }
                }
            }
        return binding.root
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                value = true
            }
        }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.main.background =
                AppCompatResources.getDrawable(requireContext(), R.color.bgCewe)

            binding.fab.backgroundTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)

            binding.histori.backgroundTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)

            binding.llTMU.setBackgroundResource(R.drawable.grafik_bg_cewe)
            binding.llBBMU.setBackgroundResource(R.drawable.grafik_bg_cewe)
            binding.llBBMT.setBackgroundResource(R.drawable.grafik_bg_cewe)
            binding.llIMTMU.setBackgroundResource(R.drawable.grafik_bg_cewe)

            binding.tvTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.tvBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.tvBBMT.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.tvIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)

            binding.statusTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusBBMT.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)

            binding.infoTMU.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
            binding.infoBBMU.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
            binding.infoBBMT.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
            binding.infoIMTMU.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)

            //        Set Chart Y-Axis
            binding.chartTMU.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)

            binding.chartBBMU.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)

            binding.chartBBMT.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMT.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)

            binding.chartIMTMU.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartIMTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)
            //        Set Chart Y-Axis
        } else {
            //        Set Chart Y-Axis
            binding.chartTMU.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)

            binding.chartBBMU.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)

            binding.chartBBMT.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMT.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)

            binding.chartIMTMU.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartIMTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)
            //        Set Chart Y-Axis
        }
    }
}