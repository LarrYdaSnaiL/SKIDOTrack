package com.skidotrack.skidotrack.ui

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.github.mikephil.charting.components.MarkerView
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.highlight.Highlight
import com.github.mikephil.charting.utils.MPPointF
import com.google.android.material.card.MaterialCardView
import com.skidotrack.skidotrack.R

@SuppressLint("ViewConstructor")
class GrowthMarkerView(
    context: Context,
    private val palette: ThemePalette,
) : MarkerView(context, R.layout.view_growth_marker) {

    private val card: MaterialCardView = findViewById(R.id.markerCard)
    private val tvDate: TextView = findViewById(R.id.tvMarkerDate)
    private val tvMeasure: TextView = findViewById(R.id.tvMarkerMeasure)
    private val tvStatus: TextView = findViewById(R.id.tvMarkerStatus)

    init {
        card.strokeColor = ContextCompat.getColor(context, palette.border)
        tvDate.setTextColor(palette.darkHintColor(context))
        tvMeasure.setTextColor(palette.darkColor(context))
    }

    override fun refreshContent(e: Entry?, highlight: Highlight?) {
        val meta = e?.data as? GrowthPointMeta
        if (meta != null) {
            tvDate.text = meta.dateFull
            tvMeasure.text = meta.measureLabel
            val (bgColor, textColor) = AppTheme.statusBadgeColors(context, meta.status)
            val radius = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                8f,
                resources.displayMetrics
            )
            tvStatus.background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = radius
                setColor(bgColor)
            }
            tvStatus.setTextColor(textColor)
            tvStatus.text = "${meta.status} (Z: ${ChartUtils.formatZScore(meta.zScore)})"
        }
        super.refreshContent(e, highlight)
    }

    override fun getOffset(): MPPointF {
        val marginPx = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            10f,
            resources.displayMetrics
        )
        return MPPointF(-(width / 2f), -height - marginPx)
    }
}
