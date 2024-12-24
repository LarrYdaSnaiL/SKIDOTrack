package com.skidotrack.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.skidotrack.skidotrack.R

data class FormulaTester(
    val col0: String,
    val col7: String,
    val col8: String,
    val col9: String
)

@RequiresApi(Build.VERSION_CODES.O)
fun calculateTPA(
    height: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context
): Float {
    val age = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        totalDays(birthDate, dateInserted)
    } else {
        totalDays24(birthDate, dateInserted, context)
    }

    var number = -99f

    if (jkAnak == "Laki-Laki") {
        val data = readCsvAndSetColumns(context, R.raw.tpacowo)

        for (item in data) {
            if (age == item.col0.toLong()) {
                val median = item.col8.toFloat()
                number = if (height < median) {
                    (height - median) / (median - item.col7.toFloat())
                } else {
                    (height - median) / (item.col9.toFloat() - median)
                }
            }
        }
    } else {
        val data = readCsvAndSetColumns(context, R.raw.tpacewe)

        for (item in data) {
            if (age == item.col0.toLong()) {
                val median = item.col8.toFloat()
                number = if (height < median) {
                    (height - median) / (median - item.col7.toFloat())
                } else {
                    (height - median) / (item.col9.toFloat() - median)
                }
            }
        }
    }

    val rounded = String.format("%.2f", number)

    if (rounded.contains(",")) {
        return rounded.replace(",", ".").toFloat()
    }

    return rounded.toFloat()
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPA(
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context
): Float {
    val age = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        totalDays(birthDate, dateInserted)
    } else {
        totalDays24(birthDate, dateInserted, context)
    }

    var number = 0f

    if (jkAnak == "Laki-Laki") {
        val data = readCsvAndSetColumns(context, R.raw.bbpacowo)

        for (item in data) {
            if (age == item.col0.toLong()) {
                val median = item.col8.toFloat()
                number = if (weight < median) {
                    (weight - median) / (median - item.col7.toFloat())
                } else {
                    (weight - median) / (item.col9.toFloat() - median)
                }
            }
        }
    } else {
        val data = readCsvAndSetColumns(context, R.raw.bbpacewe)

        for (item in data) {
            if (age == item.col0.toLong()) {
                val median = item.col8.toFloat()
                number = if (weight < median) {
                    (weight - median) / (median - item.col7.toFloat())
                } else {
                    (weight - median) / (item.col9.toFloat() - median)
                }
            }
        }
    }

    val rounded = String.format("%.2f", number)

    if (rounded.contains(",")) {
        return rounded.replace(",", ".").toFloat()
    }

    return rounded.toFloat()
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBMIPA(
    height: Float,
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context
): Float {
    val age = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        totalDays(birthDate, dateInserted)
    } else {
        totalDays24(birthDate, dateInserted, context)
    }
    val bmi = bmi(weight, height)

    var number = 0f

    if (jkAnak == "Laki-Laki") {
        val data = readCsvAndSetColumns(context, R.raw.bpacowo)

        for (item in data) {
            if (age == item.col0.toLong()) {
                val median = item.col8.toFloat()
                number = if (bmi < median) {
                    (bmi - median) / (median - item.col7.toFloat())
                } else {
                    (bmi - median) / (item.col9.toFloat() - median)
                }
            }
        }
    } else {
        val data = readCsvAndSetColumns(context, R.raw.bpacewe)

        for (item in data) {
            if (age == item.col0.toLong()) {
                val median = item.col8.toFloat()
                number = if (bmi < median) {
                    (bmi - median) / (median - item.col7.toFloat())
                } else {
                    (bmi - median) / (item.col9.toFloat() - median)
                }
            }
        }
    }

    val rounded = String.format("%.2f", number)

    if (rounded.contains(",")) {
        return rounded.replace(",", ".").toFloat()
    }

    return rounded.toFloat()
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBBPT(
    height: Float,
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context
): Float {
    val totalMonths = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        insertedMonths(birthDate, dateInserted)
    } else {
        insertedMonths24(birthDate, dateInserted, context)
    }
    val adjHeight = String.format("%.1f", height).toFloat()

    var number = 0f

    if (jkAnak == "Laki-Laki") {
        if (totalMonths < 25) {
            val data = readCsvAndSetColumns(context, R.raw.bptcowo02)

            for (item in data) {
                if (adjHeight == item.col0.toFloat()) {
                    val median = item.col8.toFloat()
                    number = if (weight < median) {
                        (weight - median) / (median - item.col7.toFloat())
                    } else {
                        (weight - median) / (item.col9.toFloat() - median)
                    }
                }
            }
        } else {
            val data = readCsvAndSetColumns(context, R.raw.bptcowo25)

            for (item in data) {
                if (adjHeight == item.col0.toFloat()) {
                    val median = item.col8.toFloat()
                    number = if (weight < median) {
                        (weight - median) / (median - item.col7.toFloat())
                    } else {
                        (weight - median) / (item.col9.toFloat() - median)
                    }
                }
            }
        }
    } else {
        if (totalMonths < 25) {
            val data = readCsvAndSetColumns(context, R.raw.bptcewe02)

            for (item in data) {
                if (adjHeight == item.col0.toFloat()) {
                    val median = item.col8.toFloat()
                    number = if (weight < median) {
                        (weight - median) / (median - item.col7.toFloat())
                    } else {
                        (weight - median) / (item.col9.toFloat() - median)
                    }
                }
            }
        } else {
            val data = readCsvAndSetColumns(context, R.raw.bptcewe25)

            for (item in data) {
                if (adjHeight == item.col0.toFloat()) {
                    val median = item.col8.toFloat()
                    number = if (weight < median) {
                        (weight - median) / (median - item.col7.toFloat())
                    } else {
                        (weight - median) / (item.col9.toFloat() - median)
                    }
                }
            }
        }
    }

    val rounded = String.format("%.2f", number)

    if (rounded.contains(",")) {
        return rounded.replace(",", ".").toFloat()
    }

    return rounded.toFloat()
}