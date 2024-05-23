package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPU(weight: Float, birthDate: String, jkAnak: String): Float {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val median = 3.3f
                    if (weight < median) {
                        (weight - median) / (weight - 2.9f)
                    } else {
                        (weight - median) / (weight - 3.9f)
                    }
                }

                1 -> {
                    val median = 4.5f
                    if (weight < median) {
                        (weight - median) / (weight - 3.9f)
                    } else {
                        (weight - median) / (weight - 5.1f)
                    }
                }

                2 -> {
                    val median = 5.6f
                    if (weight < median) {
                        (weight - median) / (weight - 4.9f)
                    } else {
                        (weight - median) / (weight - 6.3f)
                    }
                }

                3 -> {
                    val median = 6.4f
                    if (weight < median) {
                        (weight - median) / (weight - 5.7f)
                    } else {
                        (weight - median) / (weight - 7.2f)
                    }
                }

                4 -> {
                    val median = 7.0f
                    if (weight < median) {
                        (weight - median) / (weight - 6.2f)
                    } else {
                        (weight - median) / (weight - 7.8f)
                    }
                }

                5 -> {
                    val median = 7.5f
                    if (weight < median) {
                        (weight - median) / (weight - 6.7f)
                    } else {
                        (weight - median) / (weight - 8.4f)
                    }
                }

                6 -> {
                    val median = 7.9f
                    if (weight < median) {
                        (weight - median) / (weight - 7.1f)
                    } else {
                        (weight - median) / (weight - 8.8f)
                    }
                }

                7 -> {
                    val median = 8.3f
                    if (weight < median) {
                        (weight - median) / (weight - 7.4f)
                    } else {
                        (weight - median) / (weight - 9.2f)
                    }
                }

                8 -> {
                    val median = 8.6f
                    if (weight < median) {
                        (weight - median) / (weight - 7.7f)
                    } else {
                        (weight - median) / (weight - 9.6f)
                    }
                }

                9 -> {
                    val median = 8.9f
                    if (weight < median) {
                        (weight - median) / (weight - 8.0f)
                    } else {
                        (weight - median) / (weight - 9.9f)
                    }
                }

                10 -> {
                    val median = 9.2f
                    if (weight < median) {
                        (weight - median) / (weight - 8.2f)
                    } else {
                        (weight - median) / (weight - 10.2f)
                    }
                }

                11 -> {
                    val median = 9.4f
                    if (weight < median) {
                        (weight - median) / (weight - 8.4f)
                    } else {
                        (weight - median) / (weight - 10.5f)
                    }
                }

                12 -> {
                    val median = 9.6f
                    if (weight < median) {
                        (weight - median) / (weight - 8.6f)
                    } else {
                        (weight - median) / (weight - 10.8f)
                    }
                }

                13 -> {
                    val median = 9.9f
                    if (weight < median) {
                        (weight - median) / (weight - 8.8f)
                    } else {
                        (weight - median) / (weight - 11.0f)
                    }
                }

                14 -> {
                    val median = 10.1f
                    if (weight < median) {
                        (weight - median) / (weight - 9.0f)
                    } else {
                        (weight - median) / (weight - 11.3f)
                    }
                }

                15 -> {
                    val median = 10.3f
                    if (weight < median) {
                        (weight - median) / (weight - 9.2f)
                    } else {
                        (weight - median) / (weight - 11.5f)
                    }
                }

                16 -> {
                    val median = 10.5f
                    if (weight < median) {
                        (weight - median) / (weight - 9.4f)
                    } else {
                        (weight - median) / (weight - 11.7f)
                    }
                }

                17 -> {
                    val median = 10.7f
                    if (weight < median) {
                        (weight - median) / (weight - 9.6f)
                    } else {
                        (weight - median) / (weight - 12.0f)
                    }
                }

                18 -> {
                    val median = 10.9f
                    if (weight < median) {
                        (weight - median) / (weight - 9.8f)
                    } else {
                        (weight - median) / (weight - 12.2f)
                    }
                }

                19 -> {
                    val median = 11.1f
                    if (weight < median) {
                        (weight - median) / (weight - 10.0f)
                    } else {
                        (weight - median) / (weight - 12.5f)
                    }
                }

                20 -> {
                    val median = 11.3f
                    if (weight < median) {
                        (weight - median) / (weight - 10.1f)
                    } else {
                        (weight - median) / (weight - 12.7f)
                    }
                }

                21 -> {
                    val median = 11.5f
                    if (weight < median) {
                        (weight - median) / (weight - 10.3f)
                    } else {
                        (weight - median) / (weight - 12.9f)
                    }
                }

                22 -> {
                    val median = 11.8f
                    if (weight < median) {
                        (weight - median) / (weight - 10.5f)
                    } else {
                        (weight - median) / (weight - 13.2f)
                    }
                }

                23 -> {
                    val median = 12.0f
                    if (weight < median) {
                        (weight - median) / (weight - 10.7f)
                    } else {
                        (weight - median) / (weight - 13.4f)
                    }
                }

                24 -> {
                    val median = 12.2f
                    if (weight < median) {
                        (weight - median) / (weight - 10.8f)
                    } else {
                        (weight - median) / (weight - 13.6f)
                    }
                }

                25 -> {
                    val median = 12.4f
                    if (weight < median) {
                        (weight - median) / (weight - 11.0f)
                    } else {
                        (weight - median) / (weight - 13.9f)
                    }
                }

                26 -> {
                    val median = 12.5f
                    if (weight < median) {
                        (weight - median) / (weight - 11.2f)
                    } else {
                        (weight - median) / (weight - 14.1f)
                    }
                }

                27 -> {
                    val median = 12.7f
                    if (weight < median) {
                        (weight - median) / (weight - 11.3f)
                    } else {
                        (weight - median) / (weight - 14.3f)
                    }
                }

                28 -> {
                    val median = 12.9f
                    if (weight < median) {
                        (weight - median) / (weight - 11.5f)
                    } else {
                        (weight - median) / (weight - 14.5f)
                    }
                }

                29 -> {
                    val median = 13.1f
                    if (weight < median) {
                        (weight - median) / (weight - 11.7f)
                    } else {
                        (weight - median) / (weight - 14.8f)
                    }
                }

                30 -> {
                    val median = 13.3f
                    if (weight < median) {
                        (weight - median) / (weight - 11.8f)
                    } else {
                        (weight - median) / (weight - 15.0f)
                    }
                }

                31 -> {
                    val median = 13.5f
                    if (weight < median) {
                        (weight - median) / (weight - 12.0f)
                    } else {
                        (weight - median) / (weight - 15.2f)
                    }
                }

                32 -> {
                    val median = 13.7f
                    if (weight < median) {
                        (weight - median) / (weight - 12.1f)
                    } else {
                        (weight - median) / (weight - 15.4f)
                    }
                }

                33 -> {
                    val median = 13.8f
                    if (weight < median) {
                        (weight - median) / (weight - 12.3f)
                    } else {
                        (weight - median) / (weight - 15.6f)
                    }
                }

                34 -> {
                    val median = 14.0f
                    if (weight < median) {
                        (weight - median) / (weight - 12.4f)
                    } else {
                        (weight - median) / (weight - 15.8f)
                    }
                }

                35 -> {
                    val median = 14.2f
                    if (weight < median) {
                        (weight - median) / (weight - 12.6f)
                    } else {
                        (weight - median) / (weight - 16.0f)
                    }
                }

                36 -> {
                    val median = 14.3f
                    if (weight < median) {
                        (weight - median) / (weight - 12.7f)
                    } else {
                        (weight - median) / (weight - 16.2f)
                    }
                }

                37 -> {
                    val median = 14.5f
                    if (weight < median) {
                        (weight - median) / (weight - 12.9f)
                    } else {
                        (weight - median) / (weight - 16.4f)
                    }
                }

                38 -> {
                    val median = 14.7f
                    if (weight < median) {
                        (weight - median) / (weight - 13.0f)
                    } else {
                        (weight - median) / (weight - 16.6f)
                    }
                }

                39 -> {
                    val median = 14.8f
                    if (weight < median) {
                        (weight - median) / (weight - 13.2f)
                    } else {
                        (weight - median) / (weight - 16.8f)
                    }
                }

                40 -> {
                    val median = 15.0f
                    if (weight < median) {
                        (weight - median) / (weight - 13.3f)
                    } else {
                        (weight - median) / (weight - 17.0f)
                    }
                }

                41 -> {
                    val median = 15.2f
                    if (weight < median) {
                        (weight - median) / (weight - 13.4f)
                    } else {
                        (weight - median) / (weight - 17.2f)
                    }
                }

                42 -> {
                    val median = 15.3f
                    if (weight < median) {
                        (weight - median) / (weight - 13.6f)
                    } else {
                        (weight - median) / (weight - 17.4f)
                    }
                }

                43 -> {
                    val median = 15.5f
                    if (weight < median) {
                        (weight - median) / (weight - 13.7f)
                    } else {
                        (weight - median) / (weight - 17.6f)
                    }
                }

                44 -> {
                    val median = 15.7f
                    if (weight < median) {
                        (weight - median) / (weight - 13.8f)
                    } else {
                        (weight - median) / (weight - 17.8f)
                    }
                }

                45 -> {
                    val median = 15.8f
                    if (weight < median) {
                        (weight - median) / (weight - 14.0f)
                    } else {
                        (weight - median) / (weight - 18.0f)
                    }
                }

                46 -> {
                    val median = 16.0f
                    if (weight < median) {
                        (weight - median) / (weight - 14.1f)
                    } else {
                        (weight - median) / (weight - 18.2f)
                    }
                }

                47 -> {
                    val median = 16.2f
                    if (weight < median) {
                        (weight - median) / (weight - 14.3f)
                    } else {
                        (weight - median) / (weight - 18.4f)
                    }
                }

                48 -> {
                    val median = 16.3f
                    if (weight < median) {
                        (weight - median) / (weight - 14.4f)
                    } else {
                        (weight - median) / (weight - 18.6f)
                    }
                }

                49 -> {
                    val median = 16.5f
                    if (weight < median) {
                        (weight - median) / (weight - 14.5f)
                    } else {
                        (weight - median) / (weight - 18.8f)
                    }
                }

                50 -> {
                    val median = 16.7f
                    if (weight < median) {
                        (weight - median) / (weight - 14.7f)
                    } else {
                        (weight - median) / (weight - 19.0f)
                    }
                }

                51 -> {
                    val median = 16.8f
                    if (weight < median) {
                        (weight - median) / (weight - 14.8f)
                    } else {
                        (weight - median) / (weight - 19.2f)
                    }
                }

                52 -> {
                    val median = 17.0f
                    if (weight < median) {
                        (weight - median) / (weight - 15.0f)
                    } else {
                        (weight - median) / (weight - 19.4f)
                    }
                }

                53 -> {
                    val median = 17.2f
                    if (weight < median) {
                        (weight - median) / (weight - 15.1f)
                    } else {
                        (weight - median) / (weight - 19.6f)
                    }
                }

                54 -> {
                    val median = 17.3f
                    if (weight < median) {
                        (weight - median) / (weight - 15.2f)
                    } else {
                        (weight - median) / (weight - 19.8f)
                    }
                }

                55 -> {
                    val median = 17.5f
                    if (weight < median) {
                        (weight - median) / (weight - 15.4f)
                    } else {
                        (weight - median) / (weight - 20.0f)
                    }
                }

                56 -> {
                    val median = 17.7f
                    if (weight < median) {
                        (weight - median) / (weight - 15.5f)
                    } else {
                        (weight - median) / (weight - 20.2f)
                    }
                }

                57 -> {
                    val median = 17.8f
                    if (weight < median) {
                        (weight - median) / (weight - 15.6f)
                    } else {
                        (weight - median) / (weight - 20.4f)
                    }
                }

                58 -> {
                    val median = 18.0f
                    if (weight < median) {
                        (weight - median) / (weight - 15.8f)
                    } else {
                        (weight - median) / (weight - 20.6f)
                    }
                }

                59 -> {
                    val median = 18.2f
                    if (weight < median) {
                        (weight - median) / (weight - 15.9f)
                    } else {
                        (weight - median) / (weight - 20.8f)
                    }
                }

                60 -> {
                    val median = 18.3f
                    if (weight < median) {
                        (weight - median) / (weight - 16.0f)
                    } else {
                        (weight - median) / (weight - 21.0f)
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
                    val median = 3.2f
                    if (weight < median) {
                        (weight - median) / (weight - 2.8f)
                    } else {
                        (weight - median) / (weight - 3.7f)
                    }
                }

                1 -> {
                    val median = 4.2f
                    if (weight < median) {
                        (weight - median) / (weight - 3.6f)
                    } else {
                        (weight - median) / (weight - 4.8f)
                    }
                }

                2 -> {
                    val median = 5.1f
                    if (weight < median) {
                        (weight - median) / (weight - 4.5f)
                    } else {
                        (weight - median) / (weight - 5.8f)
                    }
                }

                3 -> {
                    val median = 5.8f
                    if (weight < median) {
                        (weight - median) / (weight - 5.2f)
                    } else {
                        (weight - median) / (weight - 6.6f)
                    }
                }

                4 -> {
                    val median = 6.4f
                    if (weight < median) {
                        (weight - median) / (weight - 5.7f)
                    } else {
                        (weight - median) / (weight - 7.3f)
                    }
                }

                5 -> {
                    val median = 6.9f
                    if (weight < median) {
                        (weight - median) / (weight - 6.1f)
                    } else {
                        (weight - median) / (weight - 7.8f)
                    }
                }

                6 -> {
                    val median = 7.3f
                    if (weight < median) {
                        (weight - median) / (weight - 6.5f)
                    } else {
                        (weight - median) / (weight - 8.2f)
                    }
                }

                7 -> {
                    val median = 7.6f
                    if (weight < median) {
                        (weight - median) / (weight - 6.8f)
                    } else {
                        (weight - median) / (weight - 8.6f)
                    }
                }

                8 -> {
                    val median = 7.9f
                    if (weight < median) {
                        (weight - median) / (weight - 7.0f)
                    } else {
                        (weight - median) / (weight - 9.0f)
                    }
                }

                9 -> {
                    val median = 8.2f
                    if (weight < median) {
                        (weight - median) / (weight - 7.3f)
                    } else {
                        (weight - median) / (weight - 9.3f)
                    }
                }

                10 -> {
                    val median = 8.5f
                    if (weight < median) {
                        (weight - median) / (weight - 7.5f)
                    } else {
                        (weight - median) / (weight - 9.6f)
                    }
                }

                11 -> {
                    val median = 8.7f
                    if (weight < median) {
                        (weight - median) / (weight - 7.7f)
                    } else {
                        (weight - median) / (weight - 9.9f)
                    }
                }

                12 -> {
                    val median = 8.9f
                    if (weight < median) {
                        (weight - median) / (weight - 7.9f)
                    } else {
                        (weight - median) / (weight - 10.1f)
                    }
                }

                13 -> {
                    val median = 9.2f
                    if (weight < median) {
                        (weight - median) / (weight - 8.1f)
                    } else {
                        (weight - median) / (weight - 10.4f)
                    }
                }

                14 -> {
                    val median = 9.4f
                    if (weight < median) {
                        (weight - median) / (weight - 8.3f)
                    } else {
                        (weight - median) / (weight - 10.6f)
                    }
                }

                15 -> {
                    val median = 9.6f
                    if (weight < median) {
                        (weight - median) / (weight - 8.5f)
                    } else {
                        (weight - median) / (weight - 10.9f)
                    }
                }

                16 -> {
                    val median = 9.8f
                    if (weight < median) {
                        (weight - median) / (weight - 8.7f)
                    } else {
                        (weight - median) / (weight - 11.1f)
                    }
                }

                17 -> {
                    val median = 10.0f
                    if (weight < median) {
                        (weight - median) / (weight - 8.9f)
                    } else {
                        (weight - median) / (weight - 11.4f)
                    }
                }

                18 -> {
                    val median = 10.2f
                    if (weight < median) {
                        (weight - median) / (weight - 9.1f)
                    } else {
                        (weight - median) / (weight - 11.6f)
                    }
                }

                19 -> {
                    val median = 10.4f
                    if (weight < median) {
                        (weight - median) / (weight - 9.2f)
                    } else {
                        (weight - median) / (weight - 11.8f)
                    }
                }

                20 -> {
                    val median = 10.6f
                    if (weight < median) {
                        (weight - median) / (weight - 9.4f)
                    } else {
                        (weight - median) / (weight - 12.1f)
                    }
                }

                21 -> {
                    val median = 10.9f
                    if (weight < median) {
                        (weight - median) / (weight - 9.6f)
                    } else {
                        (weight - median) / (weight - 12.3f)
                    }
                }

                22 -> {
                    val median = 11.1f
                    if (weight < median) {
                        (weight - median) / (weight - 9.8f)
                    } else {
                        (weight - median) / (weight - 12.5f)
                    }
                }

                23 -> {
                    val median = 11.3f
                    if (weight < median) {
                        (weight - median) / (weight - 10.0f)
                    } else {
                        (weight - median) / (weight - 12.8f)
                    }
                }

                24 -> {
                    val median = 11.5f
                    if (weight < median) {
                        (weight - median) / (weight - 10.2f)
                    } else {
                        (weight - median) / (weight - 13.0f)
                    }
                }

                25 -> {
                    val median = 11.7f
                    if (weight < median) {
                        (weight - median) / (weight - 10.3f)
                    } else {
                        (weight - median) / (weight - 13.3f)
                    }
                }

                26 -> {
                    val median = 11.9f
                    if (weight < median) {
                        (weight - median) / (weight - 10.5f)
                    } else {
                        (weight - median) / (weight - 13.5f)
                    }
                }

                27 -> {
                    val median = 12.1f
                    if (weight < median) {
                        (weight - median) / (weight - 10.7f)
                    } else {
                        (weight - median) / (weight - 13.7f)
                    }
                }

                28 -> {
                    val median = 12.3f
                    if (weight < median) {
                        (weight - median) / (weight - 10.9f)
                    } else {
                        (weight - median) / (weight - 14.0f)
                    }
                }

                29 -> {
                    val median = 12.5f
                    if (weight < median) {
                        (weight - median) / (weight - 11.1f)
                    } else {
                        (weight - median) / (weight - 14.2f)
                    }
                }

                30 -> {
                    val median = 12.7f
                    if (weight < median) {
                        (weight - median) / (weight - 11.2f)
                    } else {
                        (weight - median) / (weight - 14.4f)
                    }
                }

                31 -> {
                    val median = 12.9f
                    if (weight < median) {
                        (weight - median) / (weight - 11.4f)
                    } else {
                        (weight - median) / (weight - 14.7f)
                    }
                }

                32 -> {
                    val median = 13.1f
                    if (weight < median) {
                        (weight - median) / (weight - 11.6f)
                    } else {
                        (weight - median) / (weight - 14.9f)
                    }
                }

                33 -> {
                    val median = 13.3f
                    if (weight < median) {
                        (weight - median) / (weight - 11.7f)
                    } else {
                        (weight - median) / (weight - 15.1f)
                    }
                }

                34 -> {
                    val median = 13.5f
                    if (weight < median) {
                        (weight - median) / (weight - 11.9f)
                    } else {
                        (weight - median) / (weight - 15.4f)
                    }
                }

                35 -> {
                    val median = 13.7f
                    if (weight < median) {
                        (weight - median) / (weight - 12.0f)
                    } else {
                        (weight - median) / (weight - 15.6f)
                    }
                }

                36 -> {
                    val median = 13.9f
                    if (weight < median) {
                        (weight - median) / (weight - 12.2f)
                    } else {
                        (weight - median) / (weight - 15.8f)
                    }
                }

                37 -> {
                    val median = 14.0f
                    if (weight < median) {
                        (weight - median) / (weight - 12.4f)
                    } else {
                        (weight - median) / (weight - 16.0f)
                    }
                }

                38 -> {
                    val median = 14.2f
                    if (weight < median) {
                        (weight - median) / (weight - 12.5f)
                    } else {
                        (weight - median) / (weight - 16.3f)
                    }
                }

                39 -> {
                    val median = 14.4f
                    if (weight < median) {
                        (weight - median) / (weight - 12.7f)
                    } else {
                        (weight - median) / (weight - 16.5f)
                    }
                }

                40 -> {
                    val median = 14.6f
                    if (weight < median) {
                        (weight - median) / (weight - 12.8f)
                    } else {
                        (weight - median) / (weight - 16.7f)
                    }
                }

                41 -> {
                    val median = 14.8f
                    if (weight < median) {
                        (weight - median) / (weight - 13.0f)
                    } else {
                        (weight - median) / (weight - 16.9f)
                    }
                }

                42 -> {
                    val median = 15.0f
                    if (weight < median) {
                        (weight - median) / (weight - 13.1f)
                    } else {
                        (weight - median) / (weight - 17.2f)
                    }
                }

                43 -> {
                    val median = 15.2f
                    if (weight < median) {
                        (weight - median) / (weight - 13.3f)
                    } else {
                        (weight - median) / (weight - 17.4f)
                    }
                }

                44 -> {
                    val median = 15.3f
                    if (weight < median) {
                        (weight - median) / (weight - 13.4f)
                    } else {
                        (weight - median) / (weight - 17.6f)
                    }
                }

                45 -> {
                    val median = 15.5f
                    if (weight < median) {
                        (weight - median) / (weight - 13.6f)
                    } else {
                        (weight - median) / (weight - 17.8f)
                    }
                }

                46 -> {
                    val median = 15.7f
                    if (weight < median) {
                        (weight - median) / (weight - 13.7f)
                    } else {
                        (weight - median) / (weight - 18.1f)
                    }
                }

                47 -> {
                    val median = 15.9f
                    if (weight < median) {
                        (weight - median) / (weight - 13.9f)
                    } else {
                        (weight - median) / (weight - 18.3f)
                    }
                }

                48 -> {
                    val median = 16.1f
                    if (weight < median) {
                        (weight - median) / (weight - 14.0f)
                    } else {
                        (weight - median) / (weight - 18.5f)
                    }
                }

                49 -> {
                    val median = 16.3f
                    if (weight < median) {
                        (weight - median) / (weight - 14.2f)
                    } else {
                        (weight - median) / (weight - 18.8f)
                    }
                }

                50 -> {
                    val median = 16.4f
                    if (weight < median) {
                        (weight - median) / (weight - 14.3f)
                    } else {
                        (weight - median) / (weight - 19.0f)
                    }
                }

                51 -> {
                    val median = 16.6f
                    if (weight < median) {
                        (weight - median) / (weight - 14.5f)
                    } else {
                        (weight - median) / (weight - 19.2f)
                    }
                }

                52 -> {
                    val median = 16.8f
                    if (weight < median) {
                        (weight - median) / (weight - 14.6f)
                    } else {
                        (weight - median) / (weight - 19.4f)
                    }
                }

                53 -> {
                    val median = 17.0f
                    if (weight < median) {
                        (weight - median) / (weight - 14.8f)
                    } else {
                        (weight - median) / (weight - 19.7f)
                    }
                }

                54 -> {
                    val median = 17.2f
                    if (weight < median) {
                        (weight - median) / (weight - 14.9f)
                    } else {
                        (weight - median) / (weight - 19.9f)
                    }
                }

                55 -> {
                    val median = 17.3f
                    if (weight < median) {
                        (weight - median) / (weight - 15.1f)
                    } else {
                        (weight - median) / (weight - 20.1f)
                    }
                }

                56 -> {
                    val median = 17.5f
                    if (weight < median) {
                        (weight - median) / (weight - 15.2f)
                    } else {
                        (weight - median) / (weight - 20.3f)
                    }
                }

                57 -> {
                    val median = 17.7f
                    if (weight < median) {
                        (weight - median) / (weight - 15.3f)
                    } else {
                        (weight - median) / (weight - 20.6f)
                    }
                }

                58 -> {
                    val median = 17.9f
                    if (weight < median) {
                        (weight - median) / (weight - 15.5f)
                    } else {
                        (weight - median) / (weight - 20.8f)
                    }
                }

                59 -> {
                    val median = 18.0f
                    if (weight < median) {
                        (weight - median) / (weight - 15.6f)
                    } else {
                        (weight - median) / (weight - 21.0f)
                    }
                }

                60 -> {
                    val median = 18.2f
                    if (weight < median) {
                        (weight - median) / (weight - 15.8f)
                    } else {
                        (weight - median) / (weight - 21.2f)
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