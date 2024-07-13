package com.skidotrack.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPU(
    weight: Float,
    birthDate: String,
    dateInserted: String,
    jkAnak: String,
    context: Context
): Float {
    val insertedMonths = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        insertedMonths24(birthDate, dateInserted, context)
    } else {
        insertedMonths(birthDate, dateInserted)
    }
    val number = when (jkAnak) {
        "Laki-Laki" -> {
            when (insertedMonths) {
                0 -> {
                    val median = 3.3f
                    if (weight < median) {
                        (weight - median) / (median - 2.9f)
                    } else {
                        (weight - median) / (3.9f - median)
                    }
                }

                1 -> {
                    val median = 4.5f
                    if (weight < median) {
                        (weight - median) / (median - 3.9f)
                    } else {
                        (weight - median) / (5.1f - median)
                    }
                }

                2 -> {
                    val median = 5.6f
                    if (weight < median) {
                        (weight - median) / (median - 4.9f)
                    } else {
                        (weight - median) / (6.3f - median)
                    }
                }

                3 -> {
                    val median = 6.4f
                    if (weight < median) {
                        (weight - median) / (median - 5.7f)
                    } else {
                        (weight - median) / (7.2f - median)
                    }
                }

                4 -> {
                    val median = 7.0f
                    if (weight < median) {
                        (weight - median) / (median - 6.2f)
                    } else {
                        (weight - median) / (7.8f - median)
                    }
                }

                5 -> {
                    val median = 7.5f
                    if (weight < median) {
                        (weight - median) / (median - 6.7f)
                    } else {
                        (weight - median) / (8.4f - median)
                    }
                }

                6 -> {
                    val median = 7.9f
                    if (weight < median) {
                        (weight - median) / (median - 7.1f)
                    } else {
                        (weight - median) / (8.8f - median)
                    }
                }

                7 -> {
                    val median = 8.3f
                    if (weight < median) {
                        (weight - median) / (median - 7.4f)
                    } else {
                        (weight - median) / (9.2f - median)
                    }
                }

                8 -> {
                    val median = 8.6f
                    if (weight < median) {
                        (weight - median) / (median - 7.7f)
                    } else {
                        (weight - median) / (9.6f - median)
                    }
                }

                9 -> {
                    val median = 8.9f
                    if (weight < median) {
                        (weight - median) / (median - 8.0f)
                    } else {
                        (weight - median) / (9.9f - median)
                    }
                }

                10 -> {
                    val median = 9.2f
                    if (weight < median) {
                        (weight - median) / (median - 8.2f)
                    } else {
                        (weight - median) / (10.2f - median)
                    }
                }

                11 -> {
                    val median = 9.4f
                    if (weight < median) {
                        (weight - median) / (median - 8.4f)
                    } else {
                        (weight - median) / (10.5f - median)
                    }
                }

                12 -> {
                    val median = 9.6f
                    if (weight < median) {
                        (weight - median) / (median - 8.6f)
                    } else {
                        (weight - median) / (10.8f - median)
                    }
                }

                13 -> {
                    val median = 9.9f
                    if (weight < median) {
                        (weight - median) / (median - 8.8f)
                    } else {
                        (weight - median) / (11.0f - median)
                    }
                }

                14 -> {
                    val median = 10.1f
                    if (weight < median) {
                        (weight - median) / (median - 9.0f)
                    } else {
                        (weight - median) / (11.3f - median)
                    }
                }

                15 -> {
                    val median = 10.3f
                    if (weight < median) {
                        (weight - median) / (median - 9.2f)
                    } else {
                        (weight - median) / (11.5f - median)
                    }
                }

                16 -> {
                    val median = 10.5f
                    if (weight < median) {
                        (weight - median) / (median - 9.4f)
                    } else {
                        (weight - median) / (11.7f - median)
                    }
                }

                17 -> {
                    val median = 10.7f
                    if (weight < median) {
                        (weight - median) / (median - 9.6f)
                    } else {
                        (weight - median) / (12.0f - median)
                    }
                }

                18 -> {
                    val median = 10.9f
                    if (weight < median) {
                        (weight - median) / (median - 9.8f)
                    } else {
                        (weight - median) / (12.2f - median)
                    }
                }

                19 -> {
                    val median = 11.1f
                    if (weight < median) {
                        (weight - median) / (median - 10.0f)
                    } else {
                        (weight - median) / (12.5f - median)
                    }
                }

                20 -> {
                    val median = 11.3f
                    if (weight < median) {
                        (weight - median) / (median - 10.1f)
                    } else {
                        (weight - median) / (12.7f - median)
                    }
                }

                21 -> {
                    val median = 11.5f
                    if (weight < median) {
                        (weight - median) / (median - 10.3f)
                    } else {
                        (weight - median) / (12.9f - median)
                    }
                }

                22 -> {
                    val median = 11.8f
                    if (weight < median) {
                        (weight - median) / (median - 10.5f)
                    } else {
                        (weight - median) / (13.2f - median)
                    }
                }

                23 -> {
                    val median = 12.0f
                    if (weight < median) {
                        (weight - median) / (median - 10.7f)
                    } else {
                        (weight - median) / (13.4f - median)
                    }
                }

                24 -> {
                    val median = 12.2f
                    if (weight < median) {
                        (weight - median) / (median - 10.8f)
                    } else {
                        (weight - median) / (13.6f - median)
                    }
                }

                25 -> {
                    val median = 12.4f
                    if (weight < median) {
                        (weight - median) / (median - 11.0f)
                    } else {
                        (weight - median) / (13.9f - median)
                    }
                }

                26 -> {
                    val median = 12.5f
                    if (weight < median) {
                        (weight - median) / (median - 11.2f)
                    } else {
                        (weight - median) / (14.1f - median)
                    }
                }

                27 -> {
                    val median = 12.7f
                    if (weight < median) {
                        (weight - median) / (median - 11.3f)
                    } else {
                        (weight - median) / (14.3f - median)
                    }
                }

                28 -> {
                    val median = 12.9f
                    if (weight < median) {
                        (weight - median) / (median - 11.5f)
                    } else {
                        (weight - median) / (14.5f - median)
                    }
                }

                29 -> {
                    val median = 13.1f
                    if (weight < median) {
                        (weight - median) / (median - 11.7f)
                    } else {
                        (weight - median) / (14.8f - median)
                    }
                }

                30 -> {
                    val median = 13.3f
                    if (weight < median) {
                        (weight - median) / (median - 11.8f)
                    } else {
                        (weight - median) / (15.0f - median)
                    }
                }

                31 -> {
                    val median = 13.5f
                    if (weight < median) {
                        (weight - median) / (median - 12.0f)
                    } else {
                        (weight - median) / (15.2f - median)
                    }
                }

                32 -> {
                    val median = 13.7f
                    if (weight < median) {
                        (weight - median) / (median - 12.1f)
                    } else {
                        (weight - median) / (15.4f - median)
                    }
                }

                33 -> {
                    val median = 13.8f
                    if (weight < median) {
                        (weight - median) / (median - 12.3f)
                    } else {
                        (weight - median) / (15.6f - median)
                    }
                }

                34 -> {
                    val median = 14.0f
                    if (weight < median) {
                        (weight - median) / (median - 12.4f)
                    } else {
                        (weight - median) / (15.8f - median)
                    }
                }

                35 -> {
                    val median = 14.2f
                    if (weight < median) {
                        (weight - median) / (median - 12.6f)
                    } else {
                        (weight - median) / (16.0f - median)
                    }
                }

                36 -> {
                    val median = 14.3f
                    if (weight < median) {
                        (weight - median) / (median - 12.7f)
                    } else {
                        (weight - median) / (16.2f - median)
                    }
                }

                37 -> {
                    val median = 14.5f
                    if (weight < median) {
                        (weight - median) / (median - 12.9f)
                    } else {
                        (weight - median) / (16.4f - median)
                    }
                }

                38 -> {
                    val median = 14.7f
                    if (weight < median) {
                        (weight - median) / (median - 13.0f)
                    } else {
                        (weight - median) / (16.6f - median)
                    }
                }

                39 -> {
                    val median = 14.8f
                    if (weight < median) {
                        (weight - median) / (median - 13.2f)
                    } else {
                        (weight - median) / (16.8f - median)
                    }
                }

                40 -> {
                    val median = 15.0f
                    if (weight < median) {
                        (weight - median) / (median - 13.3f)
                    } else {
                        (weight - median) / (17.0f - median)
                    }
                }

                41 -> {
                    val median = 15.2f
                    if (weight < median) {
                        (weight - median) / (median - 13.4f)
                    } else {
                        (weight - median) / (17.2f - median)
                    }
                }

                42 -> {
                    val median = 15.3f
                    if (weight < median) {
                        (weight - median) / (median - 13.6f)
                    } else {
                        (weight - median) / (17.4f - median)
                    }
                }

                43 -> {
                    val median = 15.5f
                    if (weight < median) {
                        (weight - median) / (median - 13.7f)
                    } else {
                        (weight - median) / (17.6f - median)
                    }
                }

                44 -> {
                    val median = 15.7f
                    if (weight < median) {
                        (weight - median) / (median - 13.8f)
                    } else {
                        (weight - median) / (17.8f - median)
                    }
                }

                45 -> {
                    val median = 15.8f
                    if (weight < median) {
                        (weight - median) / (median - 14.0f)
                    } else {
                        (weight - median) / (18.0f - median)
                    }
                }

                46 -> {
                    val median = 16.0f
                    if (weight < median) {
                        (weight - median) / (median - 14.1f)
                    } else {
                        (weight - median) / (18.2f - median)
                    }
                }

                47 -> {
                    val median = 16.2f
                    if (weight < median) {
                        (weight - median) / (median - 14.3f)
                    } else {
                        (weight - median) / (18.4f - median)
                    }
                }

                48 -> {
                    val median = 16.3f
                    if (weight < median) {
                        (weight - median) / (median - 14.4f)
                    } else {
                        (weight - median) / (18.6f - median)
                    }
                }

                49 -> {
                    val median = 16.5f
                    if (weight < median) {
                        (weight - median) / (median - 14.5f)
                    } else {
                        (weight - median) / (18.8f - median)
                    }
                }

                50 -> {
                    val median = 16.7f
                    if (weight < median) {
                        (weight - median) / (median - 14.7f)
                    } else {
                        (weight - median) / (19.0f - median)
                    }
                }

                51 -> {
                    val median = 16.8f
                    if (weight < median) {
                        (weight - median) / (median - 14.8f)
                    } else {
                        (weight - median) / (19.2f - median)
                    }
                }

                52 -> {
                    val median = 17.0f
                    if (weight < median) {
                        (weight - median) / (median - 15.0f)
                    } else {
                        (weight - median) / (19.4f - median)
                    }
                }

                53 -> {
                    val median = 17.2f
                    if (weight < median) {
                        (weight - median) / (median - 15.1f)
                    } else {
                        (weight - median) / (19.6f - median)
                    }
                }

                54 -> {
                    val median = 17.3f
                    if (weight < median) {
                        (weight - median) / (median - 15.2f)
                    } else {
                        (weight - median) / (19.8f - median)
                    }
                }

                55 -> {
                    val median = 17.5f
                    if (weight < median) {
                        (weight - median) / (median - 15.4f)
                    } else {
                        (weight - median) / (20.0f - median)
                    }
                }

                56 -> {
                    val median = 17.7f
                    if (weight < median) {
                        (weight - median) / (median - 15.5f)
                    } else {
                        (weight - median) / (20.2f - median)
                    }
                }

                57 -> {
                    val median = 17.8f
                    if (weight < median) {
                        (weight - median) / (median - 15.6f)
                    } else {
                        (weight - median) / (20.4f - median)
                    }
                }

                58 -> {
                    val median = 18.0f
                    if (weight < median) {
                        (weight - median) / (median - 15.8f)
                    } else {
                        (weight - median) / (20.6f - median)
                    }
                }

                59 -> {
                    val median = 18.2f
                    if (weight < median) {
                        (weight - median) / (median - 15.9f)
                    } else {
                        (weight - median) / (20.8f - median)
                    }
                }

                60 -> {
                    val median = 18.3f
                    if (weight < median) {
                        (weight - median) / (median - 16.0f)
                    } else {
                        (weight - median) / (21.0f - median)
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
                    val median = 3.2f
                    if (weight < median) {
                        (weight - median) / (median - 2.8f)
                    } else {
                        (weight - median) / (3.7f - median)
                    }
                }

                1 -> {
                    val median = 4.2f
                    if (weight < median) {
                        (weight - median) / (median - 3.6f)
                    } else {
                        (weight - median) / (4.8f - median)
                    }
                }

                2 -> {
                    val median = 5.1f
                    if (weight < median) {
                        (weight - median) / (median - 4.5f)
                    } else {
                        (weight - median) / (5.8f - median)
                    }
                }

                3 -> {
                    val median = 5.8f
                    if (weight < median) {
                        (weight - median) / (median - 5.2f)
                    } else {
                        (weight - median) / (6.6f - median)
                    }
                }

                4 -> {
                    val median = 6.4f
                    if (weight < median) {
                        (weight - median) / (median - 5.7f)
                    } else {
                        (weight - median) / (7.3f - median)
                    }
                }

                5 -> {
                    val median = 6.9f
                    if (weight < median) {
                        (weight - median) / (median - 6.1f)
                    } else {
                        (weight - median) / (7.8f - median)
                    }
                }

                6 -> {
                    val median = 7.3f
                    if (weight < median) {
                        (weight - median) / (median - 6.5f)
                    } else {
                        (weight - median) / (8.2f - median)
                    }
                }

                7 -> {
                    val median = 7.6f
                    if (weight < median) {
                        (weight - median) / (median - 6.8f)
                    } else {
                        (weight - median) / (8.6f - median)
                    }
                }

                8 -> {
                    val median = 7.9f
                    if (weight < median) {
                        (weight - median) / (median - 7.0f)
                    } else {
                        (weight - median) / (9.0f - median)
                    }
                }

                9 -> {
                    val median = 8.2f
                    if (weight < median) {
                        (weight - median) / (median - 7.3f)
                    } else {
                        (weight - median) / (9.3f - median)
                    }
                }

                10 -> {
                    val median = 8.5f
                    if (weight < median) {
                        (weight - median) / (median - 7.5f)
                    } else {
                        (weight - median) / (9.6f - median)
                    }
                }

                11 -> {
                    val median = 8.7f
                    if (weight < median) {
                        (weight - median) / (median - 7.7f)
                    } else {
                        (weight - median) / (9.9f - median)
                    }
                }

                12 -> {
                    val median = 8.9f
                    if (weight < median) {
                        (weight - median) / (median - 7.9f)
                    } else {
                        (weight - median) / (10.1f - median)
                    }
                }

                13 -> {
                    val median = 9.2f
                    if (weight < median) {
                        (weight - median) / (median - 8.1f)
                    } else {
                        (weight - median) / (10.4f - median)
                    }
                }

                14 -> {
                    val median = 9.4f
                    if (weight < median) {
                        (weight - median) / (median - 8.3f)
                    } else {
                        (weight - median) / (10.6f - median)
                    }
                }

                15 -> {
                    val median = 9.6f
                    if (weight < median) {
                        (weight - median) / (median - 8.5f)
                    } else {
                        (weight - median) / (10.9f - median)
                    }
                }

                16 -> {
                    val median = 9.8f
                    if (weight < median) {
                        (weight - median) / (median - 8.7f)
                    } else {
                        (weight - median) / (11.1f - median)
                    }
                }

                17 -> {
                    val median = 10.0f
                    if (weight < median) {
                        (weight - median) / (median - 8.9f)
                    } else {
                        (weight - median) / (11.4f - median)
                    }
                }

                18 -> {
                    val median = 10.2f
                    if (weight < median) {
                        (weight - median) / (median - 9.1f)
                    } else {
                        (weight - median) / (11.6f - median)
                    }
                }

                19 -> {
                    val median = 10.4f
                    if (weight < median) {
                        (weight - median) / (median - 9.2f)
                    } else {
                        (weight - median) / (11.8f - median)
                    }
                }

                20 -> {
                    val median = 10.6f
                    if (weight < median) {
                        (weight - median) / (median - 9.4f)
                    } else {
                        (weight - median) / (12.1f - median)
                    }
                }

                21 -> {
                    val median = 10.9f
                    if (weight < median) {
                        (weight - median) / (median - 9.6f)
                    } else {
                        (weight - median) / (12.3f - median)
                    }
                }

                22 -> {
                    val median = 11.1f
                    if (weight < median) {
                        (weight - median) / (median - 9.8f)
                    } else {
                        (weight - median) / (12.5f - median)
                    }
                }

                23 -> {
                    val median = 11.3f
                    if (weight < median) {
                        (weight - median) / (median - 10.0f)
                    } else {
                        (weight - median) / (12.8f - median)
                    }
                }

                24 -> {
                    val median = 11.5f
                    if (weight < median) {
                        (weight - median) / (median - 10.2f)
                    } else {
                        (weight - median) / (13.0f - median)
                    }
                }

                25 -> {
                    val median = 11.7f
                    if (weight < median) {
                        (weight - median) / (median - 10.3f)
                    } else {
                        (weight - median) / (13.3f - median)
                    }
                }

                26 -> {
                    val median = 11.9f
                    if (weight < median) {
                        (weight - median) / (median - 10.5f)
                    } else {
                        (weight - median) / (13.5f - median)
                    }
                }

                27 -> {
                    val median = 12.1f
                    if (weight < median) {
                        (weight - median) / (median - 10.7f)
                    } else {
                        (weight - median) / (13.7f - median)
                    }
                }

                28 -> {
                    val median = 12.3f
                    if (weight < median) {
                        (weight - median) / (median - 10.9f)
                    } else {
                        (weight - median) / (14.0f - median)
                    }
                }

                29 -> {
                    val median = 12.5f
                    if (weight < median) {
                        (weight - median) / (median - 11.1f)
                    } else {
                        (weight - median) / (14.2f - median)
                    }
                }

                30 -> {
                    val median = 12.7f
                    if (weight < median) {
                        (weight - median) / (median - 11.2f)
                    } else {
                        (weight - median) / (14.4f - median)
                    }
                }

                31 -> {
                    val median = 12.9f
                    if (weight < median) {
                        (weight - median) / (median - 11.4f)
                    } else {
                        (weight - median) / (14.7f - median)
                    }
                }

                32 -> {
                    val median = 13.1f
                    if (weight < median) {
                        (weight - median) / (median - 11.6f)
                    } else {
                        (weight - median) / (14.9f - median)
                    }
                }

                33 -> {
                    val median = 13.3f
                    if (weight < median) {
                        (weight - median) / (median - 11.7f)
                    } else {
                        (weight - median) / (15.1f - median)
                    }
                }

                34 -> {
                    val median = 13.5f
                    if (weight < median) {
                        (weight - median) / (median - 11.9f)
                    } else {
                        (weight - median) / (15.4f - median)
                    }
                }

                35 -> {
                    val median = 13.7f
                    if (weight < median) {
                        (weight - median) / (median - 12.0f)
                    } else {
                        (weight - median) / (15.6f - median)
                    }
                }

                36 -> {
                    val median = 13.9f
                    if (weight < median) {
                        (weight - median) / (median - 12.2f)
                    } else {
                        (weight - median) / (15.8f - median)
                    }
                }

                37 -> {
                    val median = 14.0f
                    if (weight < median) {
                        (weight - median) / (median - 12.4f)
                    } else {
                        (weight - median) / (16.0f - median)
                    }
                }

                38 -> {
                    val median = 14.2f
                    if (weight < median) {
                        (weight - median) / (median - 12.5f)
                    } else {
                        (weight - median) / (16.3f - median)
                    }
                }

                39 -> {
                    val median = 14.4f
                    if (weight < median) {
                        (weight - median) / (median - 12.7f)
                    } else {
                        (weight - median) / (16.5f - median)
                    }
                }

                40 -> {
                    val median = 14.6f
                    if (weight < median) {
                        (weight - median) / (median - 12.8f)
                    } else {
                        (weight - median) / (16.7f - median)
                    }
                }

                41 -> {
                    val median = 14.8f
                    if (weight < median) {
                        (weight - median) / (median - 13.0f)
                    } else {
                        (weight - median) / (16.9f - median)
                    }
                }

                42 -> {
                    val median = 15.0f
                    if (weight < median) {
                        (weight - median) / (median - 13.1f)
                    } else {
                        (weight - median) / (17.2f - median)
                    }
                }

                43 -> {
                    val median = 15.2f
                    if (weight < median) {
                        (weight - median) / (median - 13.3f)
                    } else {
                        (weight - median) / (17.4f - median)
                    }
                }

                44 -> {
                    val median = 15.3f
                    if (weight < median) {
                        (weight - median) / (median - 13.4f)
                    } else {
                        (weight - median) / (17.6f - median)
                    }
                }

                45 -> {
                    val median = 15.5f
                    if (weight < median) {
                        (weight - median) / (median - 13.6f)
                    } else {
                        (weight - median) / (17.8f - median)
                    }
                }

                46 -> {
                    val median = 15.7f
                    if (weight < median) {
                        (weight - median) / (median - 13.7f)
                    } else {
                        (weight - median) / (18.1f - median)
                    }
                }

                47 -> {
                    val median = 15.9f
                    if (weight < median) {
                        (weight - median) / (median - 13.9f)
                    } else {
                        (weight - median) / (18.3f - median)
                    }
                }

                48 -> {
                    val median = 16.1f
                    if (weight < median) {
                        (weight - median) / (median - 14.0f)
                    } else {
                        (weight - median) / (18.5f - median)
                    }
                }

                49 -> {
                    val median = 16.3f
                    if (weight < median) {
                        (weight - median) / (median - 14.2f)
                    } else {
                        (weight - median) / (18.8f - median)
                    }
                }

                50 -> {
                    val median = 16.4f
                    if (weight < median) {
                        (weight - median) / (median - 14.3f)
                    } else {
                        (weight - median) / (19.0f - median)
                    }
                }

                51 -> {
                    val median = 16.6f
                    if (weight < median) {
                        (weight - median) / (median - 14.5f)
                    } else {
                        (weight - median) / (19.2f - median)
                    }
                }

                52 -> {
                    val median = 16.8f
                    if (weight < median) {
                        (weight - median) / (median - 14.6f)
                    } else {
                        (weight - median) / (19.4f - median)
                    }
                }

                53 -> {
                    val median = 17.0f
                    if (weight < median) {
                        (weight - median) / (median - 14.8f)
                    } else {
                        (weight - median) / (19.7f - median)
                    }
                }

                54 -> {
                    val median = 17.2f
                    if (weight < median) {
                        (weight - median) / (median - 14.9f)
                    } else {
                        (weight - median) / (19.9f - median)
                    }
                }

                55 -> {
                    val median = 17.3f
                    if (weight < median) {
                        (weight - median) / (median - 15.1f)
                    } else {
                        (weight - median) / (20.1f - median)
                    }
                }

                56 -> {
                    val median = 17.5f
                    if (weight < median) {
                        (weight - median) / (median - 15.2f)
                    } else {
                        (weight - median) / (20.3f - median)
                    }
                }

                57 -> {
                    val median = 17.7f
                    if (weight < median) {
                        (weight - median) / (median - 15.3f)
                    } else {
                        (weight - median) / (20.6f - median)
                    }
                }

                58 -> {
                    val median = 17.9f
                    if (weight < median) {
                        (weight - median) / (median - 15.5f)
                    } else {
                        (weight - median) / (20.8f - median)
                    }
                }

                59 -> {
                    val median = 18.0f
                    if (weight < median) {
                        (weight - median) / (median - 15.6f)
                    } else {
                        (weight - median) / (21.0f - median)
                    }
                }

                60 -> {
                    val median = 18.2f
                    if (weight < median) {
                        (weight - median) / (median - 15.8f)
                    } else {
                        (weight - median) / (21.2f - median)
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

fun getValueBBMU(value: Float): String {
    return when {
        value < -3.0f -> "Berat Badan Sangat Kurang"
        value in -3.0f..<-2.0f -> "Berat Badan Kurang"
        value in -2.0f..1.0f -> "Normal"
        else -> "Berisiko Berat Badan Lebih"
    }
}