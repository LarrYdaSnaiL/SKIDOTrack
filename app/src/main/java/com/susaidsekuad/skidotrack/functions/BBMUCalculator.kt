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