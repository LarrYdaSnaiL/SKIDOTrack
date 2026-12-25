package com.skidotrack.skidotrack.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.YAxis

/**
 * LineChart that draws translucent WHO / Buku KIA reference zone bands
 * behind gridlines and curves so mothers can immediately spot the green Normal zone.
 */
class GrowthLineChart @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : LineChart(context, attrs, defStyle) {

    private val normalZonePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#1D2E7D32")
    }

    private val watchZonePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#16E68A00")
    }

    private val alertZonePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.parseColor("#14C62828")
    }

    override fun drawGridBackground(c: Canvas) {
        super.drawGridBackground(c)

        val content = mViewPortHandler?.contentRect ?: return
        if (content.width() <= 0f || content.height() <= 0f) return

        val transformer = getTransformer(YAxis.AxisDependency.LEFT) ?: return
        val minY = axisLeft.axisMinimum
        val maxY = axisLeft.axisMaximum

        val saveCount = c.save()
        c.clipRect(content)

        drawZoneBand(c, content.left, content.right, transformer, minY, -3f, alertZonePaint)
        drawZoneBand(c, content.left, content.right, transformer, -3f, -2f, watchZonePaint)
        drawZoneBand(c, content.left, content.right, transformer, -2f, 2f, normalZonePaint)
        drawZoneBand(c, content.left, content.right, transformer, 2f, 3f, watchZonePaint)
        drawZoneBand(c, content.left, content.right, transformer, 3f, maxY, alertZonePaint)

        c.restoreToCount(saveCount)
    }

    private fun drawZoneBand(
        canvas: Canvas,
        left: Float,
        right: Float,
        transformer: com.github.mikephil.charting.utils.Transformer,
        yLow: Float,
        yHigh: Float,
        paint: Paint,
    ) {
        if (yHigh <= yLow) return
        val pts = floatArrayOf(0f, yHigh, 0f, yLow)
        transformer.pointValuesToPixel(pts)
        canvas.drawRect(left, pts[1], right, pts[3], paint)
    }
}
