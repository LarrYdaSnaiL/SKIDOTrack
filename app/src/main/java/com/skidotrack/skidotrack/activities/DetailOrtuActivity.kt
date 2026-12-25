package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.app.ActionBar
import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.Window
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.adapters.DataAnakAdapter
import com.skidotrack.skidotrack.adapters.HistoriAdapter
import com.skidotrack.skidotrack.databinding.ActivityDetailOrtuBinding
import com.skidotrack.skidotrack.databinding.DialogGrafikAdminBinding
import com.skidotrack.skidotrack.databinding.DialogHistoriBinding
import com.skidotrack.skidotrack.datas.DataAnak
import com.skidotrack.skidotrack.datas.Histori
import com.skidotrack.skidotrack.functions.calculateAge
import com.skidotrack.skidotrack.functions.calculateAge24
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.GrowthRecordDto
import com.skidotrack.skidotrack.network.toDataAnak
import com.skidotrack.skidotrack.network.toHistori
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ChartUtils
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class DetailOrtuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailOrtuBinding

    private lateinit var list: ArrayList<DataAnak>
    private lateinit var adapter: DataAnakAdapter

    private lateinit var dataHistori: ArrayList<Histori>
    private lateinit var adapterHistori: HistoriAdapter

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_SKIDOTrack)
        super.onCreate(savedInstanceState)
        binding = ActivityDetailOrtuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val parentId = intent.getStringExtra("parentId").orEmpty()
        val parentName = intent.getStringExtra("parentName")
        if (!parentName.isNullOrBlank()) {
            binding.title.text = "Anak $parentName"
        }

        val api = ApiClient.getService(this)

        binding.back.setOnClickListener { finish() }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        list = ArrayList()
        adapter = DataAnakAdapter(this, list, showDelete = false)
        binding.recyclerView.adapter = adapter
        if (parentId.isNotBlank()) {
            loadParentChildren(parentId)
        }

        adapter.setOnCardClickCallback(object : DataAnakAdapter.OnCardClickCallback {
            @SuppressLint("NotifyDataSetChanged")
            override fun onCardClicked(data: DataAnak) {
                val childPalette = AppTheme.palette(AppTheme.fromChildGender(data.jenisKelamin))

                val view: View = layoutInflater.inflate(R.layout.dialog_grafik_admin, null)
                val bind: DialogGrafikAdminBinding = DialogGrafikAdminBinding.bind(view)
                val dialog = Dialog(this@DetailOrtuActivity)
                dialog.create()
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
                dialog.setCancelable(true)
                dialog.setContentView(view)
                dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                dialog.window?.setLayout(
                    ActionBar.LayoutParams.MATCH_PARENT,
                    ActionBar.LayoutParams.MATCH_PARENT
                )

                val ctx = this@DetailOrtuActivity
                val darkColor = childPalette.darkColor(ctx)
                val hintColor = childPalette.darkHintColor(ctx)
                bind.main.setBackgroundColor(childPalette.bgColor(ctx))
                bind.back.setCardBackgroundColor(childPalette.softSurfaceColor(ctx))
                bind.icBack.imageTintList = childPalette.colorStateList(ctx, childPalette.dark)
                bind.headerDivider.setBackgroundColor(ContextCompat.getColor(ctx, childPalette.border))
                bind.tvDialog.setTextColor(darkColor)
                bind.tvUmur.setTextColor(hintColor)
                bind.histori.background = AppTheme.roundedFill(ctx, childPalette.primary, 12f)

                bind.cardSummary.background = AppTheme.cardSurface(ctx, childPalette, 22f)
                bind.tvSummaryTitle.setTextColor(darkColor)
                bind.tvLastDate.background = AppTheme.roundedFill(ctx, childPalette.softSurface, 10f)
                bind.tvLastDate.setTextColor(darkColor)
                bind.boxBerat.background = AppTheme.roundedFill(ctx, childPalette.softSurface, 14f)
                bind.boxTinggi.background = AppTheme.roundedFill(ctx, childPalette.softSurface, 14f)
                bind.lblBerat.setTextColor(hintColor)
                bind.lblTinggi.setTextColor(hintColor)
                bind.tvLatestBerat.setTextColor(darkColor)
                bind.tvLatestTinggi.setTextColor(darkColor)

                dialog.show()

                val tanggalLahir = data.tanggalLahir.toString()
                val umur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                    calculateAge24(tanggalLahir, ctx)
                } else {
                    calculateAge(tanggalLahir)
                }

                bind.tvDialog.text = data.namaLengkap
                bind.tvUmur.text = AppTheme.formatFriendlyAge(umur[0], umur[1], umur[2])
                bind.back.setOnClickListener { dialog.dismiss() }

                bind.histori.setOnClickListener {
                    val viewH: View = layoutInflater.inflate(R.layout.dialog_histori, null)
                    val bindH: DialogHistoriBinding = DialogHistoriBinding.bind(viewH)
                    val dialogH = Dialog(ctx)
                    dialogH.create()
                    dialogH.requestWindowFeature(Window.FEATURE_NO_TITLE)
                    dialogH.setCancelable(true)
                    dialogH.setContentView(viewH)
                    dialogH.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
                    dialogH.window?.setLayout(
                        ActionBar.LayoutParams.MATCH_PARENT,
                        ActionBar.LayoutParams.MATCH_PARENT
                    )

                    bindH.back.setCardBackgroundColor(darkColor)
                    bindH.tvDialog.setTextColor(darkColor)
                    bindH.main.setBackgroundColor(childPalette.bgColor(ctx))
                    bindH.back.setOnClickListener { dialogH.dismiss() }

                    bindH.recyclerView.layoutManager = LinearLayoutManager(ctx)
                    bindH.recyclerView.setHasFixedSize(true)
                    dataHistori = ArrayList()
                    adapterHistori = HistoriAdapter(
                        ctx,
                        dataHistori,
                        data.jenisKelamin.toString()
                    )
                    bindH.recyclerView.adapter = adapterHistori
                    dialogH.show()

                    lifecycleScope.launch {
                        try {
                            val records = api.listParentChildGrowth(parentId, data.id, "desc").records
                            dataHistori.clear()
                            dataHistori.addAll(records.map { it.toHistori() })
                            adapterHistori.notifyDataSetChanged()
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            Log.e("DetailOrtuActivity", "Failed to load child history", e)
                            Toast.makeText(
                                ctx,
                                ApiClient.extractErrorMessage(e, "Gagal memuat riwayat"),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }

                lifecycleScope.launch {
                    try {
                        val docs = api.listParentChildGrowth(parentId, data.id, "asc").records
                        if (docs.isEmpty()) return@launch
                        renderAdminCharts(bind, childPalette, docs)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.e("DetailOrtuActivity", "Failed to load child growth", e)
                        Toast.makeText(
                            ctx,
                            ApiClient.extractErrorMessage(e, "Gagal memuat grafik anak"),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        })
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun renderAdminCharts(
        bind: DialogGrafikAdminBinding,
        childPalette: com.skidotrack.skidotrack.ui.ThemePalette,
        docs: List<GrowthRecordDto>,
    ) {
        val dashboard = ChartUtils.buildDashboardData(this, docs) ?: return
        bind.tvLastDate.text = dashboard.latestDate
        bind.tvLatestBerat.text = dashboard.latestBerat
        bind.tvLatestTinggi.text = dashboard.latestTinggi

        if (dashboard.deltaBerat != null) {
            bind.tvDeltaBerat.text = dashboard.deltaBerat
            bind.tvDeltaBerat.visibility = View.VISIBLE
        } else {
            bind.tvDeltaBerat.visibility = View.GONE
        }
        if (dashboard.deltaTinggi != null) {
            bind.tvDeltaTinggi.text = dashboard.deltaTinggi
            bind.tvDeltaTinggi.visibility = View.VISIBLE
        } else {
            bind.tvDeltaTinggi.visibility = View.GONE
        }

        ChartUtils.bindGrowthDashboard(
            context = this,
            inflater = layoutInflater,
            panel = bind.growthPanel,
            data = dashboard,
            palette = childPalette,
        )
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadParentChildren(parentId: String) {
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyState.visibility = View.GONE
        lifecycleScope.launch {
            try {
                val children = ApiClient.getService(this@DetailOrtuActivity)
                    .listParentChildren(parentId).children
                list.clear()
                list.addAll(children.map { it.toDataAnak() })
                adapter.notifyDataSetChanged()
                binding.emptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("DetailOrtuActivity", "Failed to load parent children", e)
                Toast.makeText(
                    this@DetailOrtuActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat data anak"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}
