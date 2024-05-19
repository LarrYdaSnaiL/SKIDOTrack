package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.Period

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