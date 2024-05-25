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

@RequiresApi(Build.VERSION_CODES.O)
fun rangeIMTPU(value: Float, birthDate: String, jkAnak: String): String {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val m3SD = 10.2f
                    val m2SD = 11.1f
                    val m1SD = 12.2f
                    val median = 13.4f
                    val p1SD = 14.8f
                    val p2SD = 16.3f
                    val p3SD = 18.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                1 -> {
                    val m3SD = 11.3f
                    val m2SD = 12.4f
                    val m1SD = 13.6f
                    val median = 14.9f
                    val p1SD = 16.3f
                    val p2SD = 17.8f
                    val p3SD = 19.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                2 -> {
                    val m3SD = 12.5f
                    val m2SD = 13.7f
                    val m1SD = 15.0f
                    val median = 16.3f
                    val p1SD = 17.8f
                    val p2SD = 19.4f
                    val p3SD = 21.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                3 -> {
                    val m3SD = 13.1f
                    val m2SD = 14.3f
                    val m1SD = 15.5f
                    val median = 16.9f
                    val p1SD = 18.4f
                    val p2SD = 20.0f
                    val p3SD = 21.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                4 -> {
                    val m3SD = 13.4f
                    val m2SD = 14.5f
                    val m1SD = 15.8f
                    val median = 17.2f
                    val p1SD = 18.7f
                    val p2SD = 20.3f
                    val p3SD = 22.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                5 -> {
                    val m3SD = 13.5f
                    val m2SD = 14.7f
                    val m1SD = 15.9f
                    val median = 17.3f
                    val p1SD = 18.8f
                    val p2SD = 20.5f
                    val p3SD = 22.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                6 -> {
                    val m3SD = 13.6f
                    val m2SD = 14.7f
                    val m1SD = 16.0f
                    val median = 17.3f
                    val p1SD = 18.8f
                    val p2SD = 20.5f
                    val p3SD = 22.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                7 -> {
                    val m3SD = 13.7f
                    val m2SD = 14.8f
                    val m1SD = 16.0f
                    val median = 17.3f
                    val p1SD = 18.8f
                    val p2SD = 20.5f
                    val p3SD = 22.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                8 -> {
                    val m3SD = 13.6f
                    val m2SD = 14.7f
                    val m1SD = 15.9f
                    val median = 17.3f
                    val p1SD = 18.7f
                    val p2SD = 20.4f
                    val p3SD = 22.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                9 -> {
                    val m3SD = 13.6f
                    val m2SD = 14.7f
                    val m1SD = 15.8f
                    val median = 17.2f
                    val p1SD = 18.6f
                    val p2SD = 20.3f
                    val p3SD = 22.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                10 -> {
                    val m3SD = 13.5f
                    val m2SD = 14.6f
                    val m1SD = 15.7f
                    val median = 17.0f
                    val p1SD = 18.5f
                    val p2SD = 20.1f
                    val p3SD = 22.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                11 -> {
                    val m3SD = 13.4f
                    val m2SD = 14.5f
                    val m1SD = 15.6f
                    val median = 16.9f
                    val p1SD = 18.4f
                    val p2SD = 20.0f
                    val p3SD = 21.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                12 -> {
                    val m3SD = 13.4f
                    val m2SD = 14.4f
                    val m1SD = 15.5f
                    val median = 16.8f
                    val p1SD = 18.2f
                    val p2SD = 19.8f
                    val p3SD = 21.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                13 -> {
                    val m3SD = 13.3f
                    val m2SD = 14.3f
                    val m1SD = 15.4f
                    val median = 16.7f
                    val p1SD = 18.1f
                    val p2SD = 19.7f
                    val p3SD = 21.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                14 -> {
                    val m3SD = 13.2f
                    val m2SD = 14.2f
                    val m1SD = 15.3f
                    val median = 16.6f
                    val p1SD = 18.0f
                    val p2SD = 19.5f
                    val p3SD = 21.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                15 -> {
                    val m3SD = 13.1f
                    val m2SD = 14.1f
                    val m1SD = 15.2f
                    val median = 16.4f
                    val p1SD = 17.8f
                    val p2SD = 19.4f
                    val p3SD = 21.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                16 -> {
                    val m3SD = 13.1f
                    val m2SD = 14.0f
                    val m1SD = 15.1f
                    val median = 16.3f
                    val p1SD = 17.7f
                    val p2SD = 19.3f
                    val p3SD = 21.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                17 -> {
                    val m3SD = 13.0f
                    val m2SD = 13.9f
                    val m1SD = 15.0f
                    val median = 16.2f
                    val p1SD = 17.6f
                    val p2SD = 19.1f
                    val p3SD = 20.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                18 -> {
                    val m3SD = 12.9f
                    val m2SD = 13.9f
                    val m1SD = 14.9f
                    val median = 16.1f
                    val p1SD = 17.5f
                    val p2SD = 19.0f
                    val p3SD = 20.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                19 -> {
                    val m3SD = 12.9f
                    val m2SD = 13.8f
                    val m1SD = 14.9f
                    val median = 16.1f
                    val p1SD = 17.4f
                    val p2SD = 18.9f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                20 -> {
                    val m3SD = 12.8f
                    val m2SD = 13.7f
                    val m1SD = 14.8f
                    val median = 16.0f
                    val p1SD = 17.3f
                    val p2SD = 18.8f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                21 -> {
                    val m3SD = 12.8f
                    val m2SD = 13.7f
                    val m1SD = 14.7f
                    val median = 15.9f
                    val p1SD = 17.2f
                    val p2SD = 18.7f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                22 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.6f
                    val m1SD = 14.7f
                    val median = 15.8f
                    val p1SD = 17.2f
                    val p2SD = 18.7f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                23 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.6f
                    val m1SD = 14.6f
                    val median = 15.8f
                    val p1SD = 17.1f
                    val p2SD = 18.6f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                //ini yang terlentang aja, yang berdiri engga
                24 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.6f
                    val m1SD = 14.6f
                    val median = 15.7f
                    val p1SD = 17.0f
                    val p2SD = 18.5f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                25 -> {
                    val m3SD = 12.8f
                    val m2SD = 13.8f
                    val m1SD = 14.8f
                    val median = 16.0f
                    val p1SD = 17.3f
                    val p2SD = 18.8f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                26 -> {
                    val m3SD = 12.8f
                    val m2SD = 13.7f
                    val m1SD = 14.8f
                    val median = 15.9f
                    val p1SD = 17.3f
                    val p2SD = 18.8f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                27 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.7f
                    val m1SD = 14.7f
                    val median = 15.9f
                    val p1SD = 17.2f
                    val p2SD = 18.7f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                28 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.6f
                    val m1SD = 14.7f
                    val median = 15.9f
                    val p1SD = 17.2f
                    val p2SD = 18.7f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                29 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.6f
                    val m1SD = 14.7f
                    val median = 15.8f
                    val p1SD = 17.1f
                    val p2SD = 18.6f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                30 -> {
                    val m3SD = 12.6f
                    val m2SD = 13.6f
                    val m1SD = 14.6f
                    val median = 15.8f
                    val p1SD = 17.1f
                    val p2SD = 18.6f
                    val p3SD = 20.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                31 -> {
                    val m3SD = 12.6f
                    val m2SD = 13.5f
                    val m1SD = 14.6f
                    val median = 15.8f
                    val p1SD = 17.1f
                    val p2SD = 18.5f
                    val p3SD = 20.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                32 -> {
                    val m3SD = 12.5f
                    val m2SD = 13.5f
                    val m1SD = 14.6f
                    val median = 15.7f
                    val p1SD = 17.0f
                    val p2SD = 18.5f
                    val p3SD = 20.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                33 -> {
                    val m3SD = 12.5f
                    val m2SD = 13.5f
                    val m1SD = 14.5f
                    val median = 15.7f
                    val p1SD = 17.0f
                    val p2SD = 18.5f
                    val p3SD = 20.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                34 -> {
                    val m3SD = 12.5f
                    val m2SD = 13.4f
                    val m1SD = 14.5f
                    val median = 15.7f
                    val p1SD = 17.0f
                    val p2SD = 18.4f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                35 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.4f
                    val m1SD = 14.5f
                    val median = 15.6f
                    val p1SD = 16.9f
                    val p2SD = 18.4f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                36 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.4f
                    val m1SD = 14.4f
                    val median = 15.6f
                    val p1SD = 16.9f
                    val p2SD = 18.4f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                37 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.6f
                    val p1SD = 16.9f
                    val p2SD = 18.3f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                38 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.5f
                    val p1SD = 16.8f
                    val p2SD = 18.3f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                39 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 16.8f
                    val p2SD = 18.3f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                40 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 16.8f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                41 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 16.8f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                42 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.2f
                    val p3SD = 19.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                43 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                44 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                45 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                46 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                47 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.3f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                48 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                49 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                50 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.7f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                51 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                52 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                53 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                54 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                55 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.0f
                    val median = 15.2f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                56 -> {
                    val m3SD = 12.0f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.2f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 20.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                57 -> {
                    val m3SD = 12.0f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.2f
                    val p1SD = 16.6f
                    val p2SD = 18.2f
                    val p3SD = 20.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                58 -> {
                    val m3SD = 12.0f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.2f
                    val p1SD = 16.6f
                    val p2SD = 18.3f
                    val p3SD = 20.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                59 -> {
                    val m3SD = 12.0f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.2f
                    val p1SD = 16.6f
                    val p2SD = 18.3f
                    val p3SD = 20.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                60 -> {
                    val m3SD = 12.0f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.2f
                    val p1SD = 16.6f
                    val p2SD = 18.3f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                else -> {
                    "Tidak Diketahui"
                }
            }
        }

        "Perempuan" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val m3SD = 10.1f
                    val m2SD = 11.1f
                    val m1SD = 12.2f
                    val median = 13.3f
                    val p1SD = 14.6f
                    val p2SD = 16.1f
                    val p3SD = 17.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                1 -> {
                    val m3SD = 10.8f
                    val m2SD = 12.0f
                    val m1SD = 13.2f
                    val median = 14.6f
                    val p1SD = 16.0f
                    val p2SD = 17.5f
                    val p3SD = 19.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                2 -> {
                    val m3SD = 11.8f
                    val m2SD = 13.0f
                    val m1SD = 14.3f
                    val median = 15.8f
                    val p1SD = 17.3f
                    val p2SD = 19.0f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                3 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.6f
                    val m1SD = 14.9f
                    val median = 16.4f
                    val p1SD = 17.9f
                    val p2SD = 19.7f
                    val p3SD = 21.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                4 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.9f
                    val m1SD = 15.2f
                    val median = 16.7f
                    val p1SD = 18.3f
                    val p2SD = 20.0f
                    val p3SD = 22.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                5 -> {
                    val m3SD = 12.9f
                    val m2SD = 14.1f
                    val m1SD = 15.4f
                    val median = 16.8f
                    val p1SD = 18.4f
                    val p2SD = 20.2f
                    val p3SD = 22.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                6 -> {
                    val m3SD = 13.0f
                    val m2SD = 14.1f
                    val m1SD = 15.5f
                    val median = 16.9f
                    val p1SD = 18.5f
                    val p2SD = 20.3f
                    val p3SD = 22.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                7 -> {
                    val m3SD = 13.0f
                    val m2SD = 14.2f
                    val m1SD = 15.5f
                    val median = 16.9f
                    val p1SD = 18.5f
                    val p2SD = 20.3f
                    val p3SD = 22.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                8 -> {
                    val m3SD = 13.0f
                    val m2SD = 14.1f
                    val m1SD = 15.4f
                    val median = 16.8f
                    val p1SD = 18.4f
                    val p2SD = 20.2f
                    val p3SD = 22.2f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                9 -> {
                    val m3SD = 12.9f
                    val m2SD = 14.1f
                    val m1SD = 15.3f
                    val median = 16.7f
                    val p1SD = 18.3f
                    val p2SD = 20.1f
                    val p3SD = 22.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                10 -> {
                    val m3SD = 12.9f
                    val m2SD = 14.0f
                    val m1SD = 15.2f
                    val median = 16.6f
                    val p1SD = 18.2f
                    val p2SD = 19.9f
                    val p3SD = 21.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                11 -> {
                    val m3SD = 12.8f
                    val m2SD = 13.9f
                    val m1SD = 15.1f
                    val median = 16.5f
                    val p1SD = 18.0f
                    val p2SD = 19.8f
                    val p3SD = 21.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                12 -> {
                    val m3SD = 12.7f
                    val m2SD = 13.8f
                    val m1SD = 15.0f
                    val median = 16.4f
                    val p1SD = 17.9f
                    val p2SD = 19.6f
                    val p3SD = 21.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                13 -> {
                    val m3SD = 12.6f
                    val m2SD = 13.7f
                    val m1SD = 14.9f
                    val median = 16.2f
                    val p1SD = 17.7f
                    val p2SD = 19.5f
                    val p3SD = 21.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                14 -> {
                    val m3SD = 12.6f
                    val m2SD = 13.6f
                    val m1SD = 14.8f
                    val median = 16.1f
                    val p1SD = 17.6f
                    val p2SD = 19.3f
                    val p3SD = 21.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                15 -> {
                    val m3SD = 12.5f
                    val m2SD = 13.5f
                    val m1SD = 14.7f
                    val median = 16.0f
                    val p1SD = 17.5f
                    val p2SD = 19.2f
                    val p3SD = 21.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                16 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.5f
                    val m1SD = 14.6f
                    val median = 15.9f
                    val p1SD = 17.4f
                    val p2SD = 19.1f
                    val p3SD = 21.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                17 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.4f
                    val m1SD = 14.5f
                    val median = 15.8f
                    val p1SD = 17.3f
                    val p2SD = 18.9f
                    val p3SD = 20.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                18 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.7f
                    val p1SD = 17.2f
                    val p2SD = 18.8f
                    val p3SD = 20.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                19 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.7f
                    val p1SD = 17.1f
                    val p2SD = 18.8f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                20 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.6f
                    val p1SD = 17.0f
                    val p2SD = 18.7f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                21 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 17.0f
                    val p2SD = 18.6f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                22 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.5f
                    val p1SD = 16.9f
                    val p2SD = 18.5f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                23 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.9f
                    val p2SD = 18.5f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                24 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                25 -> {
                    val m3SD = 12.4f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.7f
                    val p1SD = 17.1f
                    val p2SD = 18.7f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                26 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.6f
                    val p1SD = 17.0f
                    val p2SD = 18.7f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                27 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.4f
                    val median = 15.6f
                    val p1SD = 17.0f
                    val p2SD = 18.6f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                28 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.3f
                    val m1SD = 14.3f
                    val median = 15.6f
                    val p1SD = 17.0f
                    val p2SD = 18.6f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                29 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.6f
                    val p1SD = 17.0f
                    val p2SD = 18.6f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                30 -> {
                    val m3SD = 12.3f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 16.9f
                    val p2SD = 18.5f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                31 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 16.9f
                    val p2SD = 18.5f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                32 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.2f
                    val m1SD = 14.3f
                    val median = 15.5f
                    val p1SD = 16.9f
                    val p2SD = 18.5f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                33 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                34 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                35 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                36 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                37 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.1f
                    val m1SD = 14.2f
                    val median = 15.4f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                38 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                39 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                40 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                41 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.0f
                    val m1SD = 14.1f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                42 -> {
                    val m3SD = 12.0f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                43 -> {
                    val m3SD = 11.9f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.4f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                44 -> {
                    val m3SD = 11.9f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                45 -> {
                    val m3SD = 11.9f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                46 -> {
                    val m3SD = 11.9f
                    val m2SD = 12.9f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                47 -> {
                    val m3SD = 11.8f
                    val m2SD = 12.8f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.5f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                48 -> {
                    val m3SD = 11.8f
                    val m2SD = 12.8f
                    val m1SD = 14.0f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                49 -> {
                    val m3SD = 11.8f
                    val m2SD = 12.8f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.5f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                50 -> {
                    val m3SD = 11.8f
                    val m2SD = 12.8f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.6f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                51 -> {
                    val m3SD = 11.8f
                    val m2SD = 12.8f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.6f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                52 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.8f
                    val m1SD = 13.9f
                    val median = 15.2f
                    val p1SD = 16.8f
                    val p2SD = 18.6f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                53 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.6f
                    val p3SD = 20.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                54 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.7f
                    val p3SD = 20.8f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                55 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.7f
                    val p3SD = 20.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                56 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.8f
                    val p2SD = 18.7f
                    val p3SD = 20.9f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                57 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.9f
                    val p2SD = 18.7f
                    val p3SD = 21.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                58 -> {
                    val m3SD = 11.7f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.9f
                    val p2SD = 18.8f
                    val p3SD = 21.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                59 -> {
                    val m3SD = 11.6f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.9f
                    val p2SD = 18.8f
                    val p3SD = 21.0f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                60 -> {
                    val m3SD = 11.6f
                    val m2SD = 12.7f
                    val m1SD = 13.9f
                    val median = 15.3f
                    val p1SD = 16.9f
                    val p2SD = 18.8f
                    val p3SD = 21.1f

                    when {
                        value < m3SD -> {
                            "Gizi Buruk"
                        }

                        value in m3SD..<m2SD -> {
                            "Gizi Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value in (p1SD + 0.01f)..p2SD -> {
                            "Gizi Lebih"
                        }

                        value > p2SD -> {
                            "Obesitas"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                else -> {
                    "Tidak Diketahui"
                }
            }
        }

        else -> {
            "Tidak Diketahui"
        }
    }
}