package com.skidotrack.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RawRes
import androidx.annotation.RequiresApi
import com.skidotrack.skidotrack.R
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.Locale

private data class CsvRow(
    val key: String,
    val sdMinus1: Float,
    val median: Float,
    val sdPlus1: Float,
)

private fun readCsvRows(context: Context, @RawRes resId: Int): List<CsvRow> =
    context.resources.openRawResource(resId).use { inputStream ->
        BufferedReader(InputStreamReader(inputStream)).useLines { lines ->
            lines.drop(1).mapNotNull { line ->
                val cols = line.split(";")
                if (cols.size > 9) {
                    CsvRow(cols[0], cols[7].toFloat(), cols[8].toFloat(), cols[9].toFloat())
                } else {
                    null
                }
            }.toList()
        }
    }

private fun calculateZScore(
    context: Context,
    @RawRes resId: Int,
    value: Float,
    defaultValue: Float = 0f,
    matchesKey: (String) -> Boolean,
): Float {
    var result = defaultValue
    for (row in readCsvRows(context, resId)) {
        if (matchesKey(row.key)) {
            result = if (value < row.median) {
                (value - row.median) / (row.median - row.sdMinus1)
            } else {
                (value - row.median) / (row.sdPlus1 - row.median)
            }
        }
    }
    return String.format(Locale.US, "%.2f", result).toFloat()
}

@RequiresApi(Build.VERSION_CODES.O)
private fun ageInDays(birthDate: String, dateInserted: String, context: Context): Long =
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        totalDays(birthDate, dateInserted)
    } else {
        totalDays24(birthDate, dateInserted, context)
    }

fun bmi(weight: Float, height: Float): Float {
    val heightMeters = height / 100f
    return weight / (heightMeters * heightMeters)
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateTPA(
    height: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context,
): Float {
    val age = ageInDays(birthDate, dateInserted, context)
    val resId = if (jkAnak == "Laki-Laki") R.raw.tpacowo else R.raw.tpacewe
    return calculateZScore(context, resId, height, defaultValue = -99f) { age == it.toLong() }
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPA(
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context,
): Float {
    val age = ageInDays(birthDate, dateInserted, context)
    val resId = if (jkAnak == "Laki-Laki") R.raw.bbpacowo else R.raw.bbpacewe
    return calculateZScore(context, resId, weight) { age == it.toLong() }
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBMIPA(
    height: Float,
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context,
): Float {
    val age = ageInDays(birthDate, dateInserted, context)
    val resId = if (jkAnak == "Laki-Laki") R.raw.bpacowo else R.raw.bpacewe
    return calculateZScore(context, resId, bmi(weight, height)) { age == it.toLong() }
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBBPT(
    height: Float,
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context,
): Float {
    val months = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        insertedMonths(birthDate, dateInserted)
    } else {
        insertedMonths24(birthDate, dateInserted, context)
    }
    val adjHeight = String.format(Locale.US, "%.1f", height).toFloat()
    val resId = when {
        jkAnak == "Laki-Laki" && months < 25 -> R.raw.bptcowo02
        jkAnak == "Laki-Laki" -> R.raw.bptcowo25
        months < 25 -> R.raw.bptcewe02
        else -> R.raw.bptcewe25
    }
    return calculateZScore(context, resId, weight) { adjHeight == it.toFloat() }
}

fun getValueTMU(value: Float): String = when {
    value < -3.0f -> "Sangat Pendek"
    value in -3.0f..<-2.0f -> "Pendek"
    value in -2.0f..3.0f -> "Normal"
    else -> "Tinggi"
}

fun getValueBBMU(value: Float): String = when {
    value < -3.0f -> "Berat Badan Sangat Kurang"
    value in -3.0f..<-2.0f -> "Berat Badan Kurang"
    value in -2.0f..1.0f -> "Normal"
    else -> "Berisiko Berat Badan Lebih"
}

fun getValueBBMT(value: Float): String = when {
    value < -3.0f -> "Gizi Buruk"
    value in -3.0f..<-2.0f -> "Gizi Kurang"
    value in -2.0f..1.0f -> "Normal"
    value in 1.01f..2.0f -> "Berisiko Gizi Lebih"
    value in 2.01f..3.0f -> "Gizi Lebih"
    else -> "Obesitas"
}

fun getValueIMTMU(value: Float): String = getValueBBMT(value)
