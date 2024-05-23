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
                        (bmi - median) / (12.2f - bmi)
                    } else {
                        (bmi - median) / (14.8f - bmi)
                    }
                }

                1 -> {
                    val median = 14.9f
                    if (bmi < median) {
                        (bmi - median) / (13.6f - bmi)
                    } else {
                        (bmi - median) / (16.3f - bmi)
                    }
                }

                2 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (15.0f - bmi)
                    } else {
                        (bmi - median) / (17.8f - bmi)
                    }
                }

                3 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (15.5f - bmi)
                    } else {
                        (bmi - median) / (18.4f - bmi)
                    }
                }

                4 -> {
                    val median = 17.2f
                    if (bmi < median) {
                        (bmi - median) / (15.8f - bmi)
                    } else {
                        (bmi - median) / (18.7f - bmi)
                    }
                }

                5 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (15.9f - bmi)
                    } else {
                        (bmi - median) / (18.8f - bmi)
                    }
                }

                6 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (16.0f - bmi)
                    } else {
                        (bmi - median) / (18.8f - bmi)
                    }
                }

                7 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (16.0f - bmi)
                    } else {
                        (bmi - median) / (18.8f - bmi)
                    }
                }

                8 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (15.9f - bmi)
                    } else {
                        (bmi - median) / (18.6f - bmi)
                    }
                }

                9 -> {
                    val median = 17.2f
                    if (bmi < median) {
                        (bmi - median) / (15.8f - bmi)
                    } else {
                        (bmi - median) / (18.6f - bmi)
                    }
                }

                10 -> {
                    val median = 17.0f
                    if (bmi < median) {
                        (bmi - median) / (15.7f - bmi)
                    } else {
                        (bmi - median) / (18.5f - bmi)
                    }
                }

                11 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (15.6f - bmi)
                    } else {
                        (bmi - median) / (18.4f - bmi)
                    }
                }

                12 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (15.5f - bmi)
                    } else {
                        (bmi - median) / (18.2f - bmi)
                    }
                }

                13 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (15.4f - bmi)
                    } else {
                        (bmi - median) / (18.1f - bmi)
                    }
                }

                14 -> {
                    val median = 16.6f
                    if (bmi < median) {
                        (bmi - median) / (15.3f - bmi)
                    } else {
                        (bmi - median) / (18.0f - bmi)
                    }
                }

                15 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (15.2f - bmi)
                    } else {
                        (bmi - median) / (17.8f - bmi)
                    }
                }

                16 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (15.1f - bmi)
                    } else {
                        (bmi - median) / (17.7f - bmi)
                    }
                }

                17 -> {
                    val median = 16.2f
                    if (bmi < median) {
                        (bmi - median) / (15.0f - bmi)
                    } else {
                        (bmi - median) / (17.6f - bmi)
                    }
                }

                18 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (14.9f - bmi)
                    } else {
                        (bmi - median) / (17.5f - bmi)
                    }
                }

                19 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (14.9f - bmi)
                    } else {
                        (bmi - median) / (17.4f - bmi)
                    }
                }

                20 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (14.8f - bmi)
                    } else {
                        (bmi - median) / (17.3f - bmi)
                    }
                }

                21 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (14.7f - bmi)
                    } else {
                        (bmi - median) / (17.2f - bmi)
                    }
                }

                22 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.7f - bmi)
                    } else {
                        (bmi - median) / (17.2f - bmi)
                    }
                }

                23 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.6f - bmi)
                    } else {
                        (bmi - median) / (17.1f - bmi)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 15.7f
                        if (bmi < median) {
                            (bmi - median) / (14.6f - bmi)
                        } else {
                            (bmi - median) / (17.1f - bmi)
                        }
                    } else {
                        val median = 16.0f
                        if (bmi < median) {
                            (bmi - median) / (14.8f - bmi)
                        } else {
                            (bmi - median) / (17.3f - bmi)
                        }
                    }
                }

                25 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (14.8f - bmi)
                    } else {
                        (bmi - median) / (17.3f - bmi)
                    }
                }

                26 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (14.8f - bmi)
                    } else {
                        (bmi - median) / (17.3f - bmi)
                    }
                }

                27 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (14.7f - bmi)
                    } else {
                        (bmi - median) / (17.2f - bmi)
                    }
                }

                28 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (14.7f - bmi)
                    } else {
                        (bmi - median) / (17.2f - bmi)
                    }
                }

                29 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.7f - bmi)
                    } else {
                        (bmi - median) / (17.1f - bmi)
                    }
                }

                30 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.6f - bmi)
                    } else {
                        (bmi - median) / (17.1f - bmi)
                    }
                }

                31 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.6f - bmi)
                    } else {
                        (bmi - median) / (17.1f - bmi)
                    }
                }

                32 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (14.6f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                33 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (14.5f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                34 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (14.5f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                35 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.5f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                36 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                37 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                38 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                39 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                40 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                41 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                42 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                43 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                44 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                45 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                46 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                47 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                48 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                49 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                50 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.7f - bmi)
                    }
                }

                51 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                52 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                53 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                54 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                55 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                56 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                57 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                58 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                59 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
                    }
                }

                60 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.6f - bmi)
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
                        (bmi - median) / (12.2f - bmi)
                    } else {
                        (bmi - median) / (14.6f - bmi)
                    }
                }

                1 -> {
                    val median = 14.6f
                    if (bmi < median) {
                        (bmi - median) / (13.2f - bmi)
                    } else {
                        (bmi - median) / (16.0f - bmi)
                    }
                }

                2 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (17.3f - bmi)
                    }
                }

                3 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (14.9f - bmi)
                    } else {
                        (bmi - median) / (17.8f - bmi)
                    }
                }

                4 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (15.2f - bmi)
                    } else {
                        (bmi - median) / (18.3f - bmi)
                    }
                }

                5 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (15.4f - bmi)
                    } else {
                        (bmi - median) / (18.4f - bmi)
                    }
                }

                6 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (15.5f - bmi)
                    } else {
                        (bmi - median) / (18.5f - bmi)
                    }
                }

                7 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (15.5f - bmi)
                    } else {
                        (bmi - median) / (18.5f - bmi)
                    }
                }

                8 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (15.4f - bmi)
                    } else {
                        (bmi - median) / (18.4f - bmi)
                    }
                }

                9 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (15.3f - bmi)
                    } else {
                        (bmi - median) / (18.3f - bmi)
                    }
                }

                10 -> {
                    val median = 16.6f
                    if (bmi < median) {
                        (bmi - median) / (15.2f - bmi)
                    } else {
                        (bmi - median) / (18.2f - bmi)
                    }
                }

                11 -> {
                    val median = 16.5f
                    if (bmi < median) {
                        (bmi - median) / (15.1f - bmi)
                    } else {
                        (bmi - median) / (18.0f - bmi)
                    }
                }

                12 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (15.0f - bmi)
                    } else {
                        (bmi - median) / (17.9f - bmi)
                    }
                }

                13 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (14.9f - bmi)
                    } else {
                        (bmi - median) / (17.7f - bmi)
                    }
                }

                14 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (14.8f - bmi)
                    } else {
                        (bmi - median) / (17.6f - bmi)
                    }
                }

                15 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (14.7f - bmi)
                    } else {
                        (bmi - median) / (17.5f - bmi)
                    }
                }

                16 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (14.6f - bmi)
                    } else {
                        (bmi - median) / (17.4f - bmi)
                    }
                }

                17 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (14.5f - bmi)
                    } else {
                        (bmi - median) / (17.3f - bmi)
                    }
                }

                18 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (17.2f - bmi)
                    }
                }

                19 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (17.1f - bmi)
                    }
                }

                20 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                21 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                22 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                23 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 15.4f
                        if (bmi < median) {
                            (bmi - median) / (14.2f - bmi)
                        } else {
                            (bmi - median) / (16.9f - bmi)
                        }
                    } else {
                        val median = 15.7f
                        if (bmi < median) {
                            (bmi - median) / (14.4f - bmi)
                        } else {
                            (bmi - median) / (17.1f - bmi)
                        }
                    }
                }

                25 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (17.1f - bmi)
                    }
                }

                26 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                27 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.4f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                28 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                29 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (17.0f - bmi)
                    }
                }

                30 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                31 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                32 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.3f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                33 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.9f - bmi)
                    }
                }

                34 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                35 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                36 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.2f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                37 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                38 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                39 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                40 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                41 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.1f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                42 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                43 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                44 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                45 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                46 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                47 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                48 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (14.0f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                49 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                50 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                51 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                52 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                53 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                54 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                55 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                56 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                57 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                58 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                59 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
                    }
                }

                60 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (13.9f - bmi)
                    } else {
                        (bmi - median) / (16.8f - bmi)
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