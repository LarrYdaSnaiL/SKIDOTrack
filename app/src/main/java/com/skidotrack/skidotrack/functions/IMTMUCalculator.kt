package com.skidotrack.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi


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
    dateInserted: String,
    jkAnak: String,
    jenisUkur: String,
    context: Context
): Float {
    val insertedMonths = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        insertedMonths24(birthDate, dateInserted, context)
    } else {
        insertedMonths(birthDate, dateInserted)
    }
    val bmi = bmi(weight, height)
    val number = when (jkAnak) {
        "Laki-Laki" -> {
            when (insertedMonths) {
                0 -> {
                    val median = 13.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 12.2f)
                    } else {
                        (bmi - median) / (14.8f - median)
                    }
                }

                1 -> {
                    val median = 14.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.6f)
                    } else {
                        (bmi - median) / (16.3f - median)
                    }
                }

                2 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.0f)
                    } else {
                        (bmi - median) / (17.8f - median)
                    }
                }

                3 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.5f)
                    } else {
                        (bmi - median) / (18.4f - median)
                    }
                }

                4 -> {
                    val median = 17.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.8f)
                    } else {
                        (bmi - median) / (18.7f - median)
                    }
                }

                5 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.9f)
                    } else {
                        (bmi - median) / (18.8f - median)
                    }
                }

                6 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 16.0f)
                    } else {
                        (bmi - median) / (18.8f - median)
                    }
                }

                7 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 16.0f)
                    } else {
                        (bmi - median) / (18.8f - median)
                    }
                }

                8 -> {
                    val median = 17.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.9f)
                    } else {
                        (bmi - median) / (18.6f - median)
                    }
                }

                9 -> {
                    val median = 17.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.8f)
                    } else {
                        (bmi - median) / (18.6f - median)
                    }
                }

                10 -> {
                    val median = 17.0f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.7f)
                    } else {
                        (bmi - median) / (18.5f - median)
                    }
                }

                11 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.6f)
                    } else {
                        (bmi - median) / (18.4f - median)
                    }
                }

                12 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.5f)
                    } else {
                        (bmi - median) / (18.2f - median)
                    }
                }

                13 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.4f)
                    } else {
                        (bmi - median) / (18.1f - median)
                    }
                }

                14 -> {
                    val median = 16.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.3f)
                    } else {
                        (bmi - median) / (18.0f - median)
                    }
                }

                15 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.2f)
                    } else {
                        (bmi - median) / (17.8f - median)
                    }
                }

                16 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.1f)
                    } else {
                        (bmi - median) / (17.7f - median)
                    }
                }

                17 -> {
                    val median = 16.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.0f)
                    } else {
                        (bmi - median) / (17.6f - median)
                    }
                }

                18 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.9f)
                    } else {
                        (bmi - median) / (17.5f - median)
                    }
                }

                19 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.9f)
                    } else {
                        (bmi - median) / (17.4f - median)
                    }
                }

                20 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.8f)
                    } else {
                        (bmi - median) / (17.3f - median)
                    }
                }

                21 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.7f)
                    } else {
                        (bmi - median) / (17.2f - median)
                    }
                }

                22 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.7f)
                    } else {
                        (bmi - median) / (17.2f - median)
                    }
                }

                23 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.6f)
                    } else {
                        (bmi - median) / (17.1f - median)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 15.7f
                        if (bmi < median) {
                            (bmi - median) / (median - 14.6f)
                        } else {
                            (bmi - median) / (17.1f - median)
                        }
                    } else {
                        val median = 16.0f
                        if (bmi < median) {
                            (bmi - median) / (median - 14.8f)
                        } else {
                            (bmi - median) / (17.3f - median)
                        }
                    }
                }

                25 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.8f)
                    } else {
                        (bmi - median) / (17.3f - median)
                    }
                }

                26 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.8f)
                    } else {
                        (bmi - median) / (17.3f - median)
                    }
                }

                27 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.7f)
                    } else {
                        (bmi - median) / (17.2f - median)
                    }
                }

                28 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.7f)
                    } else {
                        (bmi - median) / (17.2f - median)
                    }
                }

                29 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.7f)
                    } else {
                        (bmi - median) / (17.1f - median)
                    }
                }

                30 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.6f)
                    } else {
                        (bmi - median) / (17.1f - median)
                    }
                }

                31 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.6f)
                    } else {
                        (bmi - median) / (17.1f - median)
                    }
                }

                32 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.6f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                33 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.5f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                34 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.5f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                35 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.5f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                36 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                37 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                38 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                39 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                40 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                41 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                42 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                43 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                44 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                45 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                46 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                47 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                48 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                49 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                50 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.7f - median)
                    }
                }

                51 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                52 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                53 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                54 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                55 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                56 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                57 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                58 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                59 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                60 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.6f - median)
                    }
                }

                else -> {
                    0f
                }
            }
        }

        "Perempuan" -> {
            when (insertedMonths) {
                0 -> {
                    val median = 13.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 12.2f)
                    } else {
                        (bmi - median) / (14.6f - median)
                    }
                }

                1 -> {
                    val median = 14.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.2f)
                    } else {
                        (bmi - median) / (16.0f - median)
                    }
                }

                2 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (17.3f - median)
                    }
                }

                3 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.9f)
                    } else {
                        (bmi - median) / (17.8f - median)
                    }
                }

                4 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.2f)
                    } else {
                        (bmi - median) / (18.3f - median)
                    }
                }

                5 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.4f)
                    } else {
                        (bmi - median) / (18.4f - median)
                    }
                }

                6 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.5f)
                    } else {
                        (bmi - median) / (18.5f - median)
                    }
                }

                7 -> {
                    val median = 16.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.5f)
                    } else {
                        (bmi - median) / (18.5f - median)
                    }
                }

                8 -> {
                    val median = 16.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.4f)
                    } else {
                        (bmi - median) / (18.4f - median)
                    }
                }

                9 -> {
                    val median = 16.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.3f)
                    } else {
                        (bmi - median) / (18.3f - median)
                    }
                }

                10 -> {
                    val median = 16.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.2f)
                    } else {
                        (bmi - median) / (18.2f - median)
                    }
                }

                11 -> {
                    val median = 16.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.1f)
                    } else {
                        (bmi - median) / (18.0f - median)
                    }
                }

                12 -> {
                    val median = 16.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 15.0f)
                    } else {
                        (bmi - median) / (17.9f - median)
                    }
                }

                13 -> {
                    val median = 16.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.9f)
                    } else {
                        (bmi - median) / (17.7f - median)
                    }
                }

                14 -> {
                    val median = 16.1f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.8f)
                    } else {
                        (bmi - median) / (17.6f - median)
                    }
                }

                15 -> {
                    val median = 16.0f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.7f)
                    } else {
                        (bmi - median) / (17.5f - median)
                    }
                }

                16 -> {
                    val median = 15.9f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.6f)
                    } else {
                        (bmi - median) / (17.4f - median)
                    }
                }

                17 -> {
                    val median = 15.8f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.5f)
                    } else {
                        (bmi - median) / (17.3f - median)
                    }
                }

                18 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (17.2f - median)
                    }
                }

                19 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (17.1f - median)
                    }
                }

                20 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                21 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                22 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                23 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 15.4f
                        if (bmi < median) {
                            (bmi - median) / (median - 14.2f)
                        } else {
                            (bmi - median) / (16.9f - median)
                        }
                    } else {
                        val median = 15.7f
                        if (bmi < median) {
                            (bmi - median) / (median - 14.4f)
                        } else {
                            (bmi - median) / (17.1f - median)
                        }
                    }
                }

                25 -> {
                    val median = 15.7f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (17.1f - median)
                    }
                }

                26 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                27 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.4f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                28 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                29 -> {
                    val median = 15.6f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (17.0f - median)
                    }
                }

                30 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                31 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                32 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.3f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                33 -> {
                    val median = 15.5f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.9f - median)
                    }
                }

                34 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                35 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                36 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.2f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                37 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                38 -> {
                    val median = 15.4f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                39 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                40 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                41 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.1f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                42 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                43 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                44 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                45 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                46 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                47 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                48 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 14.0f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                49 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                50 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                51 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                52 -> {
                    val median = 15.2f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                53 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                54 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                55 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                56 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                57 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                58 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                59 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
                    }
                }

                60 -> {
                    val median = 15.3f
                    if (bmi < median) {
                        (bmi - median) / (median - 13.9f)
                    } else {
                        (bmi - median) / (16.8f - median)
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

    val rounded = String.format("%.2f", number)

    if(rounded.contains(",")){
        return rounded.replace(",", ".").toFloat()
    }

    return rounded.toFloat()
}

fun getValueIMTMU(value: Float): String {
    return when {
        value < -3.0f -> "Gizi Buruk"
        value in -3.0f..<-2.0f -> "Gizi Kurang"
        value in -2.0f..1.0f -> "Normal"
        value in 1.01f..2.0f -> "Berisiko Gizi Lebih"
        value in 2.01f..3.0f -> "Gizi Lebih"
        else -> "Obesitas"
    }
}