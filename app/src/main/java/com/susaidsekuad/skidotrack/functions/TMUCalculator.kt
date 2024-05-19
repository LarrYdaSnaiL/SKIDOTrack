package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi


@RequiresApi(Build.VERSION_CODES.O)
fun calculateTPU(height: Float, birthDate: String): Float {
    return height/totalMonths(birthDate)
}