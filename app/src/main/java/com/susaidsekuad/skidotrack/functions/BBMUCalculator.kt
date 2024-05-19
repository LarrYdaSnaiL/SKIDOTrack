package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPU(weight: Float, birthDate: String): Float {
    return when (totalMonths(birthDate)) {
        0 -> {
            val median = 3.3f
            if (weight < median) {
                (weight - median) / (weight - 2.9f)
            } else {
                (weight - median) / (weight - 3.9f)
            }
        }

        1 -> {
            val median = 4.6f
            if (weight < median) {
                (weight - median) / (weight - 4.1f)
            } else {
                (weight - median) / (weight - 5.1f)
            }
        }

        else -> {
            0f
        }
    }
}