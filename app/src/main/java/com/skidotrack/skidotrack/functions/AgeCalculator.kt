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
fun totalDays(birthDate: String, dateInserted: String): Long {
    val parts = birthDate.split("/")
    val parsedBirthDate = LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())

    val partsInserted = dateInserted.split("-")
    val parsedInsertedDate =
        LocalDate.of(partsInserted[2].toInt(), partsInserted[1].toInt(), partsInserted[0].toInt())

    return ChronoUnit.DAYS.between(parsedBirthDate, parsedInsertedDate)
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

fun calculateAge24(birthDate: String, context: Context): IntArray {
    AndroidThreeTen.init(context)
    val parts = birthDate.split("/")
    val parsedBirthDate =
        org.threeten.bp.LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
    val currentDate = org.threeten.bp.LocalDate.now()
    val period = org.threeten.bp.Period.between(parsedBirthDate, currentDate)
    val years = period.years
    val months = period.months
    val days = period.days
    return intArrayOf(years, months, days)
}

fun totalMonths24(birthDate: String, context: Context): Int {
    AndroidThreeTen.init(context)
    val parts = birthDate.split("/")
    val parsedBirthDate =
        org.threeten.bp.LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())
    val currentDate = org.threeten.bp.LocalDate.now()
    val period = org.threeten.bp.Period.between(parsedBirthDate, currentDate)
    val yearsInMonths = period.years * 12
    val months = period.months
    return yearsInMonths + months
}

fun totalDays24(birthDate: String, dateInserted: String, context: Context): Long {
    AndroidThreeTen.init(context)
    val parts = birthDate.split("/")
    val parsedBirthDate =
        org.threeten.bp.LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())

    val partsInserted = dateInserted.split("-")
    val parsedInsertedDate =
        org.threeten.bp.LocalDate.of(
            partsInserted[2].toInt(),
            partsInserted[1].toInt(),
            partsInserted[0].toInt()
        )

    return org.threeten.bp.temporal.ChronoUnit.DAYS.between(parsedBirthDate, parsedInsertedDate)
}

fun insertedMonths24(birthDate: String, insertDateString: String, context: Context): Int {
    AndroidThreeTen.init(context)
    val parts = birthDate.split("/")
    val parsedBirthDate =
        org.threeten.bp.LocalDate.of(parts[2].toInt(), parts[1].toInt(), parts[0].toInt())

    val insertDateParts = insertDateString.split("-")
    val parsedInsertDate = org.threeten.bp.LocalDate.of(
        insertDateParts[2].toInt(),
        insertDateParts[1].toInt(),
        insertDateParts[0].toInt()
    )

    val period = org.threeten.bp.Period.between(parsedBirthDate, parsedInsertDate)
    val yearsInMonths = period.years * 12
    val months = period.months
    return yearsInMonths + months
}