package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi


@RequiresApi(Build.VERSION_CODES.O)
fun calculateTPU(height: Float, birthDate: String, jkAnak: String, jenisUkur: String): Float {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val median = 49.9f
                    if (height < median) {
                        (height - median) / (48.0f - height)
                    } else {
                        (height - median) / (51.8f - height)
                    }
                }

                1 -> {
                    val median = 54.7f
                    if (height < median) {
                        (height - median) / (52.8f - height)
                    } else {
                        (height - median) / (56.7f - height)
                    }
                }

                2 -> {
                    val median = 58.4f
                    if (height < median) {
                        (height - median) / (56.4f - height)
                    } else {
                        (height - median) / (60.4f - height)
                    }
                }

                3 -> {
                    val median = 61.4f
                    if (height < median) {
                        (height - median) / (59.4f - height)
                    } else {
                        (height - median) / (63.5f - height)
                    }
                }

                4 -> {
                    val median = 63.9f
                    if (height < median) {
                        (height - median) / (61.8f - height)
                    } else {
                        (height - median) / (66.0f - height)
                    }
                }

                5 -> {
                    val median = 65.9f
                    if (height < median) {
                        (height - median) / (63.8f - height)
                    } else {
                        (height - median) / (68.0f - height)
                    }
                }

                6 -> {
                    val median = 67.6f
                    if (height < median) {
                        (height - median) / (65.5f - height)
                    } else {
                        (height - median) / (69.8f - height)
                    }
                }

                7 -> {
                    val median = 69.2f
                    if (height < median) {
                        (height - median) / (67.0f - height)
                    } else {
                        (height - median) / (71.3f - height)
                    }
                }

                8 -> {
                    val median = 70.6f
                    if (height < median) {
                        (height - median) / (68.4f - height)
                    } else {
                        (height - median) / (72.8f - height)
                    }
                }

                9 -> {
                    val median = 72.0f
                    if (height < median) {
                        (height - median) / (69.7f - height)
                    } else {
                        (height - median) / (74.2f - height)
                    }
                }

                10 -> {
                    val median = 73.3f
                    if (height < median) {
                        (height - median) / (71.0f - height)
                    } else {
                        (height - median) / (75.6f - height)
                    }
                }

                11 -> {
                    val median = 74.5f
                    if (height < median) {
                        (height - median) / (72.2f - height)
                    } else {
                        (height - median) / (76.9f - height)
                    }
                }

                12 -> {
                    val median = 75.7f
                    if (height < median) {
                        (height - median) / (73.4f - height)
                    } else {
                        (height - median) / (78.1f - height)
                    }
                }

                13 -> {
                    val median = 76.9f
                    if (height < median) {
                        (height - median) / (74.5f - height)
                    } else {
                        (height - median) / (79.3f - height)
                    }
                }

                14 -> {
                    val median = 78.0f
                    if (height < median) {
                        (height - median) / (75.6f - height)
                    } else {
                        (height - median) / (80.5f - height)
                    }
                }

                15 -> {
                    val median = 79.1f
                    if (height < median) {
                        (height - median) / (76.6f - height)
                    } else {
                        (height - median) / (81.7f - height)
                    }
                }

                16 -> {
                    val median = 80.2f
                    if (height < median) {
                        (height - median) / (77.6f - height)
                    } else {
                        (height - median) / (82.8f - height)
                    }
                }

                17 -> {
                    val median = 81.2f
                    if (height < median) {
                        (height - median) / (78.6f - height)
                    } else {
                        (height - median) / (83.9f - height)
                    }
                }

                18 -> {
                    val median = 82.3f
                    if (height < median) {
                        (height - median) / (79.6f - height)
                    } else {
                        (height - median) / (85.0f - height)
                    }
                }

                19 -> {
                    val median = 83.2f
                    if (height < median) {
                        (height - median) / (80.5f - height)
                    } else {
                        (height - median) / (86.0f - height)
                    }
                }

                20 -> {
                    val median = 84.2f
                    if (height < median) {
                        (height - median) / (81.4f - height)
                    } else {
                        (height - median) / (87.0f - height)
                    }
                }

                21 -> {
                    val median = 85.1f
                    if (height < median) {
                        (height - median) / (82.3f - height)
                    } else {
                        (height - median) / (88.0f - height)
                    }
                }

                22 -> {
                    val median = 86.0f
                    if (height < median) {
                        (height - median) / (83.1f - height)
                    } else {
                        (height - median) / (89.0f - height)
                    }
                }

                23 -> {
                    val median = 86.9f
                    if (height < median) {
                        (height - median) / (83.9f - height)
                    } else {
                        (height - median) / (89.9f - height)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 87.8f
                        if (height < median) {
                            (height - median) / (84.8f - height)
                        } else {
                            (height - median) / (90.9f - height)
                        }
                    } else {
                        val median = 87.1f
                        if (height < median) {
                            (height - median) / (84.1f - height)
                        } else {
                            (height - median) / (90.2f - height)
                        }
                    }
                }

                25 -> {
                    val median = 88.0f
                    if (height < median) {
                        (height - median) / (84.9f - height)
                    } else {
                        (height - median) / (91.1f - height)
                    }
                }

                26 -> {
                    val median = 88.8f
                    if (height < median) {
                        (height - median) / (85.6f - height)
                    } else {
                        (height - median) / (92.0f - height)
                    }
                }

                27 -> {
                    val median = 89.6f
                    if (height < median) {
                        (height - median) / (86.4f - height)
                    } else {
                        (height - median) / (92.9f - height)
                    }
                }

                28 -> {
                    val median = 90.4f
                    if (height < median) {
                        (height - median) / (87.1f - height)
                    } else {
                        (height - median) / (93.7f - height)
                    }
                }

                29 -> {
                    val median = 91.2f
                    if (height < median) {
                        (height - median) / (87.8f - height)
                    } else {
                        (height - median) / (94.5f - height)
                    }
                }

                30 -> {
                    val median = 91.9f
                    if (height < median) {
                        (height - median) / (88.5f - height)
                    } else {
                        (height - median) / (95.3f - height)
                    }
                }

                31 -> {
                    val median = 92.7f
                    if (height < median) {
                        (height - median) / (89.2f - height)
                    } else {
                        (height - median) / (96.1f - height)
                    }
                }

                32 -> {
                    val median = 93.4f
                    if (height < median) {
                        (height - median) / (89.9f - height)
                    } else {
                        (height - median) / (96.9f - height)
                    }
                }

                33 -> {
                    val median = 94.1f
                    if (height < median) {
                        (height - median) / (90.5f - height)
                    } else {
                        (height - median) / (97.6f - height)
                    }
                }

                34 -> {
                    val median = 94.8f
                    if (height < median) {
                        (height - median) / (91.1f - height)
                    } else {
                        (height - median) / (98.4f - height)
                    }
                }

                35 -> {
                    val median = 95.4f
                    if (height < median) {
                        (height - median) / (91.8f - height)
                    } else {
                        (height - median) / (99.1f - height)
                    }
                }

                36 -> {
                    val median = 96.1f
                    if (height < median) {
                        (height - median) / (92.4f - height)
                    } else {
                        (height - median) / (99.8f - height)
                    }
                }

                37 -> {
                    val median = 96.7f
                    if (height < median) {
                        (height - median) / (93.0f - height)
                    } else {
                        (height - median) / (100.5f - height)
                    }
                }

                38 -> {
                    val median = 97.4f
                    if (height < median) {
                        (height - median) / (93.6f - height)
                    } else {
                        (height - median) / (101.2f - height)
                    }
                }

                39 -> {
                    val median = 98.0f
                    if (height < median) {
                        (height - median) / (94.2f - height)
                    } else {
                        (height - median) / (101.8f - height)
                    }
                }

                40 -> {
                    val median = 98.6f
                    if (height < median) {
                        (height - median) / (94.7f - height)
                    } else {
                        (height - median) / (102.5f - height)
                    }
                }

                41 -> {
                    val median = 99.2f
                    if (height < median) {
                        (height - median) / (95.3f - height)
                    } else {
                        (height - median) / (103.2f - height)
                    }
                }

                42 -> {
                    val median = 99.9f
                    if (height < median) {
                        (height - median) / (95.9f - height)
                    } else {
                        (height - median) / (103.8f - height)
                    }
                }

                43 -> {
                    val median = 100.4f
                    if (height < median) {
                        (height - median) / (96.4f - height)
                    } else {
                        (height - median) / (104.5f - height)
                    }
                }

                44 -> {
                    val median = 101.0f
                    if (height < median) {
                        (height - median) / (97.0f - height)
                    } else {
                        (height - median) / (105.1f - height)
                    }
                }

                45 -> {
                    val median = 101.6f
                    if (height < median) {
                        (height - median) / (97.5f - height)
                    } else {
                        (height - median) / (105.7f - height)
                    }
                }

                46 -> {
                    val median = 102.2f
                    if (height < median) {
                        (height - median) / (98.1f - height)
                    } else {
                        (height - median) / (106.3f - height)
                    }
                }

                47 -> {
                    val median = 102.8f
                    if (height < median) {
                        (height - median) / (98.6f - height)
                    } else {
                        (height - median) / (106.9f - height)
                    }
                }

                48 -> {
                    val median = 103.3f
                    if (height < median) {
                        (height - median) / (99.1f - height)
                    } else {
                        (height - median) / (107.5f - height)
                    }
                }

                49 -> {
                    val median = 103.9f
                    if (height < median) {
                        (height - median) / (99.7f - height)
                    } else {
                        (height - median) / (108.1f - height)
                    }
                }

                50 -> {
                    val median = 104.4f
                    if (height < median) {
                        (height - median) / (100.2f - height)
                    } else {
                        (height - median) / (108.7f - height)
                    }
                }

                51 -> {
                    val median = 105.0f
                    if (height < median) {
                        (height - median) / (100.7f - height)
                    } else {
                        (height - median) / (109.3f - height)
                    }
                }

                52 -> {
                    val median = 105.6f
                    if (height < median) {
                        (height - median) / (101.2f - height)
                    } else {
                        (height - median) / (109.9f - height)
                    }
                }

                53 -> {
                    val median = 106.1f
                    if (height < median) {
                        (height - median) / (101.7f - height)
                    } else {
                        (height - median) / (110.5f - height)
                    }
                }

                54 -> {
                    val median = 106.7f
                    if (height < median) {
                        (height - median) / (102.3f - height)
                    } else {
                        (height - median) / (111.1f - height)
                    }
                }

                55 -> {
                    val median = 107.2f
                    if (height < median) {
                        (height - median) / (102.8f - height)
                    } else {
                        (height - median) / (111.7f - height)
                    }
                }

                56 -> {
                    val median = 107.8f
                    if (height < median) {
                        (height - median) / (103.3f - height)
                    } else {
                        (height - median) / (112.3f - height)
                    }
                }

                57 -> {
                    val median = 108.3f
                    if (height < median) {
                        (height - median) / (103.8f - height)
                    } else {
                        (height - median) / (112.8f - height)
                    }
                }

                58 -> {
                    val median = 108.9f
                    if (height < median) {
                        (height - median) / (104.3f - height)
                    } else {
                        (height - median) / (113.4f - height)
                    }
                }

                59 -> {
                    val median = 109.4f
                    if (height < median) {
                        (height - median) / (104.8f - height)
                    } else {
                        (height - median) / (114.0f - height)
                    }
                }

                60 -> {
                    val median = 110.0f
                    if (height < median) {
                        (height - median) / (105.3f - height)
                    } else {
                        (height - median) / (114.6f - height)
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
                    val median = 49.1f
                    if (height < median) {
                        (height - median) / (47.3f - height)
                    } else {
                        (height - median) / (51.0f - height)
                    }
                }

                1 -> {
                    val median = 53.7f
                    if (height < median) {
                        (height - median) / (51.7f - height)
                    } else {
                        (height - median) / (55.6f - height)
                    }
                }

                2 -> {
                    val median = 57.1f
                    if (height < median) {
                        (height - median) / (55.0f - height)
                    } else {
                        (height - median) / (59.1f - height)
                    }
                }

                3 -> {
                    val median = 59.8f
                    if (height < median) {
                        (height - median) / (57.7f - height)
                    } else {
                        (height - median) / (61.9f - height)
                    }
                }

                4 -> {
                    val median = 62.1f
                    if (height < median) {
                        (height - median) / (59.9f - height)
                    } else {
                        (height - median) / (64.3f - height)
                    }
                }

                5 -> {
                    val median = 64.0f
                    if (height < median) {
                        (height - median) / (61.8f - height)
                    } else {
                        (height - median) / (66.2f - height)
                    }
                }

                6 -> {
                    val median = 65.7f
                    if (height < median) {
                        (height - median) / (63.5f - height)
                    } else {
                        (height - median) / (68.0f - height)
                    }
                }

                7 -> {
                    val median = 67.3f
                    if (height < median) {
                        (height - median) / (65.0f - height)
                    } else {
                        (height - median) / (69.6f - height)
                    }
                }

                8 -> {
                    val median = 68.7f
                    if (height < median) {
                        (height - median) / (66.4f - height)
                    } else {
                        (height - median) / (71.1f - height)
                    }
                }

                9 -> {
                    val median = 70.1f
                    if (height < median) {
                        (height - median) / (67.7f - height)
                    } else {
                        (height - median) / (72.6f - height)
                    }
                }

                10 -> {
                    val median = 71.5f
                    if (height < median) {
                        (height - median) / (69.0f - height)
                    } else {
                        (height - median) / (73.9f - height)
                    }
                }

                11 -> {
                    val median = 72.8f
                    if (height < median) {
                        (height - median) / (70.3f - height)
                    } else {
                        (height - median) / (75.3f - height)
                    }
                }

                12 -> {
                    val median = 74.0f
                    if (height < median) {
                        (height - median) / (71.4f - height)
                    } else {
                        (height - median) / (76.6f - height)
                    }
                }

                13 -> {
                    val median = 75.2f
                    if (height < median) {
                        (height - median) / (72.6f - height)
                    } else {
                        (height - median) / (77.8f - height)
                    }
                }

                14 -> {
                    val median = 76.4f
                    if (height < median) {
                        (height - median) / (73.7f - height)
                    } else {
                        (height - median) / (79.1f - height)
                    }
                }

                15 -> {
                    val median = 77.5f
                    if (height < median) {
                        (height - median) / (74.8f - height)
                    } else {
                        (height - median) / (80.2f - height)
                    }
                }

                16 -> {
                    val median = 78.6f
                    if (height < median) {
                        (height - median) / (75.8f - height)
                    } else {
                        (height - median) / (81.4f - height)
                    }
                }

                17 -> {
                    val median = 79.7f
                    if (height < median) {
                        (height - median) / (76.8f - height)
                    } else {
                        (height - median) / (82.5f - height)
                    }
                }

                18 -> {
                    val median = 80.7f
                    if (height < median) {
                        (height - median) / (77.8f - height)
                    } else {
                        (height - median) / (83.6f - height)
                    }
                }

                19 -> {
                    val median = 81.7f
                    if (height < median) {
                        (height - median) / (78.8f - height)
                    } else {
                        (height - median) / (84.7f - height)
                    }
                }

                20 -> {
                    val median = 82.7f
                    if (height < median) {
                        (height - median) / (79.7f - height)
                    } else {
                        (height - median) / (85.7f - height)
                    }
                }

                21 -> {
                    val median = 83.7f
                    if (height < median) {
                        (height - median) / (80.6f - height)
                    } else {
                        (height - median) / (86.7f - height)
                    }
                }

                22 -> {
                    val median = 84.6f
                    if (height < median) {
                        (height - median) / (81.5f - height)
                    } else {
                        (height - median) / (87.7f - height)
                    }
                }

                23 -> {
                    val median = 85.5f
                    if (height < median) {
                        (height - median) / (82.3f - height)
                    } else {
                        (height - median) / (88.7f - height)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 86.4f
                        if (height < median) {
                            (height - median) / (83.2f - height)
                        } else {
                            (height - median) / (89.6f - height)
                        }
                    } else {
                        val median = 85.7f
                        if (height < median) {
                            (height - median) / (82.5f - height)
                        } else {
                            (height - median) / (88.9f - height)
                        }
                    }
                }

                25 -> {
                    val median = 86.6f
                    if (height < median) {
                        (height - median) / (83.3f - height)
                    } else {
                        (height - median) / (89.9f - height)
                    }
                }

                26 -> {
                    val median = 87.4f
                    if (height < median) {
                        (height - median) / (84.1f - height)
                    } else {
                        (height - median) / (90.8f - height)
                    }
                }

                27 -> {
                    val median = 88.3f
                    if (height < median) {
                        (height - median) / (84.9f - height)
                    } else {
                        (height - median) / (91.7f - height)
                    }
                }

                28 -> {
                    val median = 89.1f
                    if (height < median) {
                        (height - median) / (85.7f - height)
                    } else {
                        (height - median) / (92.5f - height)
                    }
                }

                29 -> {
                    val median = 89.9f
                    if (height < median) {
                        (height - median) / (86.4f - height)
                    } else {
                        (height - median) / (93.4f - height)
                    }
                }

                30 -> {
                    val median = 90.7f
                    if (height < median) {
                        (height - median) / (87.1f - height)
                    } else {
                        (height - median) / (94.2f - height)
                    }
                }

                31 -> {
                    val median = 91.4f
                    if (height < median) {
                        (height - median) / (87.9f - height)
                    } else {
                        (height - median) / (95.0f - height)
                    }
                }

                32 -> {
                    val median = 92.2f
                    if (height < median) {
                        (height - median) / (88.6f - height)
                    } else {
                        (height - median) / (95.8f - height)
                    }
                }

                33 -> {
                    val median = 92.9f
                    if (height < median) {
                        (height - median) / (89.3f - height)
                    } else {
                        (height - median) / (96.6f - height)
                    }
                }

                34 -> {
                    val median = 93.6f
                    if (height < median) {
                        (height - median) / (89.9f - height)
                    } else {
                        (height - median) / (97.4f - height)
                    }
                }

                35 -> {
                    val median = 94.4f
                    if (height < median) {
                        (height - median) / (90.6f - height)
                    } else {
                        (height - median) / (98.1f - height)
                    }
                }

                36 -> {
                    val median = 95.1f
                    if (height < median) {
                        (height - median) / (91.2f - height)
                    } else {
                        (height - median) / (98.9f - height)
                    }
                }

                37 -> {
                    val median = 95.7f
                    if (height < median) {
                        (height - median) / (91.9f - height)
                    } else {
                        (height - median) / (99.6f - height)
                    }
                }

                38 -> {
                    val median = 96.4f
                    if (height < median) {
                        (height - median) / (92.5f - height)
                    } else {
                        (height - median) / (100.3f - height)
                    }
                }

                39 -> {
                    val median = 97.1f
                    if (height < median) {
                        (height - median) / (93.1f - height)
                    } else {
                        (height - median) / (101.0f - height)
                    }
                }

                40 -> {
                    val median = 97.7f
                    if (height < median) {
                        (height - median) / (93.8f - height)
                    } else {
                        (height - median) / (101.7f - height)
                    }
                }

                41 -> {
                    val median = 98.4f
                    if (height < median) {
                        (height - median) / (94.4f - height)
                    } else {
                        (height - median) / (102.4f - height)
                    }
                }

                42 -> {
                    val median = 99.0f
                    if (height < median) {
                        (height - median) / (95.0f - height)
                    } else {
                        (height - median) / (103.1f - height)
                    }
                }

                43 -> {
                    val median = 99.7f
                    if (height < median) {
                        (height - median) / (95.6f - height)
                    } else {
                        (height - median) / (103.8f - height)
                    }
                }

                44 -> {
                    val median = 100.3f
                    if (height < median) {
                        (height - median) / (96.2f - height)
                    } else {
                        (height - median) / (104.5f - height)
                    }
                }


                45 -> {
                    val median = 100.9f
                    if (height < median) {
                        (height - median) / (96.7f - height)
                    } else {
                        (height - median) / (105.1f - height)
                    }
                }

                46 -> {
                    val median = 101.5f
                    if (height < median) {
                        (height - median) / (97.3f - height)
                    } else {
                        (height - median) / (105.8f - height)
                    }
                }

                47 -> {
                    val median = 102.1f
                    if (height < median) {
                        (height - median) / (97.9f - height)
                    } else {
                        (height - median) / (106.4f - height)
                    }
                }

                48 -> {
                    val median = 102.7f
                    if (height < median) {
                        (height - median) / (98.4f - height)
                    } else {
                        (height - median) / (107.0f - height)
                    }
                }

                49 -> {
                    val median = 103.3f
                    if (height < median) {
                        (height - median) / (99.0f - height)
                    } else {
                        (height - median) / (107.7f - height)
                    }
                }

                50 -> {
                    val median = 103.9f
                    if (height < median) {
                        (height - median) / (99.5f - height)
                    } else {
                        (height - median) / (108.3f - height)
                    }
                }

                51 -> {
                    val median = 104.5f
                    if (height < median) {
                        (height - median) / (100.1f - height)
                    } else {
                        (height - median) / (108.9f - height)
                    }
                }

                52 -> {
                    val median = 105.0f
                    if (height < median) {
                        (height - median) / (100.6f - height)
                    } else {
                        (height - median) / (109.5f - height)
                    }
                }

                53 -> {
                    val median = 105.6f
                    if (height < median) {
                        (height - median) / (101.1f - height)
                    } else {
                        (height - median) / (110.1f - height)
                    }
                }

                54 -> {
                    val median = 106.2f
                    if (height < median) {
                        (height - median) / (101.6f - height)
                    } else {
                        (height - median) / (110.7f - height)
                    }
                }

                55 -> {
                    val median = 106.7f
                    if (height < median) {
                        (height - median) / (102.2f - height)
                    } else {
                        (height - median) / (111.3f - height)
                    }
                }

                56 -> {
                    val median = 107.3f
                    if (height < median) {
                        (height - median) / (102.7f - height)
                    } else {
                        (height - median) / (111.9f - height)
                    }
                }

                57 -> {
                    val median = 107.8f
                    if (height < median) {
                        (height - median) / (103.2f - height)
                    } else {
                        (height - median) / (112.5f - height)
                    }
                }

                58 -> {
                    val median = 108.4f
                    if (height < median) {
                        (height - median) / (103.7f - height)
                    } else {
                        (height - median) / (113.0f - height)
                    }
                }

                59 -> {
                    val median = 108.9f
                    if (height < median) {
                        (height - median) / (104.2f - height)
                    } else {
                        (height - median) / (113.6f - height)
                    }
                }

                60 -> {
                    val median = 109.4f
                    if (height < median) {
                        (height - median) / (104.7f - height)
                    } else {
                        (height - median) / (114.2f - height)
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
fun rangeTPU(value: Float, birthDate: String, jkAnak: String, jenisUkur: String): String {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                0 -> {
                    val m3SD = 44.2f
                    val m2SD = 46.1f
                    val m1SD = 48.0f
                    val median = 49.9f
                    val p1SD = 51.8f
                    val p2SD = 53.7f
                    val p3SD = 55.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                1 -> {
                    val m3SD = 48.9f
                    val m2SD = 50.8f
                    val m1SD = 52.8f
                    val median = 54.7f
                    val p1SD = 56.7f
                    val p2SD = 58.6f
                    val p3SD = 60.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                2 -> {
                    val m3SD = 52.4f
                    val m2SD = 54.4f
                    val m1SD = 56.4f
                    val median = 58.4f
                    val p1SD = 60.4f
                    val p2SD = 62.4f
                    val p3SD = 64.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                3 -> {
                    val m3SD = 55.3f
                    val m2SD = 57.3f
                    val m1SD = 59.4f
                    val median = 61.4f
                    val p1SD = 63.5f
                    val p2SD = 65.5f
                    val p3SD = 67.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                4 -> {
                    val m3SD = 57.6f
                    val m2SD = 59.7f
                    val m1SD = 61.8f
                    val median = 63.9f
                    val p1SD = 66.0f
                    val p2SD = 68.0f
                    val p3SD = 70.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                5 -> {
                    val m3SD = 59.6f
                    val m2SD = 61.7f
                    val m1SD = 63.8f
                    val median = 65.9f
                    val p1SD = 68.0f
                    val p2SD = 70.1f
                    val p3SD = 72.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                6 -> {
                    val m3SD = 61.2f
                    val m2SD = 63.3f
                    val m1SD = 65.5f
                    val median = 67.6f
                    val p1SD = 69.8f
                    val p2SD = 71.9f
                    val p3SD = 74.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                7 -> {
                    val m3SD = 62.7f
                    val m2SD = 64.8f
                    val m1SD = 67.0f
                    val median = 69.2f
                    val p1SD = 71.3f
                    val p2SD = 73.5f
                    val p3SD = 75.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                8 -> {
                    val m3SD = 64.0f
                    val m2SD = 66.2f
                    val m1SD = 68.4f
                    val median = 70.6f
                    val p1SD = 72.8f
                    val p2SD = 75.0f
                    val p3SD = 77.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                9 -> {
                    val m3SD = 65.2f
                    val m2SD = 67.5f
                    val m1SD = 69.7f
                    val median = 72.0f
                    val p1SD = 74.2f
                    val p2SD = 76.5f
                    val p3SD = 78.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                10 -> {
                    val m3SD = 66.4f
                    val m2SD = 68.7f
                    val m1SD = 71.0f
                    val median = 73.3f
                    val p1SD = 75.6f
                    val p2SD = 77.9f
                    val p3SD = 80.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                11 -> {
                    val m3SD = 67.6f
                    val m2SD = 69.9f
                    val m1SD = 72.2f
                    val median = 74.5f
                    val p1SD = 76.9f
                    val p2SD = 79.2f
                    val p3SD = 81.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                12 -> {
                    val m3SD = 68.6f
                    val m2SD = 71.0f
                    val m1SD = 73.4f
                    val median = 75.7f
                    val p1SD = 78.1f
                    val p2SD = 80.5f
                    val p3SD = 82.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                13 -> {
                    val m3SD = 69.6f
                    val m2SD = 72.1f
                    val m1SD = 74.5f
                    val median = 76.9f
                    val p1SD = 79.3f
                    val p2SD = 81.8f
                    val p3SD = 84.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                14 -> {
                    val m3SD = 70.6f
                    val m2SD = 73.1f
                    val m1SD = 75.6f
                    val median = 78.0f
                    val p1SD = 80.5f
                    val p2SD = 83.0f
                    val p3SD = 85.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                15 -> {
                    val m3SD = 71.6f
                    val m2SD = 74.1f
                    val m1SD = 76.6f
                    val median = 79.1f
                    val p1SD = 81.7f
                    val p2SD = 84.2f
                    val p3SD = 86.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                16 -> {
                    val m3SD = 72.5f
                    val m2SD = 75.0f
                    val m1SD = 77.6f
                    val median = 80.2f
                    val p1SD = 82.8f
                    val p2SD = 85.4f
                    val p3SD = 88.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                17 -> {
                    val m3SD = 73.3f
                    val m2SD = 76.0f
                    val m1SD = 78.6f
                    val median = 81.2f
                    val p1SD = 83.9f
                    val p2SD = 86.5f
                    val p3SD = 89.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                18 -> {
                    val m3SD = 74.2f
                    val m2SD = 76.9f
                    val m1SD = 79.6f
                    val median = 82.3f
                    val p1SD = 85.0f
                    val p2SD = 87.7f
                    val p3SD = 90.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                19 -> {
                    val m3SD = 75.0f
                    val m2SD = 77.7f
                    val m1SD = 80.5f
                    val median = 83.2f
                    val p1SD = 86.0f
                    val p2SD = 88.8f
                    val p3SD = 91.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                20 -> {
                    val m3SD = 75.8f
                    val m2SD = 78.6f
                    val m1SD = 81.4f
                    val median = 84.2f
                    val p1SD = 87.0f
                    val p2SD = 89.8f
                    val p3SD = 92.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                21 -> {
                    val m3SD = 76.5f
                    val m2SD = 79.4f
                    val m1SD = 82.3f
                    val median = 85.1f
                    val p1SD = 88.0f
                    val p2SD = 90.9f
                    val p3SD = 93.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                22 -> {
                    val m3SD = 77.2f
                    val m2SD = 80.2f
                    val m1SD = 83.1f
                    val median = 86.0f
                    val p1SD = 89.0f
                    val p2SD = 91.9f
                    val p3SD = 94.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                23 -> {
                    val m3SD = 78.0f
                    val m2SD = 81.0f
                    val m1SD = 83.9f
                    val median = 86.9f
                    val p1SD = 89.9f
                    val p2SD = 92.9f
                    val p3SD = 95.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val m3SD = 78.7f
                        val m2SD = 81.7f
                        val m1SD = 84.8f
                        val median = 87.8f
                        val p1SD = 90.9f
                        val p2SD = 93.9f
                        val p3SD = 97.0f

                        when {
                            value < m3SD -> {
                                "Sangat Pendek"
                            }

                            value in m3SD..<m2SD -> {
                                "Pendek"
                            }

                            value in m2SD..p3SD -> {
                                "Normal"
                            }

                            value > p3SD -> {
                                "Tinggi"
                            }

                            else -> {
                                "Tidak Terdefinisi"
                            }
                        }
                    } else {
                        val m3SD = 78.0f
                        val m2SD = 81.0f
                        val m1SD = 84.1f
                        val median = 87.1f
                        val p1SD = 90.2f
                        val p2SD = 93.2f
                        val p3SD = 96.3f

                        when {
                            value < m3SD -> {
                                "Sangat Pendek"
                            }

                            value in m3SD..<m2SD -> {
                                "Pendek"
                            }

                            value in m2SD..p3SD -> {
                                "Normal"
                            }

                            value > p3SD -> {
                                "Tinggi"
                            }

                            else -> {
                                "Tidak Terdefinisi"
                            }
                        }
                    }
                }

                25 -> {
                    val m3SD = 78.6f
                    val m2SD = 81.7f
                    val m1SD = 84.9f
                    val median = 88.0f
                    val p1SD = 91.1f
                    val p2SD = 94.2f
                    val p3SD = 97.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                26 -> {
                    val m3SD = 79.3f
                    val m2SD = 82.5f
                    val m1SD = 85.6f
                    val median = 88.8f
                    val p1SD = 92.0f
                    val p2SD = 95.2f
                    val p3SD = 98.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                27 -> {
                    val m3SD = 79.9f
                    val m2SD = 83.1f
                    val m1SD = 86.4f
                    val median = 89.6f
                    val p1SD = 92.9f
                    val p2SD = 96.1f
                    val p3SD = 99.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                28 -> {
                    val m3SD = 80.5f
                    val m2SD = 83.8f
                    val m1SD = 87.1f
                    val median = 90.4f
                    val p1SD = 93.7f
                    val p2SD = 97.0f
                    val p3SD = 100.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                29 -> {
                    val m3SD = 81.1f
                    val m2SD = 84.5f
                    val m1SD = 87.8f
                    val median = 91.2f
                    val p1SD = 94.5f
                    val p2SD = 97.9f
                    val p3SD = 101.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                30 -> {
                    val m3SD = 81.7f
                    val m2SD = 85.1f
                    val m1SD = 88.5f
                    val median = 91.9f
                    val p1SD = 95.3f
                    val p2SD = 98.7f
                    val p3SD = 102.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                31 -> {
                    val m3SD = 82.3f
                    val m2SD = 85.7f
                    val m1SD = 89.2f
                    val median = 92.7f
                    val p1SD = 96.1f
                    val p2SD = 99.6f
                    val p3SD = 103.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                32 -> {
                    val m3SD = 82.8f
                    val m2SD = 86.4f
                    val m1SD = 89.9f
                    val median = 93.4f
                    val p1SD = 96.9f
                    val p2SD = 100.4f
                    val p3SD = 103.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                33 -> {
                    val m3SD = 83.4f
                    val m2SD = 86.9f
                    val m1SD = 90.5f
                    val median = 94.1f
                    val p1SD = 97.6f
                    val p2SD = 101.2f
                    val p3SD = 104.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                34 -> {
                    val m3SD = 83.9f
                    val m2SD = 87.5f
                    val m1SD = 91.1f
                    val median = 94.8f
                    val p1SD = 98.4f
                    val p2SD = 102.0f
                    val p3SD = 105.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                35 -> {
                    val m3SD = 84.4f
                    val m2SD = 88.1f
                    val m1SD = 91.8f
                    val median = 95.4f
                    val p1SD = 99.1f
                    val p2SD = 102.7f
                    val p3SD = 106.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                36 -> {
                    val m3SD = 85.0f
                    val m2SD = 88.7f
                    val m1SD = 92.4f
                    val median = 96.1f
                    val p1SD = 99.8f
                    val p2SD = 103.5f
                    val p3SD = 107.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                37 -> {
                    val m3SD = 85.5f
                    val m2SD = 89.2f
                    val m1SD = 93.0f
                    val median = 96.7f
                    val p1SD = 100.5f
                    val p2SD = 104.2f
                    val p3SD = 108.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                38 -> {
                    val m3SD = 86.0f
                    val m2SD = 89.8f
                    val m1SD = 93.6f
                    val median = 97.4f
                    val p1SD = 101.2f
                    val p2SD = 105.0f
                    val p3SD = 108.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                39 -> {
                    val m3SD = 86.5f
                    val m2SD = 90.3f
                    val m1SD = 94.2f
                    val median = 98.0f
                    val p1SD = 101.8f
                    val p2SD = 105.7f
                    val p3SD = 109.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                40 -> {
                    val m3SD = 87.0f
                    val m2SD = 90.9f
                    val m1SD = 94.7f
                    val median = 98.6f
                    val p1SD = 102.5f
                    val p2SD = 106.4f
                    val p3SD = 110.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                41 -> {
                    val m3SD = 87.5f
                    val m2SD = 91.4f
                    val m1SD = 95.3f
                    val median = 99.2f
                    val p1SD = 103.2f
                    val p2SD = 107.1f
                    val p3SD = 111.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                42 -> {
                    val m3SD = 88.0f
                    val m2SD = 91.9f
                    val m1SD = 95.9f
                    val median = 99.9f
                    val p1SD = 103.8f
                    val p2SD = 107.8f
                    val p3SD = 111.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                43 -> {
                    val m3SD = 88.4f
                    val m2SD = 92.4f
                    val m1SD = 96.4f
                    val median = 100.4f
                    val p1SD = 104.5f
                    val p2SD = 108.5f
                    val p3SD = 112.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                44 -> {
                    val m3SD = 88.9f
                    val m2SD = 93.0f
                    val m1SD = 97.0f
                    val median = 101.0f
                    val p1SD = 105.1f
                    val p2SD = 109.1f
                    val p3SD = 113.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                45 -> {
                    val m3SD = 89.4f
                    val m2SD = 93.5f
                    val m1SD = 97.5f
                    val median = 101.6f
                    val p1SD = 105.7f
                    val p2SD = 109.8f
                    val p3SD = 113.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                46 -> {
                    val m3SD = 89.8f
                    val m2SD = 94.0f
                    val m1SD = 98.1f
                    val median = 102.2f
                    val p1SD = 106.3f
                    val p2SD = 110.4f
                    val p3SD = 114.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                47 -> {
                    val m3SD = 90.3f
                    val m2SD = 94.4f
                    val m1SD = 98.6f
                    val median = 102.8f
                    val p1SD = 106.9f
                    val p2SD = 111.1f
                    val p3SD = 115.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                48 -> {
                    val m3SD = 90.7f
                    val m2SD = 94.9f
                    val m1SD = 99.1f
                    val median = 103.3f
                    val p1SD = 107.5f
                    val p2SD = 111.7f
                    val p3SD = 115.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                49 -> {
                    val m3SD = 91.2f
                    val m2SD = 95.4f
                    val m1SD = 99.7f
                    val median = 103.9f
                    val p1SD = 108.1f
                    val p2SD = 112.4f
                    val p3SD = 116.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                50 -> {
                    val m3SD = 91.6f
                    val m2SD = 95.9f
                    val m1SD = 100.2f
                    val median = 104.4f
                    val p1SD = 108.7f
                    val p2SD = 113.0f
                    val p3SD = 117.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                51 -> {
                    val m3SD = 92.1f
                    val m2SD = 96.4f
                    val m1SD = 100.7f
                    val median = 105.0f
                    val p1SD = 109.3f
                    val p2SD = 113.6f
                    val p3SD = 117.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                52 -> {
                    val m3SD = 92.5f
                    val m2SD = 96.9f
                    val m1SD = 101.2f
                    val median = 105.6f
                    val p1SD = 109.9f
                    val p2SD = 114.2f
                    val p3SD = 118.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                53 -> {
                    val m3SD = 93.0f
                    val m2SD = 97.4f
                    val m1SD = 101.7f
                    val median = 106.1f
                    val p1SD = 110.5f
                    val p2SD = 114.9f
                    val p3SD = 119.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                54 -> {
                    val m3SD = 93.4f
                    val m2SD = 97.8f
                    val m1SD = 102.3f
                    val median = 106.7f
                    val p1SD = 111.1f
                    val p2SD = 115.5f
                    val p3SD = 119.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                55 -> {
                    val m3SD = 93.9f
                    val m2SD = 98.3f
                    val m1SD = 102.8f
                    val median = 107.2f
                    val p1SD = 111.7f
                    val p2SD = 116.1f
                    val p3SD = 120.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                56 -> {
                    val m3SD = 94.3f
                    val m2SD = 98.8f
                    val m1SD = 103.3f
                    val median = 107.8f
                    val p1SD = 112.3f
                    val p2SD = 116.7f
                    val p3SD = 121.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                57 -> {
                    val m3SD = 94.7f
                    val m2SD = 99.3f
                    val m1SD = 103.8f
                    val median = 108.3f
                    val p1SD = 112.8f
                    val p2SD = 117.4f
                    val p3SD = 121.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                58 -> {
                    val m3SD = 95.2f
                    val m2SD = 99.7f
                    val m1SD = 104.3f
                    val median = 108.9f
                    val p1SD = 113.4f
                    val p2SD = 118.0f
                    val p3SD = 122.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                59 -> {
                    val m3SD = 95.6f
                    val m2SD = 100.2f
                    val m1SD = 104.8f
                    val median = 109.4f
                    val p1SD = 114.0f
                    val p2SD = 118.6f
                    val p3SD = 123.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                60 -> {
                    val m3SD = 96.1f
                    val m2SD = 100.7f
                    val m1SD = 105.3f
                    val median = 110.0f
                    val p1SD = 114.6f
                    val p2SD = 119.2f
                    val p3SD = 123.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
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
                    val m3SD = 43.6f
                    val m2SD = 45.4f
                    val m1SD = 47.3f
                    val median = 49.1f
                    val p1SD = 51.0f
                    val p2SD = 52.9f
                    val p3SD = 54.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                1 -> {
                    val m3SD = 47.8f
                    val m2SD = 49.8f
                    val m1SD = 51.7f
                    val median = 53.7f
                    val p1SD = 55.6f
                    val p2SD = 57.6f
                    val p3SD = 59.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                2 -> {
                    val m3SD = 51.0f
                    val m2SD = 53.0f
                    val m1SD = 55.0f
                    val median = 57.1f
                    val p1SD = 59.1f
                    val p2SD = 61.1f
                    val p3SD = 63.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                3 -> {
                    val m3SD = 53.5f
                    val m2SD = 55.6f
                    val m1SD = 57.7f
                    val median = 59.8f
                    val p1SD = 61.9f
                    val p2SD = 64.0f
                    val p3SD = 66.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                4 -> {
                    val m3SD = 55.6f
                    val m2SD = 57.8f
                    val m1SD = 59.9f
                    val median = 62.1f
                    val p1SD = 64.3f
                    val p2SD = 66.4f
                    val p3SD = 68.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                5 -> {
                    val m3SD = 57.4f
                    val m2SD = 59.6f
                    val m1SD = 61.8f
                    val median = 64.0f
                    val p1SD = 66.2f
                    val p2SD = 68.5f
                    val p3SD = 70.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                6 -> {
                    val m3SD = 58.9f
                    val m2SD = 61.2f
                    val m1SD = 63.5f
                    val median = 65.7f
                    val p1SD = 68.0f
                    val p2SD = 70.3f
                    val p3SD = 72.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                7 -> {
                    val m3SD = 60.3f
                    val m2SD = 62.7f
                    val m1SD = 65.0f
                    val median = 67.3f
                    val p1SD = 69.6f
                    val p2SD = 71.9f
                    val p3SD = 74.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                8 -> {
                    val m3SD = 61.7f
                    val m2SD = 64.0f
                    val m1SD = 66.4f
                    val median = 68.7f
                    val p1SD = 71.1f
                    val p2SD = 73.5f
                    val p3SD = 75.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                9 -> {
                    val m3SD = 62.9f
                    val m2SD = 65.3f
                    val m1SD = 67.7f
                    val median = 70.1f
                    val p1SD = 72.6f
                    val p2SD = 75.0f
                    val p3SD = 77.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                10 -> {
                    val m3SD = 64.1f
                    val m2SD = 66.5f
                    val m1SD = 69.0f
                    val median = 71.5f
                    val p1SD = 73.9f
                    val p2SD = 76.4f
                    val p3SD = 78.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                11 -> {
                    val m3SD = 65.2f
                    val m2SD = 67.7f
                    val m1SD = 70.3f
                    val median = 72.8f
                    val p1SD = 75.3f
                    val p2SD = 77.8f
                    val p3SD = 80.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                12 -> {
                    val m3SD = 66.3f
                    val m2SD = 68.9f
                    val m1SD = 71.4f
                    val median = 74.0f
                    val p1SD = 76.6f
                    val p2SD = 79.2f
                    val p3SD = 81.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                13 -> {
                    val m3SD = 67.3f
                    val m2SD = 70.0f
                    val m1SD = 72.6f
                    val median = 75.2f
                    val p1SD = 77.8f
                    val p2SD = 80.5f
                    val p3SD = 83.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                14 -> {
                    val m3SD = 68.3f
                    val m2SD = 71.0f
                    val m1SD = 73.7f
                    val median = 76.4f
                    val p1SD = 79.1f
                    val p2SD = 81.7f
                    val p3SD = 84.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                15 -> {
                    val m3SD = 69.3f
                    val m2SD = 72.0f
                    val m1SD = 74.8f
                    val median = 77.5f
                    val p1SD = 80.2f
                    val p2SD = 83.0f
                    val p3SD = 85.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                16 -> {
                    val m3SD = 70.2f
                    val m2SD = 73.0f
                    val m1SD = 75.8f
                    val median = 78.6f
                    val p1SD = 81.4f
                    val p2SD = 84.2f
                    val p3SD = 87.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                17 -> {
                    val m3SD = 71.1f
                    val m2SD = 74.0f
                    val m1SD = 76.8f
                    val median = 79.7f
                    val p1SD = 82.5f
                    val p2SD = 85.4f
                    val p3SD = 88.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                18 -> {
                    val m3SD = 72.0f
                    val m2SD = 74.9f
                    val m1SD = 77.8f
                    val median = 80.7f
                    val p1SD = 83.6f
                    val p2SD = 86.5f
                    val p3SD = 89.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                19 -> {
                    val m3SD = 72.8f
                    val m2SD = 75.8f
                    val m1SD = 78.8f
                    val median = 81.7f
                    val p1SD = 84.7f
                    val p2SD = 87.6f
                    val p3SD = 90.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                20 -> {
                    val m3SD = 73.7f
                    val m2SD = 76.7f
                    val m1SD = 79.7f
                    val median = 82.7f
                    val p1SD = 85.7f
                    val p2SD = 88.7f
                    val p3SD = 91.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                21 -> {
                    val m3SD = 74.5f
                    val m2SD = 77.5f
                    val m1SD = 80.6f
                    val median = 83.7f
                    val p1SD = 86.7f
                    val p2SD = 89.8f
                    val p3SD = 92.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                22 -> {
                    val m3SD = 75.2f
                    val m2SD = 78.4f
                    val m1SD = 81.5f
                    val median = 84.6f
                    val p1SD = 87.7f
                    val p2SD = 90.8f
                    val p3SD = 94.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                23 -> {
                    val m3SD = 76.0f
                    val m2SD = 79.2f
                    val m1SD = 82.3f
                    val median = 85.5f
                    val p1SD = 88.7f
                    val p2SD = 91.9f
                    val p3SD = 95.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                24 -> {
                    if(jenisUkur == "Telentang") {
                        val m3SD = 76.7f
                        val m2SD = 80.0f
                        val m1SD = 83.2f
                        val median = 86.4f
                        val p1SD = 89.6f
                        val p2SD = 92.9f
                        val p3SD = 96.1f

                        when {
                            value < m3SD -> {
                                "Sangat Pendek"
                            }

                            value in m3SD..<m2SD -> {
                                "Pendek"
                            }

                            value in m2SD..p3SD -> {
                                "Normal"
                            }

                            value > p3SD -> {
                                "Tinggi"
                            }

                            else -> {
                                "Tidak Terdefinisi"
                            }
                        }
                    } else {
                        val m3SD = 76.0f
                        val m2SD = 79.3f
                        val m1SD = 82.5f
                        val median = 85.7f
                        val p1SD = 88.9f
                        val p2SD = 92.2f
                        val p3SD = 95.4f

                        when {
                            value < m3SD -> {
                                "Sangat Pendek"
                            }

                            value in m3SD..<m2SD -> {
                                "Pendek"
                            }

                            value in m2SD..p3SD -> {
                                "Normal"
                            }

                            value > p3SD -> {
                                "Tinggi"
                            }

                            else -> {
                                "Tidak Terdefinisi"
                            }
                        }
                    }
                }

                25 -> {
                    val m3SD = 76.8f
                    val m2SD = 80.0f
                    val m1SD = 83.3f
                    val median = 86.6f
                    val p1SD = 89.9f
                    val p2SD = 93.1f
                    val p3SD = 96.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                26 -> {
                    val m3SD = 77.5f
                    val m2SD = 80.8f
                    val m1SD = 84.1f
                    val median = 87.4f
                    val p1SD = 90.8f
                    val p2SD = 94.1f
                    val p3SD = 97.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                27 -> {
                    val m3SD = 78.1f
                    val m2SD = 81.5f
                    val m1SD = 84.9f
                    val median = 88.3f
                    val p1SD = 91.7f
                    val p2SD = 95.0f
                    val p3SD = 98.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                28 -> {
                    val m3SD = 78.8f
                    val m2SD = 82.2f
                    val m1SD = 85.7f
                    val median = 89.1f
                    val p1SD = 92.5f
                    val p2SD = 96.0f
                    val p3SD = 99.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                29 -> {
                    val m3SD = 79.5f
                    val m2SD = 82.9f
                    val m1SD = 86.4f
                    val median = 89.9f
                    val p1SD = 93.4f
                    val p2SD = 96.9f
                    val p3SD = 100.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                30 -> {
                    val m3SD = 80.1f
                    val m2SD = 83.6f
                    val m1SD = 87.1f
                    val median = 90.7f
                    val p1SD = 94.2f
                    val p2SD = 97.7f
                    val p3SD = 101.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                31 -> {
                    val m3SD = 80.7f
                    val m2SD = 84.3f
                    val m1SD = 87.9f
                    val median = 91.4f
                    val p1SD = 95.0f
                    val p2SD = 98.6f
                    val p3SD = 102.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                32 -> {
                    val m3SD = 81.3f
                    val m2SD = 84.9f
                    val m1SD = 88.6f
                    val median = 92.2f
                    val p1SD = 95.8f
                    val p2SD = 99.4f
                    val p3SD = 103.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                33 -> {
                    val m3SD = 81.9f
                    val m2SD = 85.6f
                    val m1SD = 89.3f
                    val median = 92.9f
                    val p1SD = 96.6f
                    val p2SD = 100.3f
                    val p3SD = 103.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                34 -> {
                    val m3SD = 82.5f
                    val m2SD = 86.2f
                    val m1SD = 89.9f
                    val median = 93.6f
                    val p1SD = 97.4f
                    val p2SD = 101.1f
                    val p3SD = 104.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                35 -> {
                    val m3SD = 83.1f
                    val m2SD = 86.8f
                    val m1SD = 90.6f
                    val median = 94.4f
                    val p1SD = 98.1f
                    val p2SD = 101.9f
                    val p3SD = 105.6f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                36 -> {
                    val m3SD = 83.6f
                    val m2SD = 87.4f
                    val m1SD = 91.2f
                    val median = 95.1f
                    val p1SD = 98.9f
                    val p2SD = 102.7f
                    val p3SD = 106.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                37 -> {
                    val m3SD = 84.2f
                    val m2SD = 88.0f
                    val m1SD = 91.9f
                    val median = 95.7f
                    val p1SD = 99.6f
                    val p2SD = 103.4f
                    val p3SD = 107.3f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                38 -> {
                    val m3SD = 84.7f
                    val m2SD = 88.6f
                    val m1SD = 92.5f
                    val median = 96.4f
                    val p1SD = 100.3f
                    val p2SD = 104.2f
                    val p3SD = 108.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                39 -> {
                    val m3SD = 85.3f
                    val m2SD = 89.2f
                    val m1SD = 93.1f
                    val median = 97.1f
                    val p1SD = 101.0f
                    val p2SD = 105.0f
                    val p3SD = 108.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                40 -> {
                    val m3SD = 85.8f
                    val m2SD = 89.8f
                    val m1SD = 93.8f
                    val median = 97.7f
                    val p1SD = 101.7f
                    val p2SD = 105.7f
                    val p3SD = 109.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                41 -> {
                    val m3SD = 86.3f
                    val m2SD = 90.4f
                    val m1SD = 94.4f
                    val median = 98.4f
                    val p1SD = 102.4f
                    val p2SD = 106.4f
                    val p3SD = 110.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                42 -> {
                    val m3SD = 86.8f
                    val m2SD = 90.9f
                    val m1SD = 95.0f
                    val median = 99.0f
                    val p1SD = 103.1f
                    val p2SD = 107.2f
                    val p3SD = 111.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                43 -> {
                    val m3SD = 87.4f
                    val m2SD = 91.5f
                    val m1SD = 95.6f
                    val median = 99.7f
                    val p1SD = 103.8f
                    val p2SD = 107.9f
                    val p3SD = 112.0f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                44 -> {
                    val m3SD = 87.9f
                    val m2SD = 92.0f
                    val m1SD = 96.2f
                    val median = 100.3f
                    val p1SD = 104.5f
                    val p2SD = 108.6f
                    val p3SD = 112.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                45 -> {
                    val m3SD = 88.4f
                    val m2SD = 92.5f
                    val m1SD = 96.7f
                    val median = 100.9f
                    val p1SD = 105.1f
                    val p2SD = 109.3f
                    val p3SD = 113.5f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                46 -> {
                    val m3SD = 88.9f
                    val m2SD = 93.1f
                    val m1SD = 97.3f
                    val median = 101.5f
                    val p1SD = 105.8f
                    val p2SD = 110.0f
                    val p3SD = 114.2f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                47 -> {
                    val m3SD = 89.3f
                    val m2SD = 93.6f
                    val m1SD = 97.9f
                    val median = 102.1f
                    val p1SD = 106.4f
                    val p2SD = 110.7f
                    val p3SD = 114.9f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                48 -> {
                    val m3SD = 89.8f
                    val m2SD = 94.1f
                    val m1SD = 98.4f
                    val median = 102.7f
                    val p1SD = 107.0f
                    val p2SD = 111.3f
                    val p3SD = 115.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                49 -> {
                    val m3SD = 90.3f
                    val m2SD = 94.6f
                    val m1SD = 99.0f
                    val median = 103.3f
                    val p1SD = 107.7f
                    val p2SD = 112.0f
                    val p3SD = 116.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                50 -> {
                    val m3SD = 90.7f
                    val m2SD = 95.1f
                    val m1SD = 99.5f
                    val median = 103.9f
                    val p1SD = 108.3f
                    val p2SD = 112.7f
                    val p3SD = 117.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                51 -> {
                    val m3SD = 91.2f
                    val m2SD = 95.6f
                    val m1SD = 100.1f
                    val median = 104.5f
                    val p1SD = 108.9f
                    val p2SD = 113.3f
                    val p3SD = 117.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                52 -> {
                    val m3SD = 91.7f
                    val m2SD = 96.1f
                    val m1SD = 100.6f
                    val median = 105.0f
                    val p1SD = 109.5f
                    val p2SD = 114.0f
                    val p3SD = 118.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                53 -> {
                    val m3SD = 92.1f
                    val m2SD = 96.6f
                    val m1SD = 101.1f
                    val median = 105.6f
                    val p1SD = 110.1f
                    val p2SD = 114.6f
                    val p3SD = 119.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                54 -> {
                    val m3SD = 92.6f
                    val m2SD = 97.1f
                    val m1SD = 101.6f
                    val median = 106.2f
                    val p1SD = 110.7f
                    val p2SD = 115.2f
                    val p3SD = 119.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                55 -> {
                    val m3SD = 93.0f
                    val m2SD = 97.6f
                    val m1SD = 102.2f
                    val median = 106.7f
                    val p1SD = 111.3f
                    val p2SD = 115.9f
                    val p3SD = 120.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                56 -> {
                    val m3SD = 93.4f
                    val m2SD = 98.1f
                    val m1SD = 102.7f
                    val median = 107.3f
                    val p1SD = 111.9f
                    val p2SD = 116.5f
                    val p3SD = 121.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                57 -> {
                    val m3SD = 93.9f
                    val m2SD = 98.5f
                    val m1SD = 103.2f
                    val median = 107.8f
                    val p1SD = 112.5f
                    val p2SD = 117.1f
                    val p3SD = 121.8f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                58 -> {
                    val m3SD = 94.3f
                    val m2SD = 99.0f
                    val m1SD = 103.7f
                    val median = 108.4f
                    val p1SD = 113.0f
                    val p2SD = 117.7f
                    val p3SD = 122.4f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                59 -> {
                    val m3SD = 94.7f
                    val m2SD = 99.5f
                    val m1SD = 104.2f
                    val median = 108.9f
                    val p1SD = 113.6f
                    val p2SD = 118.3f
                    val p3SD = 123.1f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
                        }

                        else -> {
                            "Tidak Terdefinisi"
                        }
                    }
                }

                60 -> {
                    val m3SD = 95.2f
                    val m2SD = 99.9f
                    val m1SD = 104.7f
                    val median = 109.4f
                    val p1SD = 114.2f
                    val p2SD = 118.9f
                    val p3SD = 123.7f

                    when {
                        value < m3SD -> {
                            "Sangat Pendek"
                        }

                        value in m3SD..<m2SD -> {
                            "Pendek"
                        }

                        value in m2SD..p3SD -> {
                            "Normal"
                        }

                        value > p3SD -> {
                            "Tinggi"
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