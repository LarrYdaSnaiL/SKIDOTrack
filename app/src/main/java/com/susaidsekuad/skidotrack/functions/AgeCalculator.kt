package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.Period
import java.util.Calendar
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun calculateAge(birthDate: String): IntArray {
    val parts = birthDate.split("/")
    val parsedBirthDate = LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
    val currentDate = LocalDate.now()
    val period = Period.between(parsedBirthDate, currentDate)
    val years = period.years
    val months = period.months
    val days = period.days
    return intArrayOf(years, months, days)
}

fun compareDate(dateStr: String): Boolean {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val date = dateFormat.parse(dateStr)
    val currentDate = Calendar.getInstance().time

    if (date != null) {
        // Return true if date is not after currentDate
        return !date.after(currentDate)
    } else {
        throw IllegalArgumentException("Invalid date format")
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun totalMonths(birthDate: String): Int {
    val parts = birthDate.split("/")
    val parsedBirthDate = LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
    val currentDate = LocalDate.now()
    val period = Period.between(parsedBirthDate, currentDate)
    val yearsInMonths = period.years * 12
    val months = period.months
    return yearsInMonths + months
}

@RequiresApi(Build.VERSION_CODES.O)
fun insertedMonths(birthDate: String, insertDateString: String): Int {
    val parts = birthDate.split("/")
    val parsedBirthDate = LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())

    val insertDateParts = insertDateString.split("-")
    val parsedInsertDate = LocalDate.of(
        insertDateParts[2].toInt(),
        insertDateParts[1].toInt(),
        insertDateParts[0].toInt()
    )

    val period = Period.between(parsedBirthDate, parsedInsertDate)
    val yearsInMonths = period.years * 12
    val months = period.months
    return yearsInMonths + months
}