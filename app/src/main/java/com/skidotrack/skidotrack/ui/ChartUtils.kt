package com.skidotrack.skidotrack.ui

import android.app.ActionBar
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import androidx.annotation.RequiresApi
import androidx.core.graphics.ColorUtils
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.LimitLine
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.ValueFormatter
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.DialogInfoGrafikBinding
import com.skidotrack.skidotrack.databinding.ViewGrowthDashboardBinding
import com.skidotrack.skidotrack.functions.bmi
import com.skidotrack.skidotrack.functions.calculateBBPT
import com.skidotrack.skidotrack.functions.calculateBMIPA
import com.skidotrack.skidotrack.functions.calculateBPA
import com.skidotrack.skidotrack.functions.calculateTPA
import com.skidotrack.skidotrack.functions.getValueBBMT
import com.skidotrack.skidotrack.functions.getValueBBMU
import com.skidotrack.skidotrack.functions.getValueIMTMU
import com.skidotrack.skidotrack.functions.getValueTMU
import com.skidotrack.skidotrack.network.GrowthRecordDto
import java.util.Locale
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

enum class GrowthMetric {
    TMU,
    BBMU,
    BBMT,
    IMTMU,
}

data class GrowthPointMeta(
    val dateFull: String,
    val dateShort: String,
    val measureLabel: String,
    val status: String,
    val zScore: Float,
)

data class MetricSeries(
    val metric: GrowthMetric,
    val title: String,
    val subtitle: String,
    val entries: List<Entry>,
    val dateLabels: List<String>,
    val latestZScore: Float,
    val latestStatus: String,
    val advice: String,
)

data class GrowthDashboardData(
    val latestRecord: GrowthRecordDto,
    val latestDate: String,
    val latestBerat: String,
    val latestTinggi: String,
    val deltaBerat: String?,
    val deltaTinggi: String?,
    val series: Map<GrowthMetric, MetricSeries>,
)

object ChartUtils {

    private val shortMonths = arrayOf(
        "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
        "Jul", "Agu", "Sep", "Okt", "Nov", "Des"
    )

    fun formatCleanNumber(value: Double): String =
        if (value % 1.0 == 0.0) value.toInt().toString()
        else String.format(Locale.US, "%.1f", value)

    fun formatZScore(z: Float): String {
        val clean = if (abs(z) < 0.005f) 0f else z
        return String.format(Locale.US, "%.1f", clean)
    }

    fun shortDateLabel(tanggalDash: String): String {
        val parts = tanggalDash.split("-")
        if (parts.size < 2) return tanggalDash
        val day = parts[0].toIntOrNull()?.toString() ?: parts[0]
        val monthIdx = parts[1].toIntOrNull()?.minus(1)
        val month = if (monthIdx != null && monthIdx in shortMonths.indices) shortMonths[monthIdx] else parts[1]
        return "$day $month"
    }

    fun friendlyDateLabel(tanggalDash: String): String {
        val parts = tanggalDash.split("-")
        if (parts.size < 3) return tanggalDash
        val day = parts[0].toIntOrNull()?.toString() ?: parts[0]
        val monthIdx = parts[1].toIntOrNull()?.minus(1)
        val month = if (monthIdx != null && monthIdx in shortMonths.indices) shortMonths[monthIdx] else parts[1]
        return "$day $month ${parts[2]}"
    }

    private fun formatDelta(diff: Double, unit: String): String? {
        if (abs(diff) < 0.05) return null
        val formatted = formatCleanNumber(abs(diff))
        return if (diff > 0) "▲ Naik $formatted $unit" else "▼ Turun $formatted $unit"
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun buildDashboardData(
        context: Context,
        docs: List<GrowthRecordDto>,
    ): GrowthDashboardData? {
        if (docs.isEmpty()) return null

        val entriesTmu = ArrayList<Entry>(docs.size)
        val entriesBbmu = ArrayList<Entry>(docs.size)
        val entriesBbmt = ArrayList<Entry>(docs.size)
        val entriesImt = ArrayList<Entry>(docs.size)
        val dateLabels = ArrayList<String>(docs.size)

        var lastTmuZ = 0f
        var lastBbmuZ = 0f
        var lastBbmtZ = 0f
        var lastImtZ = 0f
        var lastTmuStatus = "-"
        var lastBbmuStatus = "-"
        var lastBbmtStatus = "-"
        var lastImtStatus = "-"

        for ((index, dc) in docs.withIndex()) {
            val tb = dc.tinggiBadan.toFloat()
            val bb = dc.beratBadan.toFloat()
            val birthDate = dc.tanggalLahir.orEmpty()
            val gender = dc.jenisKelamin.orEmpty()

            val zTmu = calculateTPA(tb, birthDate, dc.tanggal, gender, context)
            val zBbmu = calculateBPA(bb, birthDate, dc.tanggal, gender, context)
            val zBbmt = calculateBBPT(tb, bb, birthDate, dc.tanggal, gender, context)
            val zImt = calculateBMIPA(tb, bb, birthDate, dc.tanggal, gender, context)

            val sTmu = getValueTMU(zTmu)
            val sBbmu = getValueBBMU(zBbmu)
            val sBbmt = getValueBBMT(zBbmt)
            val sImt = getValueIMTMU(zImt)

            val fullDate = friendlyDateLabel(dc.tanggal)
            val shortDate = shortDateLabel(dc.tanggal)
            val bbStr = "${formatCleanNumber(dc.beratBadan)} kg"
            val tbStr = "${formatCleanNumber(dc.tinggiBadan)} cm"
            val imtVal = if (tb > 0f) String.format(Locale.US, "%.1f", bmi(bb, tb)) else "-"

            entriesTmu.add(Entry(index.toFloat(), zTmu, GrowthPointMeta(fullDate, shortDate, "Tinggi: $tbStr", sTmu, zTmu)))
            entriesBbmu.add(Entry(index.toFloat(), zBbmu, GrowthPointMeta(fullDate, shortDate, "Berat: $bbStr", sBbmu, zBbmu)))
            entriesBbmt.add(Entry(index.toFloat(), zBbmt, GrowthPointMeta(fullDate, shortDate, "$bbStr  •  $tbStr", sBbmt, zBbmt)))
            entriesImt.add(Entry(index.toFloat(), zImt, GrowthPointMeta(fullDate, shortDate, "IMT $imtVal ($bbStr / $tbStr)", sImt, zImt)))
            dateLabels.add(shortDate)

            lastTmuZ = zTmu; lastTmuStatus = sTmu
            lastBbmuZ = zBbmu; lastBbmuStatus = sBbmu
            lastBbmtZ = zBbmt; lastBbmtStatus = sBbmt
            lastImtZ = zImt; lastImtStatus = sImt
        }

        val latest = docs.last()
        val prev = if (docs.size >= 2) docs[docs.size - 2] else null

        val seriesMap = linkedMapOf(
            GrowthMetric.TMU to MetricSeries(
                metric = GrowthMetric.TMU,
                title = "Tinggi Menurut Umur",
                subtitle = "Memantau pertumbuhan tinggi & risiko stunting",
                entries = entriesTmu,
                dateLabels = dateLabels,
                latestZScore = lastTmuZ,
                latestStatus = lastTmuStatus,
                advice = describeTmu(lastTmuStatus),
            ),
            GrowthMetric.BBMU to MetricSeries(
                metric = GrowthMetric.BBMU,
                title = "Berat Menurut Umur",
                subtitle = "Memantau kecukupan berat badan si kecil",
                entries = entriesBbmu,
                dateLabels = dateLabels,
                latestZScore = lastBbmuZ,
                latestStatus = lastBbmuStatus,
                advice = describeBbmu(lastBbmuStatus),
            ),
            GrowthMetric.BBMT to MetricSeries(
                metric = GrowthMetric.BBMT,
                title = "Berat Menurut Tinggi",
                subtitle = "Memantau kesesuaian berat dengan tinggi badan",
                entries = entriesBbmt,
                dateLabels = dateLabels,
                latestZScore = lastBbmtZ,
                latestStatus = lastBbmtStatus,
                advice = describeBbmt(lastBbmtStatus),
            ),
            GrowthMetric.IMTMU to MetricSeries(
                metric = GrowthMetric.IMTMU,
                title = "Indeks Massa Tubuh (IMT)",
                subtitle = "Memantau keseimbangan status gizi harian",
                entries = entriesImt,
                dateLabels = dateLabels,
                latestZScore = lastImtZ,
                latestStatus = lastImtStatus,
                advice = describeImtmu(lastImtStatus),
            ),
        )

        return GrowthDashboardData(
            latestRecord = latest,
            latestDate = friendlyDateLabel(latest.tanggal),
            latestBerat = "${formatCleanNumber(latest.beratBadan)} kg",
            latestTinggi = "${formatCleanNumber(latest.tinggiBadan)} cm",
            deltaBerat = prev?.let { formatDelta(latest.beratBadan - it.beratBadan, "kg") },
            deltaTinggi = prev?.let { formatDelta(latest.tinggiBadan - it.tinggiBadan, "cm") },
            series = seriesMap,
        )
    }

    fun styleLineChart(
        context: Context,
        chart: LineChart,
        entries: List<Entry>,
        dateLabels: List<String>,
        label: String,
        palette: ThemePalette,
    ) {
        val primaryColor = palette.primaryColor(context)
        val darkColor = palette.darkColor(context)
        val hintColor = palette.darkHintColor(context)

        val dataset = LineDataSet(entries, label).apply {
            color = primaryColor
            lineWidth = 3f
            setDrawCircles(true)
            circleRadius = 5.5f
            circleHoleRadius = 3f
            setDrawCircleHole(true)
            setCircleColor(primaryColor)
            circleHoleColor = Color.WHITE
            setDrawValues(false)
            mode = if (entries.size >= 2) LineDataSet.Mode.HORIZONTAL_BEZIER else LineDataSet.Mode.LINEAR
            cubicIntensity = 0.2f

            setDrawFilled(entries.size >= 2)
            setFillFormatter { _, dataProvider -> dataProvider.yChartMin }
            fillDrawable = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(
                    ColorUtils.setAlphaComponent(primaryColor, 42),
                    ColorUtils.setAlphaComponent(primaryColor, 0),
                )
            )

            isHighlightEnabled = true
            highLightColor = primaryColor
            highlightLineWidth = 1.2f
            enableDashedHighlightLine(8f, 6f, 0f)
            setDrawHorizontalHighlightIndicator(false)
        }

        val minVal = entries.minOfOrNull { it.y } ?: -2.5f
        val maxVal = entries.maxOfOrNull { it.y } ?: 2.5f
        val axisMin = min(-3.5f, floor(minVal) - 0.8f)
        val axisMax = max(3.5f, ceil(maxVal) + 0.8f)

        chart.apply {
            isDoubleTapToZoomEnabled = false
            setPinchZoom(false)
            isScaleYEnabled = false
            isScaleXEnabled = entries.size > 6
            isDragEnabled = entries.size > 6
            isHighlightPerTapEnabled = true
            description.isEnabled = false
            legend.isEnabled = false
            axisRight.isEnabled = false
            setExtraOffsets(4f, 14f, 10f, 10f)
            setNoDataText("Belum ada data pengukuran")
            setNoDataTextColor(hintColor)
            marker = GrowthMarkerView(context, palette).apply { chartView = chart }

            xAxis.apply {
                isEnabled = true
                position = XAxis.XAxisPosition.BOTTOM
                setDrawAxisLine(false)
                setDrawGridLines(false)
                granularity = 1f
                isGranularityEnabled = true
                spaceMin = 0.45f
                spaceMax = 0.75f
                yOffset = 8f
                textColor = hintColor
                textSize = 11f
                setLabelCount(min(max(dateLabels.size, 1), 5), false)
                valueFormatter = object : ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        val idx = value.roundToInt()
                        if (abs(value - idx) > 0.05f) return ""
                        return dateLabels.getOrNull(idx).orEmpty()
                    }
                }
            }

            axisLeft.apply {
                removeAllLimitLines()
                setDrawAxisLine(false)
                setDrawGridLines(true)
                gridColor = Color.parseColor("#DDE3EA")
                gridLineWidth = 0.8f
                enableGridDashedLine(6f, 6f, 0f)
                textColor = hintColor
                textSize = 11f
                xOffset = 8f
                granularity = 1f
                axisMinimum = axisMin
                axisMaximum = axisMax
                setDrawLimitLinesBehindData(true)

                val medianLine = LimitLine(0f, "Ideal").apply {
                    lineColor = Color.parseColor("#2E7D32")
                    lineWidth = 1.2f
                    enableDashedLine(10f, 6f, 0f)
                    textColor = Color.parseColor("#2E7D32")
                    textSize = 9.5f
                    yOffset = 3f
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_TOP
                }
                val lowerLine = LimitLine(-2f, "-2 SD").apply {
                    lineColor = Color.parseColor("#C62828")
                    lineWidth = 1f
                    enableDashedLine(8f, 6f, 0f)
                    textColor = Color.parseColor("#C62828")
                    textSize = 9f
                    yOffset = 3f
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_BOTTOM
                }
                val upperLine = LimitLine(2f, "+2 SD").apply {
                    lineColor = Color.parseColor("#D97706")
                    lineWidth = 1f
                    enableDashedLine(8f, 6f, 0f)
                    textColor = Color.parseColor("#D97706")
                    textSize = 9f
                    yOffset = 3f
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_TOP
                }
                addLimitLine(medianLine)
                addLimitLine(lowerLine)
                addLimitLine(upperLine)
            }

            if (entries.isEmpty()) {
                clear()
            } else {
                data = LineData(dataset)
                highlightValue(null)
                animateX(420)
            }
            invalidate()
        }
    }

    /**
     * Binds the shared 2x2 overview tiles + single focused KIA-zoned chart + inline advice card
     * used in both Parent Beranda and Admin Child Detail views.
     */
    fun bindGrowthDashboard(
        context: Context,
        inflater: LayoutInflater,
        panel: ViewGrowthDashboardBinding,
        data: GrowthDashboardData,
        palette: ThemePalette,
        initialMetric: GrowthMetric = GrowthMetric.TMU,
        onMetricSelected: ((GrowthMetric) -> Unit)? = null,
    ) {
        val darkColor = palette.darkColor(context)
        val hintColor = palette.darkHintColor(context)
        val primaryColor = palette.primaryColor(context)

        panel.tvOverviewTitle.setTextColor(darkColor)
        panel.tvOverviewSub.setTextColor(hintColor)
        panel.cardChart.background = AppTheme.cardSurface(context, palette, 22f)
        panel.tvChartTitle.setTextColor(darkColor)
        panel.tvChartSub.setTextColor(hintColor)
        panel.infoBtn.imageTintList = palette.colorStateList(context, palette.primary)
        panel.tvTapHint.setTextColor(hintColor)
        panel.legendNormalText.setTextColor(darkColor)
        panel.legendWatchText.setTextColor(darkColor)
        panel.legendAlertText.setTextColor(darkColor)

        panel.legendNormalDot.background = circleDot(context, Color.parseColor("#2E7D32"))
        panel.legendWatchDot.background = circleDot(context, Color.parseColor("#E68A00"))
        panel.legendAlertDot.background = circleDot(context, Color.parseColor("#C62828"))

        val tiles = listOf(
            Triple(GrowthMetric.TMU, panel.tileTmu, Triple(panel.tileTmuTitle, panel.tileTmuDot, panel.tileTmuStatus)),
            Triple(GrowthMetric.BBMU, panel.tileBbmu, Triple(panel.tileBbmuTitle, panel.tileBbmuDot, panel.tileBbmuStatus)),
            Triple(GrowthMetric.BBMT, panel.tileBbmt, Triple(panel.tileBbmtTitle, panel.tileBbmtDot, panel.tileBbmtStatus)),
            Triple(GrowthMetric.IMTMU, panel.tileImt, Triple(panel.tileImtTitle, panel.tileImtDot, panel.tileImtStatus)),
        )

        var selected = initialMetric

        fun renderSelected(metric: GrowthMetric) {
            selected = metric
            onMetricSelected?.invoke(metric)

            tiles.forEach { (tileMetric, container, views) ->
                val (titleView, dotView, statusView) = views
                val series = data.series[tileMetric] ?: return@forEach
                val isSelected = tileMetric == selected
                val (_, statusTextColor) = AppTheme.statusBadgeColors(context, series.latestStatus)

                container.background = if (isSelected) {
                    AppTheme.roundedOutline(context, palette.primary, 16f, 2f, palette.softSurface)
                } else {
                    AppTheme.cardSurface(context, palette, 16f)
                }
                titleView.setTextColor(if (isSelected) primaryColor else hintColor)
                dotView.background = circleDot(context, statusTextColor)
                statusView.setTextColor(statusTextColor)
                statusView.text = shortStatusLabel(series.latestStatus)
            }

            val active = data.series[metric] ?: return
            panel.tvChartTitle.text = active.title
            panel.tvChartSub.text = active.subtitle

            val (badgeBg, badgeText) = AppTheme.statusBadgeColors(context, active.latestStatus)
            val radius = dp(context, 14f)
            panel.boxAdvice.background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = radius
                setColor(badgeBg)
            }
            panel.tvAdviceStatus.setTextColor(badgeText)
            panel.tvAdviceStatus.text = active.latestStatus
            panel.tvAdviceZScore.background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dp(context, 8f)
                setColor(Color.WHITE)
            }
            panel.tvAdviceZScore.setTextColor(badgeText)
            panel.tvAdviceZScore.text = "Z-Score: ${formatZScore(active.latestZScore)}"
            panel.tvAdviceBody.setTextColor(darkColor)
            panel.tvAdviceBody.text = active.advice

            styleLineChart(
                context = context,
                chart = panel.chartMain,
                entries = active.entries,
                dateLabels = active.dateLabels,
                label = active.title,
                palette = palette,
            )

            panel.infoBtn.setOnClickListener {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    showMetricInfoDialog(context, inflater, active.metric, data.latestRecord, palette)
                }
            }
        }

        tiles.forEach { (metric, container, _) ->
            container.setOnClickListener {
                if (selected != metric) {
                    renderSelected(metric)
                }
            }
        }

        renderSelected(initialMetric)
    }

    private fun shortStatusLabel(status: String): String = when (status) {
        "Berat Badan Sangat Kurang" -> "BB Sangat Kurang"
        "Berat Badan Kurang" -> "BB Kurang"
        "Berisiko Berat Badan Lebih" -> "Risiko BB Lebih"
        "Berisiko Gizi Lebih" -> "Risiko Gizi Lebih"
        else -> status
    }

    private fun circleDot(context: Context, color: Int): GradientDrawable =
        GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(color)
        }

    private fun dp(context: Context, value: Float): Float =
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value, context.resources.displayMetrics)

    @RequiresApi(Build.VERSION_CODES.O)
    fun showMetricInfoDialog(
        context: Context,
        inflater: LayoutInflater,
        metric: GrowthMetric,
        latest: GrowthRecordDto,
        palette: ThemePalette,
    ) {
        val view = inflater.inflate(R.layout.dialog_info_grafik, null)
        val bind = DialogInfoGrafikBinding.bind(view)
        val dialog = Dialog(context)
        dialog.create()
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(view)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(
            ActionBar.LayoutParams.MATCH_PARENT,
            ActionBar.LayoutParams.WRAP_CONTENT
        )

        val darkColor = palette.darkColor(context)
        bind.tvZScore.setTextColor(palette.darkHintColor(context))
        bind.zScore.setTextColor(darkColor)
        bind.tvKlasifikasi.setTextColor(darkColor)
        bind.btnTutup.background = AppTheme.roundedFill(context, palette.primary, 14f)
        bind.btnTutup.setOnClickListener { dialog.dismiss() }

        val tb = latest.tinggiBadan.toFloat()
        val bb = latest.beratBadan.toFloat()
        val birthDate = latest.tanggalLahir.orEmpty()
        val tanggal = latest.tanggal
        val gender = latest.jenisKelamin.orEmpty()

        val (zScore, status, description) = when (metric) {
            GrowthMetric.TMU -> {
                val z = calculateTPA(tb, birthDate, tanggal, gender, context)
                val s = getValueTMU(z)
                Triple(z, s, describeTmu(s))
            }
            GrowthMetric.BBMU -> {
                val z = calculateBPA(bb, birthDate, tanggal, gender, context)
                val s = getValueBBMU(z)
                Triple(z, s, describeBbmu(s))
            }
            GrowthMetric.BBMT -> {
                val z = calculateBBPT(tb, bb, birthDate, tanggal, gender, context)
                val s = getValueBBMT(z)
                Triple(z, s, describeBbmt(s))
            }
            GrowthMetric.IMTMU -> {
                val z = calculateBMIPA(tb, bb, birthDate, tanggal, gender, context)
                val s = getValueIMTMU(z)
                Triple(z, s, describeImtmu(s))
            }
        }

        val (_, statusTextColor) = AppTheme.statusBadgeColors(context, status)
        bind.tvStatus.setTextColor(statusTextColor)
        bind.tvStatus.text = status
        bind.zScore.text = formatZScore(zScore)
        bind.tvKlasifikasi.text = description
        dialog.show()
    }

    private fun describeTmu(status: String): String = when (status) {
        "Sangat Pendek" ->
            "Tinggi badan si kecil berada jauh di bawah standar usianya. Segera konsultasikan dengan dokter atau tenaga kesehatan di Posyandu/Puskesmas untuk penanganan lebih lanjut."
        "Pendek" ->
            "Tinggi badan si kecil sedikit di bawah standar usianya. Pastikan asupan gizi harian terutama protein hewani tercukupi dan pantau rutin setiap bulan."
        "Normal" ->
            "Tinggi badan si kecil sesuai dengan usianya. Terus berikan gizi seimbang setiap hari agar tumbuh kembangnya tetap optimal."
        "Tinggi" ->
            "Tinggi badan si kecil di atas rata-rata usianya. Tetap jaga pola makan bergizi seimbang dan aktivitas fisik sesuai usia."
        else -> ""
    }

    private fun describeBbmu(status: String): String = when (status) {
        "Berat Badan Sangat Kurang" ->
            "Berat badan si kecil sangat kurang untuk usianya. Segera konsultasikan dengan dokter atau bidan agar mendapat pendampingan gizi."
        "Berat Badan Kurang" ->
            "Berat badan si kecil masih kurang dari standar usianya. Perhatikan porsi dan frekuensi makan bergizi serta konsultasikan dengan tenaga kesehatan."
        "Normal" ->
            "Berat badan si kecil berada di rentang ideal untuk usianya. Pertahankan pola makan bergizi seimbang setiap hari."
        "Berisiko Berat Badan Lebih" ->
            "Berat badan si kecil cenderung di atas standar usianya. Pantau porsi makan, batasi makanan manis, dan ajak si kecil aktif bergerak."
        else -> ""
    }

    private fun describeBbmt(status: String): String = when (status) {
        "Gizi Buruk" ->
            "Berat badan si kecil sangat tidak seimbang dengan tingginya. Segera periksakan ke dokter atau fasilitas kesehatan terdekat."
        "Gizi Kurang" ->
            "Berat badan si kecil masih kurang dibanding tingginya. Tingkatkan asupan makanan padat gizi dan pantau berat badan secara rutin."
        "Normal" ->
            "Proporsi berat dan tinggi badan si kecil termasuk gizi baik. Terus pertahankan asupan gizi harian yang seimbang."
        "Berisiko Gizi Lebih" ->
            "Berat badan si kecil mulai cenderung lebih dibanding tingginya. Jaga pola makan teratur dan aktivitas fisik harian."
        "Gizi Lebih" ->
            "Berat badan si kecil melebihi proporsi tingginya. Kurangi camilan tinggi gula/lemak dan perbanyak aktivitas bermain aktif."
        "Obesitas" ->
            "Si kecil termasuk kategori obesitas. Sebaiknya konsultasikan pengaturan pola makan sehat bersama dokter atau ahli gizi."
        else -> ""
    }

    private fun describeImtmu(status: String): String = when (status) {
        "Gizi Buruk" ->
            "Indeks massa tubuh si kecil berada di kategori gizi buruk. Segera konsultasikan dengan tenaga medis untuk penanganan gizi."
        "Gizi Kurang" ->
            "Indeks massa tubuh si kecil termasuk gizi kurang. Perhatikan kecukupan protein, kalori, dan jadwal makan rutin."
        "Normal" ->
            "Indeks massa tubuh si kecil berada dalam kategori gizi baik. Pertahankan asupan makanan bergizi seimbang setiap hari."
        "Berisiko Gizi Lebih" ->
            "Indeks massa tubuh si kecil berisiko berlebih. Pantau porsi makan dan imbangi dengan aktivitas bermain yang aktif."
        "Gizi Lebih" ->
            "Indeks massa tubuh si kecil termasuk gizi lebih. Atur porsi makan harian dan batasi makanan tinggi kalori."
        "Obesitas" ->
            "Indeks massa tubuh si kecil masuk kategori obesitas. Segera konsultasikan dengan dokter atau ahli gizi untuk rencana pola makan sehat."
        else -> ""
    }
}
