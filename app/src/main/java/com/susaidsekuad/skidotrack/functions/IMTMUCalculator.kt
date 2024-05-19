package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.Period


fun square(number: Float): Float {
    return number * number
}

fun bmi(weight: Float, height: Float): Float {
    return weight / square(height / 100)
}

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBMIMU(weight: Float, height: Float, birthDate: String): Float {
    return bmi(weight, height)/totalMonths(birthDate)
}