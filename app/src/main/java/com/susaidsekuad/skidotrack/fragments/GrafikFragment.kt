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
import androidx.core.view.isVisible
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.components.YAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.activities.GrafikHistoriActivity
import com.susaidsekuad.skidotrack.databinding.DialogDataAnakBinding
import com.susaidsekuad.skidotrack.databinding.DialogGrafikBinding
import com.susaidsekuad.skidotrack.databinding.FragmentGrafikBinding
import com.susaidsekuad.skidotrack.functions.calculateAge
import com.susaidsekuad.skidotrack.functions.calculateBMIMU
import com.susaidsekuad.skidotrack.functions.calculateBPT
import com.susaidsekuad.skidotrack.functions.calculateBPU
import com.susaidsekuad.skidotrack.functions.calculateTPU
import com.susaidsekuad.skidotrack.functions.rangeBPT
import com.susaidsekuad.skidotrack.functions.rangeBPU
import com.susaidsekuad.skidotrack.functions.rangeIMTPU
import com.susaidsekuad.skidotrack.functions.rangeTPU
import com.susaidsekuad.skidotrack.functions.totalMonths
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class GrafikFragment : Fragment() {
    private lateinit var binding: FragmentGrafikBinding

    private lateinit var pUri: Uri
    private var value = false
    private var rbItem: String? = null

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
                if (totalMonths(it.data?.get("tanggalLahir").toString()) > 60) {
                    binding.fab.visibility = View.GONE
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
                LocalDate.now()
                    .format(
                        DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    )
                    .toString()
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
                    if (totalMonths(it.data?.get("tanggalLahir").toString()) > 24) {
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
                                val umur = calculateAge(tanggalLahir)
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
            .collection("DataMingguan").get().addOnSuccessListener {
                if (!it.isEmpty) {
                    val entriesTMU = ArrayList<Entry>()
                    val entriesBBMU = ArrayList<Entry>()
                    val entriesBBMT = ArrayList<Entry>()
                    val entriesIMTMU = ArrayList<Entry>()

                    for (i in 0..<it.size()) {
                        val valueTMU = calculateTPU(
                            it.documents[i]["tinggiBadan"].toString().toFloat(),
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString(),
                            it.documents[i]["jenisUkur"].toString()
                        )
                        val valueBBMU = calculateBPU(
                            it.documents[i]["beratBadan"].toString().toFloat(),
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString()
                        )
                        val valueBBMT = calculateBPT(
                            it.documents[i]["beratBadan"].toString().toFloat(),
                            it.documents[i]["tinggiBadan"].toString().toFloat(),
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString()
                        )
                        val valueIMTMU = calculateBMIMU(
                            it.documents[i]["beratBadan"].toString().toFloat(),
                            it.documents[i]["tinggiBadan"].toString().toFloat(),
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString(),
                            it.documents[i]["jenisUkur"].toString()
                        )

                        entriesTMU.add(
                            Entry(
                                i.toFloat(),
                                valueTMU
                            )
                        )

                        entriesBBMU.add(
                            Entry(
                                i.toFloat(),
                                valueBBMU
                            )
                        )

                        entriesBBMT.add(
                            Entry(
                                i.toFloat(),
                                valueBBMT
                            )
                        )

                        entriesIMTMU.add(
                            Entry(
                                i.toFloat(),
                                valueIMTMU
                            )
                        )

                        binding.tvTMU.text = rangeTPU(
                            valueTMU,
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString(),
                            it.documents[i]["jenisUkur"].toString()
                        )

                        binding.tvBBMU.text = rangeBPU(
                            valueBBMU,
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString()
                        )

                        binding.tvBBMT.text = rangeBPT(
                            valueBBMT,
                            it.documents[i]["tinggiBadan"].toString().toFloat(),
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString()
                        )

                        binding.tvIMTMU.text = rangeIMTPU(
                            valueIMTMU,
                            it.documents[i]["tanggalLahir"].toString(),
                            it.documents[i]["jenisKelamin"].toString(),
                        )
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
            binding.chartTMU.axisLeft.gridColor = requireContext().getColor(R.color.darkPink)
            binding.chartTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)
            binding.chartTMU.axisLeft.axisLineWidth = 1f
            binding.chartTMU.axisLeft.axisMinimum = -3f
            binding.chartTMU.axisLeft.axisMaximum = 3f

            binding.chartBBMU.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMU.axisLeft.gridColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMU.axisLeft.axisLineWidth = 1f
            binding.chartBBMU.axisLeft.axisMinimum = -3f
            binding.chartBBMU.axisLeft.axisMaximum = 3f

            binding.chartBBMT.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMT.axisLeft.gridColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMT.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)
            binding.chartBBMT.axisLeft.axisLineWidth = 1f
            binding.chartBBMT.axisLeft.axisMinimum = -3f
            binding.chartBBMT.axisLeft.axisMaximum = 3f

            binding.chartIMTMU.axisLeft.textColor = requireContext().getColor(R.color.darkPink)
            binding.chartIMTMU.axisLeft.gridColor = requireContext().getColor(R.color.darkPink)
            binding.chartIMTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkPink)
            binding.chartIMTMU.axisLeft.axisLineWidth = 1f
            binding.chartIMTMU.axisLeft.axisMinimum = -3f
            binding.chartIMTMU.axisLeft.axisMaximum = 3f
            //        Set Chart Y-Axis
        } else {
            //        Set Chart Y-Axis
            binding.chartTMU.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartTMU.axisLeft.gridColor = requireContext().getColor(R.color.darkBlue)
            binding.chartTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)
            binding.chartTMU.axisLeft.axisLineWidth = 1f
            binding.chartTMU.axisLeft.axisMinimum = -3f
            binding.chartTMU.axisLeft.axisMaximum = 3f

            binding.chartBBMU.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMU.axisLeft.gridColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMU.axisLeft.axisLineWidth = 1f
            binding.chartBBMU.axisLeft.axisMinimum = -3f
            binding.chartBBMU.axisLeft.axisMaximum = 3f

            binding.chartBBMT.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMT.axisLeft.gridColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMT.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)
            binding.chartBBMT.axisLeft.axisLineWidth = 1f
            binding.chartBBMT.axisLeft.axisMinimum = -3f
            binding.chartBBMT.axisLeft.axisMaximum = 3f

            binding.chartIMTMU.axisLeft.textColor = requireContext().getColor(R.color.darkBlue)
            binding.chartIMTMU.axisLeft.gridColor = requireContext().getColor(R.color.darkBlue)
            binding.chartIMTMU.axisLeft.axisLineColor = requireContext().getColor(R.color.darkBlue)
            binding.chartIMTMU.axisLeft.axisLineWidth = 1f
            binding.chartIMTMU.axisLeft.axisMinimum = -3f
            binding.chartIMTMU.axisLeft.axisMaximum = 3f
            //        Set Chart Y-Axis
        }
    }
}