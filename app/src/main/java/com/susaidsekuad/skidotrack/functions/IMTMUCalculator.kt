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
fun calculateBMIMU(
    weight: Float,
    height: Float,
    birthDate: String,
    jkAnak: String,
    jenisUkur: String
): Float {
    val bmi = bmi(weight, height)

    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val median = 13.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 12.2f)
                    } else {
                        (bmi - median) / (bmi - 14.8f)
                    }
                }

                1 -> {
                    val median = 14.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.6f)
                    } else {
                        (bmi - median) / (bmi - 16.3f)
                    }
                }

                2 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.0f)
                    } else {
                        (bmi - median) / (bmi - 17.8f)
                    }
                }

                3 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.5f)
                    } else {
                        (bmi - median) / (bmi - 18.4f)
                    }
                }

                4 -> {
                    val median = 17.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.8f)
                    } else {
                        (bmi - median) / (bmi - 18.7f)
                    }
                }

                5 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.9f)
                    } else {
                        (bmi - median) / (bmi - 18.8f)
                    }
                }

                6 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 16.0f)
                    } else {
                        (bmi - median) / (bmi - 18.8f)
                    }
                }

                7 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 16.0f)
                    } else {
                        (bmi - median) / (bmi - 18.8f)
                    }
                }

                8 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.9f)
                    } else {
                        (bmi - median) / (bmi - 18.6f)
                    }
                }

                9 -> {
                    val median = 17.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.8f)
                    } else {
                        (bmi - median) / (bmi - 18.6f)
                    }
                }

                10 -> {
                    val median = 17.0f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.7f)
                    } else {
                        (bmi - median) / (bmi - 18.5f)
                    }
                }

                11 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.6f)
                    } else {
                        (bmi - median) / (bmi - 18.4f)
                    }
                }

                12 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.5f)
                    } else {
                        (bmi - median) / (bmi - 18.2f)
                    }
                }

                13 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.4f)
                    } else {
                        (bmi - median) / (bmi - 18.1f)
                    }
                }

                14 -> {
                    val median = 16.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.3f)
                    } else {
                        (bmi - median) / (bmi - 18.0f)
                    }
                }

                15 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.2f)
                    } else {
                        (bmi - median) / (bmi - 17.8f)
                    }
                }

                16 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.1f)
                    } else {
                        (bmi - median) / (bmi - 17.7f)
                    }
                }

                17 -> {
                    val median = 16.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.0f)
                    } else {
                        (bmi - median) / (bmi - 17.6f)
                    }
                }

                18 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.9f)
                    } else {
                        (bmi - median) / (bmi - 17.5f)
                    }
                }

                19 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.9f)
                    } else {
                        (bmi - median) / (bmi - 17.4f)
                    }
                }

                20 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.8f)
                    } else {
                        (bmi - median) / (bmi - 17.3f)
                    }
                }

                21 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.7f)
                    } else {
                        (bmi - median) / (bmi - 17.2f)
                    }
                }

                22 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.7f)
                    } else {
                        (bmi - median) / (bmi - 17.2f)
                    }
                }

                23 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.6f)
                    } else {
                        (bmi - median) / (bmi - 17.1f)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 15.7f
                        if (bmi < median) {
                            (bmi - median) / (bmi - 14.6f)
                        } else {
                            (bmi - median) / (bmi - 17.1f)
                        }
                    } else {
                        val median = 16.0f
                        if (bmi < median) {
                            (bmi - median) / (bmi - 14.8f)
                        } else {
                            (bmi - median) / (bmi - 17.3f)
                        }
                    }
                }

                25 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.8f)
                    } else {
                        (bmi - median) / (bmi - 17.3f)
                    }
                }

                26 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.8f)
                    } else {
                        (bmi - median) / (bmi - 17.3f)
                    }
                }

                27 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.7f)
                    } else {
                        (bmi - median) / (bmi - 17.2f)
                    }
                }

                28 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.7f)
                    } else {
                        (bmi - median) / (bmi - 17.2f)
                    }
                }

                29 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.7f)
                    } else {
                        (bmi - median) / (bmi - 17.1f)
                    }
                }

                30 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.6f)
                    } else {
                        (bmi - median) / (bmi - 17.1f)
                    }
                }

                31 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.6f)
                    } else {
                        (bmi - median) / (bmi - 17.1f)
                    }
                }

                32 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.6f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                33 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.5f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                34 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.5f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                35 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.5f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                36 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                37 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                38 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                39 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                40 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                41 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                42 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                43 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                44 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                45 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                46 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                47 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                48 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                49 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                50 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.7f)
                    }
                }

                51 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                52 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                53 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                54 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                55 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                56 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                57 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                58 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                59 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                60 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.6f)
                    }
                }

                else -> {
                    0f
                }
            }
        }

        "Perempuan" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val median = 13.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 12.2f)
                    } else {
                        (bmi - median) / (bmi - 14.6f)
                    }
                }

                1 -> {
                    val median = 14.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.2f)
                    } else {
                        (bmi - median) / (bmi - 16.0f)
                    }
                }

                2 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 17.3f)
                    }
                }

                3 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.9f)
                    } else {
                        (bmi - median) / (bmi - 17.8f)
                    }
                }

                4 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.2f)
                    } else {
                        (bmi - median) / (bmi - 18.3f)
                    }
                }

                5 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.4f)
                    } else {
                        (bmi - median) / (bmi - 18.4f)
                    }
                }

                6 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.5f)
                    } else {
                        (bmi - median) / (bmi - 18.5f)
                    }
                }

                7 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.5f)
                    } else {
                        (bmi - median) / (bmi - 18.5f)
                    }
                }

                8 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.4f)
                    } else {
                        (bmi - median) / (bmi - 18.4f)
                    }
                }

                9 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.3f)
                    } else {
                        (bmi - median) / (bmi - 18.3f)
                    }
                }

                10 -> {
                    val median = 16.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.2f)
                    } else {
                        (bmi - median) / (bmi - 18.2f)
                    }
                }

                11 -> {
                    val median = 16.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.1f)
                    } else {
                        (bmi - median) / (bmi - 18.0f)
                    }
                }

                12 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 15.0f)
                    } else {
                        (bmi - median) / (bmi - 17.9f)
                    }
                }

                13 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.9f)
                    } else {
                        (bmi - median) / (bmi - 17.7f)
                    }
                }

                14 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.8f)
                    } else {
                        (bmi - median) / (bmi - 17.6f)
                    }
                }

                15 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.7f)
                    } else {
                        (bmi - median) / (bmi - 17.5f)
                    }
                }

                16 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.6f)
                    } else {
                        (bmi - median) / (bmi - 17.4f)
                    }
                }

                17 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.5f)
                    } else {
                        (bmi - median) / (bmi - 17.3f)
                    }
                }

                18 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 17.2f)
                    }
                }

                19 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 17.1f)
                    }
                }

                20 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                21 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                22 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                23 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 15.4f
                        if (bmi < median) {
                            (bmi - median) / (bmi - 14.2f)
                        } else {
                            (bmi - median) / (bmi - 16.9f)
                        }
                    } else {
                        val median = 15.7f
                        if (bmi < median) {
                            (bmi - median) / (bmi - 14.4f)
                        } else {
                            (bmi - median) / (bmi - 17.1f)
                        }
                    }
                }

                25 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 17.1f)
                    }
                }

                26 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                27 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.4f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                28 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                29 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 17.0f)
                    }
                }

                30 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                31 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                32 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.3f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                33 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.9f)
                    }
                }

                34 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                35 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                36 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.2f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                37 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                38 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                39 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                40 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                41 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.1f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                42 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                43 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                44 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                45 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                46 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                47 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                48 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 14.0f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                49 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                50 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                51 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                52 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                53 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                54 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                55 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                56 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                57 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                58 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                59 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                60 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (bmi - 13.9f)
                    } else {
                        (bmi - median) / (bmi - 16.8f)
                    }
                }

                else -> {
                    0f
                }
            }
        }

        else -> {
            0f
        }
    }
}