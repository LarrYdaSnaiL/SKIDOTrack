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
                        (weight - median) / (2.9f) - weight
                    } else {
                        (weight - median) / (3.9f) - weight
                    }
                }

                1 -> {
                    val median = 4.5f
                    if (weight < median) {
                        (weight - median) / (3.9f) - weight
                    } else {
                        (weight - median) / (5.1f) - weight
                    }
                }

                2 -> {
                    val median = 5.6f
                    if (weight < median) {
                        (weight - median) / (4.9f) - weight
                    } else {
                        (weight - median) / (6.3f) - weight
                    }
                }

                3 -> {
                    val median = 6.4f
                    if (weight < median) {
                        (weight - median) / (5.7f) - weight
                    } else {
                        (weight - median) / (7.2f) - weight
                    }
                }

                4 -> {
                    val median = 7.0f
                    if (weight < median) {
                        (weight - median) / (6.2f) - weight
                    } else {
                        (weight - median) / (7.8f) - weight
                    }
                }

                5 -> {
                    val median = 7.5f
                    if (weight < median) {
                        (weight - median) / (6.7f) - weight
                    } else {
                        (weight - median) / (8.4f) - weight
                    }
                }

                6 -> {
                    val median = 7.9f
                    if (weight < median) {
                        (weight - median) / (7.1f) - weight
                    } else {
                        (weight - median) / (8.8f) - weight
                    }
                }

                7 -> {
                    val median = 8.3f
                    if (weight < median) {
                        (weight - median) / (7.4f) - weight
                    } else {
                        (weight - median) / (9.2f) - weight
                    }
                }

                8 -> {
                    val median = 8.6f
                    if (weight < median) {
                        (weight - median) / (7.7f) - weight
                    } else {
                        (weight - median) / (9.6f) - weight
                    }
                }

                9 -> {
                    val median = 8.9f
                    if (weight < median) {
                        (weight - median) / (8.0f) - weight
                    } else {
                        (weight - median) / (9.9f) - weight
                    }
                }

                10 -> {
                    val median = 9.2f
                    if (weight < median) {
                        (weight - median) / (8.2f) - weight
                    } else {
                        (weight - median) / (10.2f - weight)
                    }
                }

                11 -> {
                    val median = 9.4f
                    if (weight < median) {
                        (weight - median) / (8.4f) - weight
                    } else {
                        (weight - median) / (10.5f - weight)
                    }
                }

                12 -> {
                    val median = 9.6f
                    if (weight < median) {
                        (weight - median) / (8.6f) - weight
                    } else {
                        (weight - median) / (10.8f - weight)
                    }
                }

                13 -> {
                    val median = 9.9f
                    if (weight < median) {
                        (weight - median) / (8.8f) - weight
                    } else {
                        (weight - median) / (11.0f - weight)
                    }
                }

                14 -> {
                    val median = 10.1f
                    if (weight < median) {
                        (weight - median) / (9.0f) - weight
                    } else {
                        (weight - median) / (11.3f - weight)
                    }
                }

                15 -> {
                    val median = 10.3f
                    if (weight < median) {
                        (weight - median) / (9.2f) - weight
                    } else {
                        (weight - median) / (11.5f - weight)
                    }
                }

                16 -> {
                    val median = 10.5f
                    if (weight < median) {
                        (weight - median) / (9.4f) - weight
                    } else {
                        (weight - median) / (11.7f - weight)
                    }
                }

                17 -> {
                    val median = 10.7f
                    if (weight < median) {
                        (weight - median) / (9.6f) - weight
                    } else {
                        (weight - median) / (12.0f - weight)
                    }
                }

                18 -> {
                    val median = 10.9f
                    if (weight < median) {
                        (weight - median) / (9.8f) - weight
                    } else {
                        (weight - median) / (12.2f - weight)
                    }
                }

                19 -> {
                    val median = 11.1f
                    if (weight < median) {
                        (weight - median) / (10.0f - weight)
                    } else {
                        (weight - median) / (12.5f - weight)
                    }
                }

                20 -> {
                    val median = 11.3f
                    if (weight < median) {
                        (weight - median) / (10.1f - weight)
                    } else {
                        (weight - median) / (12.7f - weight)
                    }
                }

                21 -> {
                    val median = 11.5f
                    if (weight < median) {
                        (weight - median) / (10.3f - weight)
                    } else {
                        (weight - median) / (12.9f - weight)
                    }
                }

                22 -> {
                    val median = 11.8f
                    if (weight < median) {
                        (weight - median) / (10.5f - weight)
                    } else {
                        (weight - median) / (13.2f - weight)
                    }
                }

                23 -> {
                    val median = 12.0f
                    if (weight < median) {
                        (weight - median) / (10.7f - weight)
                    } else {
                        (weight - median) / (13.4f - weight)
                    }
                }

                24 -> {
                    val median = 12.2f
                    if (weight < median) {
                        (weight - median) / (10.8f - weight)
                    } else {
                        (weight - median) / (13.6f - weight)
                    }
                }

                25 -> {
                    val median = 12.4f
                    if (weight < median) {
                        (weight - median) / (11.0f - weight)
                    } else {
                        (weight - median) / (13.9f - weight)
                    }
                }

                26 -> {
                    val median = 12.5f
                    if (weight < median) {
                        (weight - median) / (11.2f - weight)
                    } else {
                        (weight - median) / (14.1f - weight)
                    }
                }

                27 -> {
                    val median = 12.7f
                    if (weight < median) {
                        (weight - median) / (11.3f - weight)
                    } else {
                        (weight - median) / (14.3f - weight)
                    }
                }

                28 -> {
                    val median = 12.9f
                    if (weight < median) {
                        (weight - median) / (11.5f - weight)
                    } else {
                        (weight - median) / (14.5f - weight)
                    }
                }

                29 -> {
                    val median = 13.1f
                    if (weight < median) {
                        (weight - median) / (11.7f - weight)
                    } else {
                        (weight - median) / (14.8f - weight)
                    }
                }

                30 -> {
                    val median = 13.3f
                    if (weight < median) {
                        (weight - median) / (11.8f - weight)
                    } else {
                        (weight - median) / (15.0f - weight)
                    }
                }

                31 -> {
                    val median = 13.5f
                    if (weight < median) {
                        (weight - median) / (12.0f - weight)
                    } else {
                        (weight - median) / (15.2f - weight)
                    }
                }

                32 -> {
                    val median = 13.7f
                    if (weight < median) {
                        (weight - median) / (12.1f - weight)
                    } else {
                        (weight - median) / (15.4f - weight)
                    }
                }

                33 -> {
                    val median = 13.8f
                    if (weight < median) {
                        (weight - median) / (12.3f - weight)
                    } else {
                        (weight - median) / (15.6f - weight)
                    }
                }

                34 -> {
                    val median = 14.0f
                    if (weight < median) {
                        (weight - median) / (12.4f - weight)
                    } else {
                        (weight - median) / (15.8f - weight)
                    }
                }

                35 -> {
                    val median = 14.2f
                    if (weight < median) {
                        (weight - median) / (12.6f - weight)
                    } else {
                        (weight - median) / (16.0f - weight)
                    }
                }

                36 -> {
                    val median = 14.3f
                    if (weight < median) {
                        (weight - median) / (12.7f - weight)
                    } else {
                        (weight - median) / (16.2f - weight)
                    }
                }

                37 -> {
                    val median = 14.5f
                    if (weight < median) {
                        (weight - median) / (12.9f - weight)
                    } else {
                        (weight - median) / (16.4f - weight)
                    }
                }

                38 -> {
                    val median = 14.7f
                    if (weight < median) {
                        (weight - median) / (13.0f - weight)
                    } else {
                        (weight - median) / (16.6f - weight)
                    }
                }

                39 -> {
                    val median = 14.8f
                    if (weight < median) {
                        (weight - median) / (13.2f - weight)
                    } else {
                        (weight - median) / (16.8f - weight)
                    }
                }

                40 -> {
                    val median = 15.0f
                    if (weight < median) {
                        (weight - median) / (13.3f - weight)
                    } else {
                        (weight - median) / (17.0f - weight)
                    }
                }

                41 -> {
                    val median = 15.2f
                    if (weight < median) {
                        (weight - median) / (13.4f - weight)
                    } else {
                        (weight - median) / (17.2f - weight)
                    }
                }

                42 -> {
                    val median = 15.3f
                    if (weight < median) {
                        (weight - median) / (13.6f - weight)
                    } else {
                        (weight - median) / (17.4f - weight)
                    }
                }

                43 -> {
                    val median = 15.5f
                    if (weight < median) {
                        (weight - median) / (13.7f - weight)
                    } else {
                        (weight - median) / (17.6f - weight)
                    }
                }

                44 -> {
                    val median = 15.7f
                    if (weight < median) {
                        (weight - median) / (13.8f - weight)
                    } else {
                        (weight - median) / (17.8f - weight)
                    }
                }

                45 -> {
                    val median = 15.8f
                    if (weight < median) {
                        (weight - median) / (14.0f - weight)
                    } else {
                        (weight - median) / (18.0f - weight)
                    }
                }

                46 -> {
                    val median = 16.0f
                    if (weight < median) {
                        (weight - median) / (14.1f - weight)
                    } else {
                        (weight - median) / (18.2f - weight)
                    }
                }

                47 -> {
                    val median = 16.2f
                    if (weight < median) {
                        (weight - median) / (14.3f - weight)
                    } else {
                        (weight - median) / (18.4f - weight)
                    }
                }

                48 -> {
                    val median = 16.3f
                    if (weight < median) {
                        (weight - median) / (14.4f - weight)
                    } else {
                        (weight - median) / (18.6f - weight)
                    }
                }

                49 -> {
                    val median = 16.5f
                    if (weight < median) {
                        (weight - median) / (14.5f - weight)
                    } else {
                        (weight - median) / (18.8f - weight)
                    }
                }

                50 -> {
                    val median = 16.7f
                    if (weight < median) {
                        (weight - median) / (14.7f - weight)
                    } else {
                        (weight - median) / (19.0f - weight)
                    }
                }

                51 -> {
                    val median = 16.8f
                    if (weight < median) {
                        (weight - median) / (14.8f - weight)
                    } else {
                        (weight - median) / (19.2f - weight)
                    }
                }

                52 -> {
                    val median = 17.0f
                    if (weight < median) {
                        (weight - median) / (15.0f - weight)
                    } else {
                        (weight - median) / (19.4f - weight)
                    }
                }

                53 -> {
                    val median = 17.2f
                    if (weight < median) {
                        (weight - median) / (15.1f - weight)
                    } else {
                        (weight - median) / (19.6f - weight)
                    }
                }

                54 -> {
                    val median = 17.3f
                    if (weight < median) {
                        (weight - median) / (15.2f - weight)
                    } else {
                        (weight - median) / (19.8f - weight)
                    }
                }

                55 -> {
                    val median = 17.5f
                    if (weight < median) {
                        (weight - median) / (15.4f - weight)
                    } else {
                        (weight - median) / (20.0f - weight)
                    }
                }

                56 -> {
                    val median = 17.7f
                    if (weight < median) {
                        (weight - median) / (15.5f - weight)
                    } else {
                        (weight - median) / (20.2f - weight)
                    }
                }

                57 -> {
                    val median = 17.8f
                    if (weight < median) {
                        (weight - median) / (15.6f - weight)
                    } else {
                        (weight - median) / (20.4f - weight)
                    }
                }

                58 -> {
                    val median = 18.0f
                    if (weight < median) {
                        (weight - median) / (15.8f - weight)
                    } else {
                        (weight - median) / (20.6f - weight)
                    }
                }

                59 -> {
                    val median = 18.2f
                    if (weight < median) {
                        (weight - median) / (15.9f - weight)
                    } else {
                        (weight - median) / (20.8f - weight)
                    }
                }

                60 -> {
                    val median = 18.3f
                    if (weight < median) {
                        (weight - median) / (16.0f - weight)
                    } else {
                        (weight - median) / (21.0f - weight)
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
                        (weight - median) / (2.8f) - weight
                    } else {
                        (weight - median) / (3.7f) - weight
                    }
                }

                1 -> {
                    val median = 4.2f
                    if (weight < median) {
                        (weight - median) / (3.6f) - weight
                    } else {
                        (weight - median) / (4.8f) - weight
                    }
                }

                2 -> {
                    val median = 5.1f
                    if (weight < median) {
                        (weight - median) / (4.5f) - weight
                    } else {
                        (weight - median) / (5.8f) - weight
                    }
                }

                3 -> {
                    val median = 5.8f
                    if (weight < median) {
                        (weight - median) / (5.2f) - weight
                    } else {
                        (weight - median) / (6.6f) - weight
                    }
                }

                4 -> {
                    val median = 6.4f
                    if (weight < median) {
                        (weight - median) / (5.7f) - weight
                    } else {
                        (weight - median) / (7.3f) - weight
                    }
                }

                5 -> {
                    val median = 6.9f
                    if (weight < median) {
                        (weight - median) / (6.1f) - weight
                    } else {
                        (weight - median) / (7.8f) - weight
                    }
                }

                6 -> {
                    val median = 7.3f
                    if (weight < median) {
                        (weight - median) / (6.5f) - weight
                    } else {
                        (weight - median) / (8.2f) - weight
                    }
                }

                7 -> {
                    val median = 7.6f
                    if (weight < median) {
                        (weight - median) / (6.8f) - weight
                    } else {
                        (weight - median) / (8.6f) - weight
                    }
                }

                8 -> {
                    val median = 7.9f
                    if (weight < median) {
                        (weight - median) / (7.0f) - weight
                    } else {
                        (weight - median) / (9.0f) - weight
                    }
                }

                9 -> {
                    val median = 8.2f
                    if (weight < median) {
                        (weight - median) / (7.3f) - weight
                    } else {
                        (weight - median) / (9.3f) - weight
                    }
                }

                10 -> {
                    val median = 8.5f
                    if (weight < median) {
                        (weight - median) / (7.5f) - weight
                    } else {
                        (weight - median) / (9.6f) - weight
                    }
                }

                11 -> {
                    val median = 8.7f
                    if (weight < median) {
                        (weight - median) / (7.7f) - weight
                    } else {
                        (weight - median) / (9.9f) - weight
                    }
                }

                12 -> {
                    val median = 8.9f
                    if (weight < median) {
                        (weight - median) / (7.9f) - weight
                    } else {
                        (weight - median) / (10.1f - weight)
                    }
                }

                13 -> {
                    val median = 9.2f
                    if (weight < median) {
                        (weight - median) / (8.1f) - weight
                    } else {
                        (weight - median) / (10.4f - weight)
                    }
                }

                14 -> {
                    val median = 9.4f
                    if (weight < median) {
                        (weight - median) / (8.3f) - weight
                    } else {
                        (weight - median) / (10.6f - weight)
                    }
                }

                15 -> {
                    val median = 9.6f
                    if (weight < median) {
                        (weight - median) / (8.5f) - weight
                    } else {
                        (weight - median) / (10.9f - weight)
                    }
                }

                16 -> {
                    val median = 9.8f
                    if (weight < median) {
                        (weight - median) / (8.7f) - weight
                    } else {
                        (weight - median) / (11.1f - weight)
                    }
                }

                17 -> {
                    val median = 10.0f
                    if (weight < median) {
                        (weight - median) / (8.9f) - weight
                    } else {
                        (weight - median) / (11.4f - weight)
                    }
                }

                18 -> {
                    val median = 10.2f
                    if (weight < median) {
                        (weight - median) / (9.1f) - weight
                    } else {
                        (weight - median) / (11.6f - weight)
                    }
                }

                19 -> {
                    val median = 10.4f
                    if (weight < median) {
                        (weight - median) / (9.2f) - weight
                    } else {
                        (weight - median) / (11.8f - weight)
                    }
                }

                20 -> {
                    val median = 10.6f
                    if (weight < median) {
                        (weight - median) / (9.4f) - weight
                    } else {
                        (weight - median) / (12.1f - weight)
                    }
                }

                21 -> {
                    val median = 10.9f
                    if (weight < median) {
                        (weight - median) / (9.6f) - weight
                    } else {
                        (weight - median) / (12.3f - weight)
                    }
                }

                22 -> {
                    val median = 11.1f
                    if (weight < median) {
                        (weight - median) / (9.8f) - weight
                    } else {
                        (weight - median) / (12.5f - weight)
                    }
                }

                23 -> {
                    val median = 11.3f
                    if (weight < median) {
                        (weight - median) / (10.0f - weight)
                    } else {
                        (weight - median) / (12.8f - weight)
                    }
                }

                24 -> {
                    val median = 11.5f
                    if (weight < median) {
                        (weight - median) / (10.2f - weight)
                    } else {
                        (weight - median) / (13.0f - weight)
                    }
                }

                25 -> {
                    val median = 11.7f
                    if (weight < median) {
                        (weight - median) / (10.3f - weight)
                    } else {
                        (weight - median) / (13.3f - weight)
                    }
                }

                26 -> {
                    val median = 11.9f
                    if (weight < median) {
                        (weight - median) / (10.5f - weight)
                    } else {
                        (weight - median) / (13.5f - weight)
                    }
                }

                27 -> {
                    val median = 12.1f
                    if (weight < median) {
                        (weight - median) / (10.7f - weight)
                    } else {
                        (weight - median) / (13.7f - weight)
                    }
                }

                28 -> {
                    val median = 12.3f
                    if (weight < median) {
                        (weight - median) / (10.9f - weight)
                    } else {
                        (weight - median) / (14.0f - weight)
                    }
                }

                29 -> {
                    val median = 12.5f
                    if (weight < median) {
                        (weight - median) / (11.1f - weight)
                    } else {
                        (weight - median) / (14.2f - weight)
                    }
                }

                30 -> {
                    val median = 12.7f
                    if (weight < median) {
                        (weight - median) / (11.2f - weight)
                    } else {
                        (weight - median) / (14.4f - weight)
                    }
                }

                31 -> {
                    val median = 12.9f
                    if (weight < median) {
                        (weight - median) / (11.4f - weight)
                    } else {
                        (weight - median) / (14.7f - weight)
                    }
                }

                32 -> {
                    val median = 13.1f
                    if (weight < median) {
                        (weight - median) / (11.6f - weight)
                    } else {
                        (weight - median) / (14.9f - weight)
                    }
                }

                33 -> {
                    val median = 13.3f
                    if (weight < median) {
                        (weight - median) / (11.7f - weight)
                    } else {
                        (weight - median) / (15.1f - weight)
                    }
                }

                34 -> {
                    val median = 13.5f
                    if (weight < median) {
                        (weight - median) / (11.9f - weight)
                    } else {
                        (weight - median) / (15.4f - weight)
                    }
                }

                35 -> {
                    val median = 13.7f
                    if (weight < median) {
                        (weight - median) / (12.0f - weight)
                    } else {
                        (weight - median) / (15.6f - weight)
                    }
                }

                36 -> {
                    val median = 13.9f
                    if (weight < median) {
                        (weight - median) / (12.2f - weight)
                    } else {
                        (weight - median) / (15.8f - weight)
                    }
                }

                37 -> {
                    val median = 14.0f
                    if (weight < median) {
                        (weight - median) / (12.4f - weight)
                    } else {
                        (weight - median) / (16.0f - weight)
                    }
                }

                38 -> {
                    val median = 14.2f
                    if (weight < median) {
                        (weight - median) / (12.5f - weight)
                    } else {
                        (weight - median) / (16.3f - weight)
                    }
                }

                39 -> {
                    val median = 14.4f
                    if (weight < median) {
                        (weight - median) / (12.7f - weight)
                    } else {
                        (weight - median) / (16.5f - weight)
                    }
                }

                40 -> {
                    val median = 14.6f
                    if (weight < median) {
                        (weight - median) / (12.8f - weight)
                    } else {
                        (weight - median) / (16.7f - weight)
                    }
                }

                41 -> {
                    val median = 14.8f
                    if (weight < median) {
                        (weight - median) / (13.0f - weight)
                    } else {
                        (weight - median) / (16.9f - weight)
                    }
                }

                42 -> {
                    val median = 15.0f
                    if (weight < median) {
                        (weight - median) / (13.1f - weight)
                    } else {
                        (weight - median) / (17.2f - weight)
                    }
                }

                43 -> {
                    val median = 15.2f
                    if (weight < median) {
                        (weight - median) / (13.3f - weight)
                    } else {
                        (weight - median) / (17.4f - weight)
                    }
                }

                44 -> {
                    val median = 15.3f
                    if (weight < median) {
                        (weight - median) / (13.4f - weight)
                    } else {
                        (weight - median) / (17.6f - weight)
                    }
                }

                45 -> {
                    val median = 15.5f
                    if (weight < median) {
                        (weight - median) / (13.6f - weight)
                    } else {
                        (weight - median) / (17.8f - weight)
                    }
                }

                46 -> {
                    val median = 15.7f
                    if (weight < median) {
                        (weight - median) / (13.7f - weight)
                    } else {
                        (weight - median) / (18.1f - weight)
                    }
                }

                47 -> {
                    val median = 15.9f
                    if (weight < median) {
                        (weight - median) / (13.9f - weight)
                    } else {
                        (weight - median) / (18.3f - weight)
                    }
                }

                48 -> {
                    val median = 16.1f
                    if (weight < median) {
                        (weight - median) / (14.0f - weight)
                    } else {
                        (weight - median) / (18.5f - weight)
                    }
                }

                49 -> {
                    val median = 16.3f
                    if (weight < median) {
                        (weight - median) / (14.2f - weight)
                    } else {
                        (weight - median) / (18.8f - weight)
                    }
                }

                50 -> {
                    val median = 16.4f
                    if (weight < median) {
                        (weight - median) / (14.3f - weight)
                    } else {
                        (weight - median) / (19.0f - weight)
                    }
                }

                51 -> {
                    val median = 16.6f
                    if (weight < median) {
                        (weight - median) / (14.5f - weight)
                    } else {
                        (weight - median) / (19.2f - weight)
                    }
                }

                52 -> {
                    val median = 16.8f
                    if (weight < median) {
                        (weight - median) / (14.6f - weight)
                    } else {
                        (weight - median) / (19.4f - weight)
                    }
                }

                53 -> {
                    val median = 17.0f
                    if (weight < median) {
                        (weight - median) / (14.8f - weight)
                    } else {
                        (weight - median) / (19.7f - weight)
                    }
                }

                54 -> {
                    val median = 17.2f
                    if (weight < median) {
                        (weight - median) / (14.9f - weight)
                    } else {
                        (weight - median) / (19.9f - weight)
                    }
                }

                55 -> {
                    val median = 17.3f
                    if (weight < median) {
                        (weight - median) / (15.1f - weight)
                    } else {
                        (weight - median) / (20.1f - weight)
                    }
                }

                56 -> {
                    val median = 17.5f
                    if (weight < median) {
                        (weight - median) / (15.2f - weight)
                    } else {
                        (weight - median) / (20.3f - weight)
                    }
                }

                57 -> {
                    val median = 17.7f
                    if (weight < median) {
                        (weight - median) / (15.3f - weight)
                    } else {
                        (weight - median) / (20.6f - weight)
                    }
                }

                58 -> {
                    val median = 17.9f
                    if (weight < median) {
                        (weight - median) / (15.5f - weight)
                    } else {
                        (weight - median) / (20.8f - weight)
                    }
                }

                59 -> {
                    val median = 18.0f
                    if (weight < median) {
                        (weight - median) / (15.6f - weight)
                    } else {
                        (weight - median) / (21.0f - weight)
                    }
                }

                60 -> {
                    val median = 18.2f
                    if (weight < median) {
                        (weight - median) / (15.8f - weight)
                    } else {
                        (weight - median) / (21.2f - weight)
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
fun rangeBPU(value: Float, birthDate: String, jkAnak: String): String {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val m3SD = 2.1f
                    val m2SD = 2.5f
                    val m1SD = 2.9f
                    val median = 3.3f
                    val p1SD = 3.9f
                    val p2SD = 4.4f
                    val p3SD = 5.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                1 -> {
                    val m3SD = 2.9f
                    val m2SD = 3.4f
                    val m1SD = 3.9f
                    val median = 4.5f
                    val p1SD = 5.1f
                    val p2SD = 5.8f
                    val p3SD = 6.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }


                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                2 -> {
                    val m3SD = 3.8f
                    val m2SD = 4.3f
                    val m1SD = 4.9f
                    val median = 5.6f
                    val p1SD = 6.3f
                    val p2SD = 7.1f
                    val p3SD = 8.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }


                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                3 -> {
                    val m3SD = 4.4f
                    val m2SD = 5.0f
                    val m1SD = 5.7f
                    val median = 6.4f
                    val p1SD = 7.2f
                    val p2SD = 8.0f
                    val p3SD = 9.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }


                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                4 -> {
                    val m3SD = 4.9f
                    val m2SD = 5.6f
                    val m1SD = 6.2f
                    val median = 7.0f
                    val p1SD = 7.8f
                    val p2SD = 8.7f
                    val p3SD = 9.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }


                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                5 -> {
                    val m3SD = 5.3f
                    val m2SD = 6.0f
                    val m1SD = 6.7f
                    val median = 7.5f
                    val p1SD = 8.4f
                    val p2SD = 9.3f
                    val p3SD = 10.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }


                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                6 -> {
                    val m3SD = 5.7f
                    val m2SD = 6.4f
                    val m1SD = 7.1f
                    val median = 7.9f
                    val p1SD = 8.8f
                    val p2SD = 9.8f
                    val p3SD = 10.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }


                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                7 -> {
                    val m3SD = 5.9f
                    val m2SD = 6.7f
                    val m1SD = 7.4f
                    val median = 8.3f
                    val p1SD = 9.2f
                    val p2SD = 10.3f
                    val p3SD = 11.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                8 -> {
                    val m3SD = 6.2f
                    val m2SD = 6.9f
                    val m1SD = 7.7f
                    val median = 8.6f
                    val p1SD = 9.6f
                    val p2SD = 10.7f
                    val p3SD = 11.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                9 -> {
                    val m3SD = 6.4f
                    val m2SD = 7.1f
                    val m1SD = 8.0f
                    val median = 8.9f
                    val p1SD = 9.9f
                    val p2SD = 11.0f
                    val p3SD = 12.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                10 -> {
                    val m3SD = 6.6f
                    val m2SD = 7.4f
                    val m1SD = 8.2f
                    val median = 9.2f
                    val p1SD = 10.2f
                    val p2SD = 11.4f
                    val p3SD = 12.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }


                11 -> {
                    val m3SD = 6.8f
                    val m2SD = 7.6f
                    val m1SD = 8.4f
                    val median = 9.4f
                    val p1SD = 10.5f
                    val p2SD = 11.7f
                    val p3SD = 13.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                12 -> {
                    val m3SD = 6.9f
                    val m2SD = 7.7f
                    val m1SD = 8.6f
                    val median = 9.6f
                    val p1SD = 10.8f
                    val p2SD = 12.0f
                    val p3SD = 13.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }


                13 -> {
                    val m3SD = 7.1f
                    val m2SD = 7.9f
                    val m1SD = 8.8f
                    val median = 9.9f
                    val p1SD = 11.0f
                    val p2SD = 12.3f
                    val p3SD = 13.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }


                14 -> {
                    val m3SD = 7.2f
                    val m2SD = 8.1f
                    val m1SD = 9.0f
                    val median = 10.1f
                    val p1SD = 11.3f
                    val p2SD = 12.6f
                    val p3SD = 14.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                15 -> {
                    val m3SD = 7.4f
                    val m2SD = 8.3f
                    val m1SD = 9.2f
                    val median = 10.3f
                    val p1SD = 11.5f
                    val p2SD = 12.8f
                    val p3SD = 14.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                16 -> {
                    val m3SD = 7.5f
                    val m2SD = 8.4f
                    val m1SD = 9.4f
                    val median = 10.5f
                    val p1SD = 11.7f
                    val p2SD = 13.1f
                    val p3SD = 14.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                17 -> {
                    val m3SD = 7.7f
                    val m2SD = 8.6f
                    val m1SD = 9.6f
                    val median = 10.7f
                    val p1SD = 12.0f
                    val p2SD = 13.4f
                    val p3SD = 14.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                18 -> {
                    val m3SD = 7.8f
                    val m2SD = 8.8f
                    val m1SD = 9.8f
                    val median = 10.9f
                    val p1SD = 12.2f
                    val p2SD = 13.7f
                    val p3SD = 15.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                19 -> {
                    val m3SD = 8.0f
                    val m2SD = 8.9f
                    val m1SD = 10.0f
                    val median = 11.1f
                    val p1SD = 12.5f
                    val p2SD = 13.9f
                    val p3SD = 15.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                20 -> {
                    val m3SD = 8.1f
                    val m2SD = 9.1f
                    val m1SD = 10.1f
                    val median = 11.3f
                    val p1SD = 12.7f
                    val p2SD = 14.2f
                    val p3SD = 15.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                21 -> {
                    val m3SD = 8.2f
                    val m2SD = 9.2f
                    val m1SD = 10.3f
                    val median = 11.5f
                    val p1SD = 12.9f
                    val p2SD = 14.5f
                    val p3SD = 16.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                22 -> {
                    val m3SD = 8.4f
                    val m2SD = 9.4f
                    val m1SD = 10.5f
                    val median = 11.8f
                    val p1SD = 13.2f
                    val p2SD = 14.7f
                    val p3SD = 16.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                23 -> {
                    val m3SD = 8.5f
                    val m2SD = 9.5f
                    val m1SD = 10.7f
                    val median = 12.0f
                    val p1SD = 13.4f
                    val p2SD = 15.0f
                    val p3SD = 16.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                24 -> {
                    val m3SD = 8.6f
                    val m2SD = 9.7f
                    val m1SD = 10.8f
                    val median = 12.2f
                    val p1SD = 13.6f
                    val p2SD = 15.3f
                    val p3SD = 17.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                25 -> {
                    val m3SD = 8.8f
                    val m2SD = 9.8f
                    val m1SD = 11.0f
                    val median = 12.4f
                    val p1SD = 13.9f
                    val p2SD = 15.5f
                    val p3SD = 17.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                26 -> {
                    val m3SD = 8.9f
                    val m2SD = 10.0f
                    val m1SD = 11.2f
                    val median = 12.5f
                    val p1SD = 14.1f
                    val p2SD = 15.8f
                    val p3SD = 17.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                27 -> {
                    val m3SD = 9.0f
                    val m2SD = 10.1f
                    val m1SD = 11.3f
                    val median = 12.7f
                    val p1SD = 14.3f
                    val p2SD = 16.1f
                    val p3SD = 18.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                28 -> {
                    val m3SD = 9.1f
                    val m2SD = 10.2f
                    val m1SD = 11.5f
                    val median = 12.9f
                    val p1SD = 14.5f
                    val p2SD = 16.3f
                    val p3SD = 18.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                29 -> {
                    val m3SD = 9.2f
                    val m2SD = 10.4f
                    val m1SD = 11.7f
                    val median = 13.1f
                    val p1SD = 14.8f
                    val p2SD = 16.6f
                    val p3SD = 18.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                30 -> {
                    val m3SD = 9.4f
                    val m2SD = 10.5f
                    val m1SD = 11.8f
                    val median = 13.3f
                    val p1SD = 15.0f
                    val p2SD = 16.9f
                    val p3SD = 19.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                31 -> {
                    val m3SD = 9.5f
                    val m2SD = 10.7f
                    val m1SD = 12.0f
                    val median = 13.5f
                    val p1SD = 15.2f
                    val p2SD = 17.1f
                    val p3SD = 19.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                32 -> {
                    val m3SD = 9.6f
                    val m2SD = 10.8f
                    val m1SD = 12.1f
                    val median = 13.7f
                    val p1SD = 15.4f
                    val p2SD = 17.4f
                    val p3SD = 19.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                33 -> {
                    val m3SD = 9.7f
                    val m2SD = 10.9f
                    val m1SD = 12.3f
                    val median = 13.8f
                    val p1SD = 15.6f
                    val p2SD = 17.6f
                    val p3SD = 19.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                34 -> {
                    val m3SD = 9.8f
                    val m2SD = 11.0f
                    val m1SD = 12.4f
                    val median = 14.0f
                    val p1SD = 15.8f
                    val p2SD = 17.8f
                    val p3SD = 20.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                35 -> {
                    val m3SD = 9.9f
                    val m2SD = 11.2f
                    val m1SD = 12.6f
                    val median = 14.2f
                    val p1SD = 16.0f
                    val p2SD = 18.1f
                    val p3SD = 20.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                36 -> {
                    val m3SD = 10.0f
                    val m2SD = 11.3f
                    val m1SD = 12.7f
                    val median = 14.3f
                    val p1SD = 16.2f
                    val p2SD = 18.3f
                    val p3SD = 20.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                37 -> {
                    val m3SD = 10.1f
                    val m2SD = 11.4f
                    val m1SD = 12.9f
                    val median = 14.5f
                    val p1SD = 16.4f
                    val p2SD = 18.6f
                    val p3SD = 21.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                38 -> {
                    val m3SD = 10.2f
                    val m2SD = 11.5f
                    val m1SD = 13.0f
                    val median = 14.7f
                    val p1SD = 16.6f
                    val p2SD = 18.8f
                    val p3SD = 21.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                39 -> {
                    val m3SD = 10.3f
                    val m2SD = 11.6f
                    val m1SD = 13.1f
                    val median = 14.8f
                    val p1SD = 16.8f
                    val p2SD = 19.0f
                    val p3SD = 21.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                40 -> {
                    val m3SD = 10.4f
                    val m2SD = 11.8f
                    val m1SD = 13.3f
                    val median = 15.0f
                    val p1SD = 17.0f
                    val p2SD = 19.3f
                    val p3SD = 21.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                41 -> {
                    val m3SD = 10.5f
                    val m2SD = 11.9f
                    val m1SD = 13.4f
                    val median = 15.2f
                    val p1SD = 17.2f
                    val p2SD = 19.5f
                    val p3SD = 22.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                42 -> {
                    val m3SD = 10.6f
                    val m2SD = 12.0f
                    val m1SD = 13.6f
                    val median = 15.3f
                    val p1SD = 17.4f
                    val p2SD = 19.7f
                    val p3SD = 22.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                43 -> {
                    val m3SD = 10.7f
                    val m2SD = 12.1f
                    val m1SD = 13.7f
                    val median = 15.5f
                    val p1SD = 17.6f
                    val p2SD = 20.0f
                    val p3SD = 22.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                44 -> {
                    val m3SD = 10.8f
                    val m2SD = 12.2f
                    val m1SD = 13.8f
                    val median = 15.7f
                    val p1SD = 17.8f
                    val p2SD = 20.2f
                    val p3SD = 23.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                45 -> {
                    val m3SD = 10.9f
                    val m2SD = 12.4f
                    val m1SD = 14.0f
                    val median = 15.8f
                    val p1SD = 18.0f
                    val p2SD = 20.5f
                    val p3SD = 23.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                46 -> {
                    val m3SD = 11.0f
                    val m2SD = 12.5f
                    val m1SD = 14.1f
                    val median = 16.0f
                    val p1SD = 18.2f
                    val p2SD = 20.7f
                    val p3SD = 23.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                47 -> {
                    val m3SD = 11.1f
                    val m2SD = 12.6f
                    val m1SD = 14.3f
                    val median = 16.2f
                    val p1SD = 18.4f
                    val p2SD = 20.9f
                    val p3SD = 23.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                48 -> {
                    val m3SD = 11.2f
                    val m2SD = 12.7f
                    val m1SD = 14.4f
                    val median = 16.3f
                    val p1SD = 18.6f
                    val p2SD = 21.2f
                    val p3SD = 24.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                49 -> {
                    val m3SD = 11.3f
                    val m2SD = 12.8f
                    val m1SD = 14.5f
                    val median = 16.5f
                    val p1SD = 18.8f
                    val p2SD = 21.4f
                    val p3SD = 24.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                50 -> {
                    val m3SD = 11.4f
                    val m2SD = 12.9f
                    val m1SD = 14.7f
                    val median = 16.7f
                    val p1SD = 19.0f
                    val p2SD = 21.7f
                    val p3SD = 24.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                51 -> {
                    val m3SD = 11.5f
                    val m2SD = 13.1f
                    val m1SD = 14.8f
                    val median = 16.8f
                    val p1SD = 19.2f
                    val p2SD = 21.9f
                    val p3SD = 25.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                52 -> {
                    val m3SD = 11.6f
                    val m2SD = 13.2f
                    val m1SD = 15.0f
                    val median = 17.0f
                    val p1SD = 19.4f
                    val p2SD = 22.2f
                    val p3SD = 25.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                53 -> {
                    val m3SD = 11.7f
                    val m2SD = 13.3f
                    val m1SD = 15.1f
                    val median = 17.2f
                    val p1SD = 19.6f
                    val p2SD = 22.4f
                    val p3SD = 25.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                54 -> {
                    val m3SD = 11.8f
                    val m2SD = 13.4f
                    val m1SD = 15.2f
                    val median = 17.3f
                    val p1SD = 19.8f
                    val p2SD = 22.7f
                    val p3SD = 26.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                55 -> {
                    val m3SD = 11.9f
                    val m2SD = 13.5f
                    val m1SD = 15.4f
                    val median = 17.5f
                    val p1SD = 20.0f
                    val p2SD = 22.9f
                    val p3SD = 26.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                56 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.6f
                    val m1SD = 15.5f
                    val median = 17.7f
                    val p1SD = 20.2f
                    val p2SD = 23.2f
                    val p3SD = 26.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                57 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.7f
                    val m1SD = 15.6f
                    val median = 17.8f
                    val p1SD = 20.4f
                    val p2SD = 23.4f
                    val p3SD = 26.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                58 -> {
                    val m3SD = 12.2f
                    val m2SD = 13.8f
                    val m1SD = 15.8f
                    val median = 18.0f
                    val p1SD = 20.6f
                    val p2SD = 23.7f
                    val p3SD = 27.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                59 -> {
                    val m3SD = 12.3f
                    val m2SD = 14.0f
                    val m1SD = 15.9f
                    val median = 18.2f
                    val p1SD = 20.8f
                    val p2SD = 23.9f
                    val p3SD = 27.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                60 -> {
                    val m3SD = 12.4f
                    val m2SD = 14.1f
                    val m1SD = 16.0f
                    val median = 18.3f
                    val p1SD = 21.0f
                    val p2SD = 24.2f
                    val p3SD = 27.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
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
                    val m3SD = 2.0f
                    val m2SD = 2.4f
                    val m1SD = 2.8f
                    val median = 3.2f
                    val p1SD = 3.7f
                    val p2SD = 4.2f
                    val p3SD = 4.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                1 -> {
                    val m3SD = 2.7f
                    val m2SD = 3.2f
                    val m1SD = 3.6f
                    val median = 4.2f
                    val p1SD = 4.8f
                    val p2SD = 5.5f
                    val p3SD = 6.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                2 -> {
                    val m3SD = 3.4f
                    val m2SD = 3.9f
                    val m1SD = 4.5f
                    val median = 5.1f
                    val p1SD = 5.8f
                    val p2SD = 6.6f
                    val p3SD = 7.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                3 -> {
                    val m3SD = 4.0f
                    val m2SD = 4.5f
                    val m1SD = 5.2f
                    val median = 5.8f
                    val p1SD = 6.6f
                    val p2SD = 7.5f
                    val p3SD = 8.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                4 -> {
                    val m3SD = 4.4f
                    val m2SD = 5.0f
                    val m1SD = 5.7f
                    val median = 6.4f
                    val p1SD = 7.3f
                    val p2SD = 8.2f
                    val p3SD = 9.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                5 -> {
                    val m3SD = 4.8f
                    val m2SD = 5.4f
                    val m1SD = 6.1f
                    val median = 6.9f
                    val p1SD = 7.8f
                    val p2SD = 8.8f
                    val p3SD = 10.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                6 -> {
                    val m3SD = 5.1f
                    val m2SD = 5.7f
                    val m1SD = 6.5f
                    val median = 7.3f
                    val p1SD = 8.2f
                    val p2SD = 9.3f
                    val p3SD = 10.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                7 -> {
                    val m3SD = 5.3f
                    val m2SD = 6.0f
                    val m1SD = 6.8f
                    val median = 7.6f
                    val p1SD = 8.6f
                    val p2SD = 9.8f
                    val p3SD = 11.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                8 -> {
                    val m3SD = 5.6f
                    val m2SD = 6.3f
                    val m1SD = 7.0f
                    val median = 7.9f
                    val p1SD = 9.0f
                    val p2SD = 10.2f
                    val p3SD = 11.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                9 -> {
                    val m3SD = 5.8f
                    val m2SD = 6.5f
                    val m1SD = 7.3f
                    val median = 8.2f
                    val p1SD = 9.3f
                    val p2SD = 10.5f
                    val p3SD = 12.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                10 -> {
                    val m3SD = 5.9f
                    val m2SD = 6.7f
                    val m1SD = 7.5f
                    val median = 8.5f
                    val p1SD = 9.6f
                    val p2SD = 10.9f
                    val p3SD = 12.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                11 -> {
                    val m3SD = 6.1f
                    val m2SD = 6.9f
                    val m1SD = 7.7f
                    val median = 8.7f
                    val p1SD = 9.9f
                    val p2SD = 11.2f
                    val p3SD = 12.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                12 -> {
                    val m3SD = 6.3f
                    val m2SD = 7.0f
                    val m1SD = 7.9f
                    val median = 8.9f
                    val p1SD = 10.1f
                    val p2SD = 11.5f
                    val p3SD = 13.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                13 -> {
                    val m3SD = 6.4f
                    val m2SD = 7.2f
                    val m1SD = 8.1f
                    val median = 9.2f
                    val p1SD = 10.4f
                    val p2SD = 11.8f
                    val p3SD = 13.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                14 -> {
                    val m3SD = 6.6f
                    val m2SD = 7.4f
                    val m1SD = 8.3f
                    val median = 9.4f
                    val p1SD = 10.6f
                    val p2SD = 12.1f
                    val p3SD = 13.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                15 -> {
                    val m3SD = 6.7f
                    val m2SD = 7.6f
                    val m1SD = 8.5f
                    val median = 9.6f
                    val p1SD = 10.9f
                    val p2SD = 12.4f
                    val p3SD = 14.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                16 -> {
                    val m3SD = 6.9f
                    val m2SD = 7.7f
                    val m1SD = 8.7f
                    val median = 9.8f
                    val p1SD = 11.1f
                    val p2SD = 12.6f
                    val p3SD = 14.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                17 -> {
                    val m3SD = 7.0f
                    val m2SD = 7.9f
                    val m1SD = 8.9f
                    val median = 10.0f
                    val p1SD = 11.4f
                    val p2SD = 12.9f
                    val p3SD = 14.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                18 -> {
                    val m3SD = 7.2f
                    val m2SD = 8.1f
                    val m1SD = 9.1f
                    val median = 10.2f
                    val p1SD = 11.6f
                    val p2SD = 13.2f
                    val p3SD = 15.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                19 -> {
                    val m3SD = 7.3f
                    val m2SD = 8.2f
                    val m1SD = 9.2f
                    val median = 10.4f
                    val p1SD = 11.8f
                    val p2SD = 13.5f
                    val p3SD = 15.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                20 -> {
                    val m3SD = 7.5f
                    val m2SD = 8.4f
                    val m1SD = 9.4f
                    val median = 10.6f
                    val p1SD = 12.1f
                    val p2SD = 13.7f
                    val p3SD = 15.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                21 -> {
                    val m3SD = 7.6f
                    val m2SD = 8.6f
                    val m1SD = 9.6f
                    val median = 10.9f
                    val p1SD = 12.3f
                    val p2SD = 14.0f
                    val p3SD = 16.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                22 -> {
                    val m3SD = 7.8f
                    val m2SD = 8.7f
                    val m1SD = 9.8f
                    val median = 11.1f
                    val p1SD = 12.5f
                    val p2SD = 14.3f
                    val p3SD = 16.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                23 -> {
                    val m3SD = 7.9f
                    val m2SD = 8.9f
                    val m1SD = 10.0f
                    val median = 11.3f
                    val p1SD = 12.8f
                    val p2SD = 14.6f
                    val p3SD = 16.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                24 -> {
                    val m3SD = 8.1f
                    val m2SD = 9.0f
                    val m1SD = 10.2f
                    val median = 11.5f
                    val p1SD = 13.0f
                    val p2SD = 14.8f
                    val p3SD = 17.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                25 -> {
                    val m3SD = 8.2f
                    val m2SD = 9.2f
                    val m1SD = 10.3f
                    val median = 11.7f
                    val p1SD = 13.3f
                    val p2SD = 15.1f
                    val p3SD = 17.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                26 -> {
                    val m3SD = 8.4f
                    val m2SD = 9.4f
                    val m1SD = 10.5f
                    val median = 11.9f
                    val p1SD = 13.5f
                    val p2SD = 15.4f
                    val p3SD = 17.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                27 -> {
                    val m3SD = 8.5f
                    val m2SD = 9.5f
                    val m1SD = 10.7f
                    val median = 12.1f
                    val p1SD = 13.7f
                    val p2SD = 15.7f
                    val p3SD = 18.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                28 -> {
                    val m3SD = 8.6f
                    val m2SD = 9.7f
                    val m1SD = 10.9f
                    val median = 12.3f
                    val p1SD = 14.0f
                    val p2SD = 16.0f
                    val p3SD = 18.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                29 -> {
                    val m3SD = 8.8f
                    val m2SD = 9.8f
                    val m1SD = 11.1f
                    val median = 12.5f
                    val p1SD = 14.2f
                    val p2SD = 16.2f
                    val p3SD = 18.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                30 -> {
                    val m3SD = 8.9f
                    val m2SD = 10.0f
                    val m1SD = 11.2f
                    val median = 12.7f
                    val p1SD = 14.4f
                    val p2SD = 16.5f
                    val p3SD = 19.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                31 -> {
                    val m3SD = 9.0f
                    val m2SD = 10.1f
                    val m1SD = 11.4f
                    val median = 12.9f
                    val p1SD = 14.7f
                    val p2SD = 16.8f
                    val p3SD = 19.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                32 -> {
                    val m3SD = 9.1f
                    val m2SD = 10.3f
                    val m1SD = 11.6f
                    val median = 13.1f
                    val p1SD = 14.9f
                    val p2SD = 17.1f
                    val p3SD = 19.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                33 -> {
                    val m3SD = 9.3f
                    val m2SD = 10.4f
                    val m1SD = 11.7f
                    val median = 13.3f
                    val p1SD = 15.1f
                    val p2SD = 17.3f
                    val p3SD = 20.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                34 -> {
                    val m3SD = 9.4f
                    val m2SD = 10.5f
                    val m1SD = 11.9f
                    val median = 13.5f
                    val p1SD = 15.4f
                    val p2SD = 17.6f
                    val p3SD = 20.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                35 -> {
                    val m3SD = 9.5f
                    val m2SD = 10.7f
                    val m1SD = 12.0f
                    val median = 13.7f
                    val p1SD = 15.6f
                    val p2SD = 17.9f
                    val p3SD = 20.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                36 -> {
                    val m3SD = 9.6f
                    val m2SD = 10.8f
                    val m1SD = 12.2f
                    val median = 13.9f
                    val p1SD = 15.8f
                    val p2SD = 18.1f
                    val p3SD = 20.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                37 -> {
                    val m3SD = 9.7f
                    val m2SD = 10.9f
                    val m1SD = 12.4f
                    val median = 14.0f
                    val p1SD = 16.0f
                    val p2SD = 18.4f
                    val p3SD = 21.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                38 -> {
                    val m3SD = 9.8f
                    val m2SD = 11.1f
                    val m1SD = 12.5f
                    val median = 14.2f
                    val p1SD = 16.3f
                    val p2SD = 18.7f
                    val p3SD = 21.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                39 -> {
                    val m3SD = 9.9f
                    val m2SD = 11.2f
                    val m1SD = 12.7f
                    val median = 14.4f
                    val p1SD = 16.5f
                    val p2SD = 19.0f
                    val p3SD = 22.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                40 -> {
                    val m3SD = 10.1f
                    val m2SD = 11.3f
                    val m1SD = 12.8f
                    val median = 14.6f
                    val p1SD = 16.7f
                    val p2SD = 19.2f
                    val p3SD = 22.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                41 -> {
                    val m3SD = 10.2f
                    val m2SD = 11.5f
                    val m1SD = 13.0f
                    val median = 14.8f
                    val p1SD = 16.9f
                    val p2SD = 19.5f
                    val p3SD = 22.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                42 -> {
                    val m3SD = 10.3f
                    val m2SD = 11.6f
                    val m1SD = 13.1f
                    val median = 14.9f
                    val p1SD = 17.0f
                    val p2SD = 19.8f
                    val p3SD = 23.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                43 -> {
                    val m3SD = 10.4f
                    val m2SD = 11.7f
                    val m1SD = 13.3f
                    val median = 15.0f
                    val p1SD = 17.2f
                    val p2SD = 20.1f
                    val p3SD = 23.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                44 -> {
                    val m3SD = 10.5f
                    val m2SD = 11.8f
                    val m1SD = 13.4f
                    val median = 15.2f
                    val p1SD = 17.4f
                    val p2SD = 20.4f
                    val p3SD = 23.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                45 -> {
                    val m3SD = 10.6f
                    val m2SD = 12.0f
                    val m1SD = 13.6f
                    val median = 15.3f
                    val p1SD = 17.6f
                    val p2SD = 20.7f
                    val p3SD = 24.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                46 -> {
                    val m3SD = 10.7f
                    val m2SD = 12.1f
                    val m1SD = 13.7f
                    val median = 15.5f
                    val p1SD = 17.8f
                    val p2SD = 20.9f
                    val p3SD = 24.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                47 -> {
                    val m3SD = 10.8f
                    val m2SD = 12.2f
                    val m1SD = 13.9f
                    val median = 15.7f
                    val p1SD = 18.1f
                    val p2SD = 20.9f
                    val p3SD = 24.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                48 -> {
                    val m3SD = 10.9f
                    val m2SD = 12.3f
                    val m1SD = 14.0f
                    val median = 16.1f
                    val p1SD = 18.5f
                    val p2SD = 21.5f
                    val p3SD = 25.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                49 -> {
                    val m3SD = 11.0f
                    val m2SD = 12.4f
                    val m1SD = 14.2f
                    val median = 16.3f
                    val p1SD = 18.8f
                    val p2SD = 21.8f
                    val p3SD = 25.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                50 -> {
                    val m3SD = 11.1f
                    val m2SD = 12.6f
                    val m1SD = 14.3f
                    val median = 16.4f
                    val p1SD = 19.0f
                    val p2SD = 22.1f
                    val p3SD = 25.9f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                51 -> {
                    val m3SD = 11.2f
                    val m2SD = 12.7f
                    val m1SD = 14.5f
                    val median = 16.6f
                    val p1SD = 19.2f
                    val p2SD = 22.4f
                    val p3SD = 26.3f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                52 -> {
                    val m3SD = 11.3f
                    val m2SD = 12.8f
                    val m1SD = 14.6f
                    val median = 16.8f
                    val p1SD = 19.4f
                    val p2SD = 22.6f
                    val p3SD = 26.6f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                53 -> {
                    val m3SD = 11.4f
                    val m2SD = 12.9f
                    val m1SD = 14.8f
                    val median = 17.0f
                    val p1SD = 19.7f
                    val p2SD = 22.9f
                    val p3SD = 27.0f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                54 -> {
                    val m3SD = 11.5f
                    val m2SD = 13.0f
                    val m1SD = 14.9f
                    val median = 17.2f
                    val p1SD = 19.9f
                    val p2SD = 23.2f
                    val p3SD = 27.4f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                55 -> {
                    val m3SD = 11.6f
                    val m2SD = 13.2f
                    val m1SD = 15.1f
                    val median = 17.3f
                    val p1SD = 20.1f
                    val p2SD = 23.5f
                    val p3SD = 27.7f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                56 -> {
                    val m3SD = 11.7f
                    val m2SD = 13.3f
                    val m1SD = 15.2f
                    val median = 17.5f
                    val p1SD = 20.3f
                    val p2SD = 23.8f
                    val p3SD = 28.1f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                57 -> {
                    val m3SD = 11.8f
                    val m2SD = 13.4f
                    val m1SD = 15.3f
                    val median = 17.7f
                    val p1SD = 20.6f
                    val p2SD = 24.1f
                    val p3SD = 28.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                58 -> {
                    val m3SD = 11.9f
                    val m2SD = 13.5f
                    val m1SD = 15.5f
                    val median = 17.9f
                    val p1SD = 20.8f
                    val p2SD = 24.4f
                    val p3SD = 28.8f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                59 -> {
                    val m3SD = 12.0f
                    val m2SD = 13.6f
                    val m1SD = 15.6f
                    val median = 18.0f
                    val p1SD = 21.0f
                    val p2SD = 24.6f
                    val p3SD = 29.2f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                60 -> {
                    val m3SD = 12.1f
                    val m2SD = 13.7f
                    val m1SD = 15.8f
                    val median = 18.2f
                    val p1SD = 21.2f
                    val p2SD = 24.9f
                    val p3SD = 29.5f

                    when {
                        value < m3SD -> {
                            "Berat Badan Sangat Kurang"
                        }

                        value in m3SD..<m2SD -> {
                            "Berat Badan Kurang"
                        }

                        value in m2SD..p1SD -> {
                            "Normal"
                        }

                        value > p1SD -> {
                            "Berisiko Berat Badan Lebih"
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