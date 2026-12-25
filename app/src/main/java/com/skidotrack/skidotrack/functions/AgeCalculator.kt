package com.skidotrack.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.jakewharton.threetenabp.AndroidThreeTen
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.Period
import java.time.temporal.ChronoUnit
import java.util.Calendar
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
private fun parseDate(date: String, delimiter: String): LocalDate {
    val parts = date.split(delimiter)
    return LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
}

private fun parseDate24(date: String, delimiter: String): org.threeten.bp.LocalDate {
    val parts = date.split(delimiter)
    return org.threeten.bp.LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
}

fun compareDate(dateStr: String): Boolean {
    val date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).parse(dateStr)
        ?: throw IllegalArgumentException("Invalid date format")
    return !date.after(Calendar.getInstance().time)
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateAge(birthDate: String): IntArray {
    val period = Period.between(parseDate(birthDate, "/"), LocalDate.now())
    return intArrayOf(period.years, period.months, period.days)
}

@RequiresApi(Build.VERSION_CODES.O)
fun totalMonths(birthDate: String): Int {
    val period = Period.between(parseDate(birthDate, "/"), LocalDate.now())
    return period.years * 12 + period.months
}

@RequiresApi(Build.VERSION_CODES.O)
fun totalDays(birthDate: String, dateInserted: String): Long =
    ChronoUnit.DAYS.between(parseDate(birthDate, "/"), parseDate(dateInserted, "-"))

@RequiresApi(Build.VERSION_CODES.O)
fun insertedMonths(birthDate: String, insertDateString: String): Int {
    val period = Period.between(parseDate(birthDate, "/"), parseDate(insertDateString, "-"))
    return period.years * 12 + period.months
}

fun calculateAge24(birthDate: String, context: Context): IntArray {
    AndroidThreeTen.init(context)
    val period = org.threeten.bp.Period.between(parseDate24(birthDate, "/"), org.threeten.bp.LocalDate.now())
    return intArrayOf(period.years, period.months, period.days)
}

fun totalMonths24(birthDate: String, context: Context): Int {
    AndroidThreeTen.init(context)
    val period = org.threeten.bp.Period.between(parseDate24(birthDate, "/"), org.threeten.bp.LocalDate.now())
    return period.years * 12 + period.months
}

fun totalDays24(birthDate: String, dateInserted: String, context: Context): Long {
    AndroidThreeTen.init(context)
    return org.threeten.bp.temporal.ChronoUnit.DAYS.between(
        parseDate24(birthDate, "/"),
        parseDate24(dateInserted, "-")
    )
}

fun insertedMonths24(birthDate: String, insertDateString: String, context: Context): Int {
    AndroidThreeTen.init(context)
    val period = org.threeten.bp.Period.between(
        parseDate24(birthDate, "/"),
        parseDate24(insertDateString, "-")
    )
    return period.years * 12 + period.months
}
