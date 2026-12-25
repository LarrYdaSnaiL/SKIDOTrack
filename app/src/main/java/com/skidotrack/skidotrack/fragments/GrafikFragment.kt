package com.skidotrack.skidotrack.fragments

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
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.core.widget.TextViewCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.activities.GrafikHistoriActivity
import com.skidotrack.skidotrack.databinding.DialogFotoBinding
import com.skidotrack.skidotrack.databinding.DialogGrafikBinding
import com.skidotrack.skidotrack.databinding.FragmentGrafikBinding
import com.skidotrack.skidotrack.functions.totalMonths
import com.skidotrack.skidotrack.functions.totalMonths24
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toTextPart
import com.skidotrack.skidotrack.network.uriToImagePart
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ChartUtils
import com.skidotrack.skidotrack.ui.GrowthMetric
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class GrafikFragment : Fragment() {
    private lateinit var binding: FragmentGrafikBinding
    private lateinit var palette: ThemePalette

    private var pUri: Uri? = null
    private var activeDialogBinding: DialogGrafikBinding? = null
    private var childBirthMillis: Long? = null
    private var selectedMetric: GrowthMetric = GrowthMetric.TMU

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Locale.setDefault(Locale.US)
        binding = FragmentGrafikBinding.inflate(inflater, container, false)
        palette = AppTheme.resolve(requireActivity().intent)
        applyTheme()

        val childId = requireActivity().intent.getStringExtra("childId").orEmpty()
        val api = ApiClient.getService(requireContext())

        binding.histori.setOnClickListener {
            activity?.let { act ->
                val intent = Intent(act, GrafikHistoriActivity::class.java)
                intent.putExtra("childId", childId)
                intent.putExtra("namaAnak", act.intent.getStringExtra("namaAnak"))
                intent.putExtra("jkAnak", act.intent.getStringExtra("jkAnak"))
                AppTheme.putThemeExtra(intent, palette.mode)
                act.startActivity(intent)
            }
        }

        binding.btnCatatTop.setOnClickListener { showAddGrowthDialog(childId) }

        if (childId.isNotBlank()) {
            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    val child = api.getChild(childId).child
                    childBirthMillis = runCatching {
                        SimpleDateFormat("dd/MM/yyyy", Locale.US).parse(child.tanggalLahir)?.time
                    }.getOrNull()

                    val months = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                        totalMonths24(child.tanggalLahir, requireActivity())
                    } else {
                        totalMonths(child.tanggalLahir)
                    }
                    if (months > 60) {
                        binding.btnCatatTop.visibility = View.GONE
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.e("GrafikFragment", "Failed to load child age check", e)
                }
            }
            loadGrowthCharts(childId)
        }

        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun showAddGrowthDialog(childId: String) {
        pUri = null
        val view: View = layoutInflater.inflate(R.layout.dialog_grafik, null)
        val bind: DialogGrafikBinding = DialogGrafikBinding.bind(view)
        activeDialogBinding = bind

        val dialog = Dialog(requireContext())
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

        val ctx = requireContext()
        val darkColor = palette.darkColor(ctx)
        val hintColor = palette.darkHintColor(ctx)
        val primaryTint = palette.colorStateList(ctx, palette.primary)

        bind.back.setCardBackgroundColor(palette.softSurfaceColor(ctx))
        bind.icBack.imageTintList = palette.colorStateList(ctx, palette.dark)
        bind.tvDialog.setTextColor(darkColor)
        listOf(bind.lblTanggal, bind.lblBerat, bind.lblTinggi).forEach { it.setTextColor(darkColor) }

        listOf(bind.tanggal, bind.beratBadan, bind.tinggiBadan).forEach { input ->
            input.background = AppTheme.roundedOutline(ctx, palette.border, 12f, 1.5f, palette.background)
            input.setTextColor(darkColor)
            input.setHintTextColor(hintColor)
            TextViewCompat.setCompoundDrawableTintList(input, primaryTint)
        }

        bind.foto.background = AppTheme.roundedOutline(ctx, palette.border, 12f, 1.5f, palette.softSurface)
        bind.foto.setTextColor(darkColor)
        TextViewCompat.setCompoundDrawableTintList(bind.foto, primaryTint)
        bind.lihatFoto.setTextColor(palette.primaryColor(ctx))
        bind.btnAdd.background = AppTheme.roundedFill(ctx, palette.primary, 14f)

        val dateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.US)
        val selectedCal = Calendar.getInstance()
        bind.tanggal.setText(dateFormat.format(selectedCal.time))

        bind.tanggal.setOnClickListener {
            val pickerDialog = DatePickerDialog(
                ctx,
                { _, year, month, day ->
                    selectedCal.set(year, month, day)
                    bind.tanggal.setText(dateFormat.format(selectedCal.time))
                },
                selectedCal.get(Calendar.YEAR),
                selectedCal.get(Calendar.MONTH),
                selectedCal.get(Calendar.DAY_OF_MONTH)
            )
            pickerDialog.datePicker.maxDate = System.currentTimeMillis()
            childBirthMillis?.let { pickerDialog.datePicker.minDate = it }
            pickerDialog.show()
        }

        bind.back.setOnClickListener { dialog.dismiss() }
        bind.foto.setOnClickListener { picker.launch("image/*") }

        bind.lihatFoto.setOnClickListener {
            val selected = pUri
            if (selected == null) {
                Toast.makeText(context, "Foto belum dipilih", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val dialogLayout = layoutInflater.inflate(R.layout.dialog_foto, null)
            val lihatFoto = DialogFotoBinding.bind(dialogLayout)
            android.app.AlertDialog.Builder(ctx).setView(dialogLayout).show()
            lihatFoto.foto.setImageURI(selected)
        }

        bind.btnAdd.setOnClickListener {
            val tanggal = bind.tanggal.text.toString().trim()
            val berat = bind.beratBadan.text.toString().trim()
            val tinggi = bind.tinggiBadan.text.toString().trim()

            if (tanggal.isEmpty() || berat.isEmpty() || tinggi.isEmpty()) {
                Toast.makeText(context, "Mohon isi tanggal, berat badan, dan tinggi badan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            bind.btnAdd.isEnabled = false
            bind.btnAdd.text = "Menyimpan..."
            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    val photoPart = pUri?.let { uriToImagePart(requireContext(), it, "fotoAnak") }
                    ApiClient.getService(requireContext()).addGrowthRecord(
                        childId = childId,
                        tanggal = tanggal.toTextPart(),
                        beratBadan = berat.toTextPart(),
                        tinggiBadan = tinggi.toTextPart(),
                        fotoAnak = photoPart
                    )
                    Toast.makeText(context, "Pengukuran berhasil dicatat!", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                    loadGrowthCharts(childId)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.e("GrafikFragment", "Failed to add growth record", e)
                    Toast.makeText(
                        context,
                        ApiClient.extractErrorMessage(e, "Gagal menyimpan pengukuran"),
                        Toast.LENGTH_SHORT
                    ).show()
                    bind.btnAdd.isEnabled = true
                    bind.btnAdd.text = "Simpan Pengukuran"
                }
            }
        }

        dialog.show()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun loadGrowthCharts(childId: String) {
        binding.progressBar.visibility = View.VISIBLE
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val docs = ApiClient.getService(requireContext())
                    .listGrowthRecords(childId, "asc").records
                val dashboard = ChartUtils.buildDashboardData(requireContext(), docs)
                if (dashboard == null) {
                    binding.growthPanel.rootGrowthPanel.visibility = View.GONE
                    binding.emptyGrowthState.visibility = View.VISIBLE
                    return@launch
                }

                binding.emptyGrowthState.visibility = View.GONE
                binding.growthPanel.rootGrowthPanel.visibility = View.VISIBLE

                binding.tvLastDate.text = dashboard.latestDate
                binding.tvLatestBerat.text = dashboard.latestBerat
                binding.tvLatestTinggi.text = dashboard.latestTinggi

                if (dashboard.deltaBerat != null) {
                    binding.tvDeltaBerat.text = dashboard.deltaBerat
                    binding.tvDeltaBerat.visibility = View.VISIBLE
                } else {
                    binding.tvDeltaBerat.visibility = View.GONE
                }

                if (dashboard.deltaTinggi != null) {
                    binding.tvDeltaTinggi.text = dashboard.deltaTinggi
                    binding.tvDeltaTinggi.visibility = View.VISIBLE
                } else {
                    binding.tvDeltaTinggi.visibility = View.GONE
                }

                ChartUtils.bindGrowthDashboard(
                    context = requireContext(),
                    inflater = layoutInflater,
                    panel = binding.growthPanel,
                    data = dashboard,
                    palette = palette,
                    initialMetric = selectedMetric,
                    onMetricSelected = { selectedMetric = it },
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("GrafikFragment", "Failed to load growth records", e)
                Toast.makeText(
                    context,
                    ApiClient.extractErrorMessage(e, "Gagal memuat grafik pertumbuhan"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                activeDialogBinding?.lihatFoto?.visibility = View.VISIBLE
                activeDialogBinding?.foto?.text = "Ganti Foto Anak"
            }
        }

    private fun applyTheme() {
        val ctx = requireContext()
        val dark = palette.darkColor(ctx)
        val hint = palette.darkHintColor(ctx)

        binding.main.setBackgroundColor(palette.bgColor(ctx))
        binding.cardSummary.background = AppTheme.cardSurface(ctx, palette, 22f)
        binding.tvSummaryTitle.setTextColor(dark)
        binding.tvLastDate.background = AppTheme.roundedFill(ctx, palette.softSurface, 10f)
        binding.tvLastDate.setTextColor(dark)

        binding.boxBerat.background = AppTheme.roundedFill(ctx, palette.softSurface, 14f)
        binding.boxTinggi.background = AppTheme.roundedFill(ctx, palette.softSurface, 14f)
        binding.lblBerat.setTextColor(hint)
        binding.lblTinggi.setTextColor(hint)
        binding.tvLatestBerat.setTextColor(dark)
        binding.tvLatestTinggi.setTextColor(dark)

        binding.btnCatatTop.background = AppTheme.roundedFill(ctx, palette.primary, 12f)
        binding.histori.background = AppTheme.roundedOutline(ctx, palette.border, 12f, 1.5f, palette.softSurface)
        binding.histori.setTextColor(dark)
        binding.emptyGrowthState.setTextColor(hint)
    }
}
