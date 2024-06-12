package com.susaidsekuad.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi


@RequiresApi(Build.VERSION_CODES.O)
fun calculateTPU(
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
    val number = when (jkAnak) {
        "Laki-Laki" -> {
            when (insertedMonths) {
                0 -> {
                    val median = 49.9f
                    if (height < median) {
                        (height - median) / (median - 48.0f)
                    } else {
                        (height - median) / (51.8f - median)
                    }
                }

                1 -> {
                    val median = 54.7f
                    if (height < median) {
                        (height - median) / (median - 52.8f)
                    } else {
                        (height - median) / (56.7f - median)
                    }
                }

                2 -> {
                    val median = 58.4f
                    if (height < median) {
                        (height - median) / (median - 56.4f)
                    } else {
                        (height - median) / (60.4f - median)
                    }
                }

                3 -> {
                    val median = 61.4f
                    if (height < median) {
                        (height - median) / (median - 59.4f)
                    } else {
                        (height - median) / (63.5f - median)
                    }
                }

                4 -> {
                    val median = 63.9f
                    if (height < median) {
                        (height - median) / (median - 61.8f)
                    } else {
                        (height - median) / (66.0f - median)
                    }
                }

                5 -> {
                    val median = 65.9f
                    if (height < median) {
                        (height - median) / (median - 63.8f)
                    } else {
                        (height - median) / (68.0f - median)
                    }
                }

                6 -> {
                    val median = 67.6f
                    if (height < median) {
                        (height - median) / (median - 65.5f)
                    } else {
                        (height - median) / (69.8f - median)
                    }
                }

                7 -> {
                    val median = 69.2f
                    if (height < median) {
                        (height - median) / (median - 67.0f)
                    } else {
                        (height - median) / (71.3f - median)
                    }
                }

                8 -> {
                    val median = 70.6f
                    if (height < median) {
                        (height - median) / (median - 68.4f)
                    } else {
                        (height - median) / (72.8f - median)
                    }
                }

                9 -> {
                    val median = 72.0f
                    if (height < median) {
                        (height - median) / (median - 69.7f)
                    } else {
                        (height - median) / (74.2f - median)
                    }
                }

                10 -> {
                    val median = 73.3f
                    if (height < median) {
                        (height - median) / (median - 71.0f)
                    } else {
                        (height - median) / (75.6f - median)
                    }
                }

                11 -> {
                    val median = 74.5f
                    if (height < median) {
                        (height - median) / (median - 72.2f)
                    } else {
                        (height - median) / (76.9f - median)
                    }
                }

                12 -> {
                    val median = 75.7f
                    if (height < median) {
                        (height - median) / (median - 73.4f)
                    } else {
                        (height - median) / (78.1f - median)
                    }
                }

                13 -> {
                    val median = 76.9f
                    if (height < median) {
                        (height - median) / (median - 74.5f)
                    } else {
                        (height - median) / (79.3f - median)
                    }
                }

                14 -> {
                    val median = 78.0f
                    if (height < median) {
                        (height - median) / (median - 75.6f)
                    } else {
                        (height - median) / (80.5f - median)
                    }
                }

                15 -> {
                    val median = 79.1f
                    if (height < median) {
                        (height - median) / (median - 76.6f)
                    } else {
                        (height - median) / (81.7f - median)
                    }
                }

                16 -> {
                    val median = 80.2f
                    if (height < median) {
                        (height - median) / (median - 77.6f)
                    } else {
                        (height - median) / (82.8f - median)
                    }
                }

                17 -> {
                    val median = 81.2f
                    if (height < median) {
                        (height - median) / (median - 78.6f)
                    } else {
                        (height - median) / (83.9f - median)
                    }
                }

                18 -> {
                    val median = 82.3f
                    if (height < median) {
                        (height - median) / (median - 79.6f)
                    } else {
                        (height - median) / (85.0f - median)
                    }
                }

                19 -> {
                    val median = 83.2f
                    if (height < median) {
                        (height - median) / (median - 80.5f)
                    } else {
                        (height - median) / (86.0f - median)
                    }
                }

                20 -> {
                    val median = 84.2f
                    if (height < median) {
                        (height - median) / (median - 81.4f)
                    } else {
                        (height - median) / (87.0f - median)
                    }
                }

                21 -> {
                    val median = 85.1f
                    if (height < median) {
                        (height - median) / (median - 82.3f)
                    } else {
                        (height - median) / (88.0f - median)
                    }
                }

                22 -> {
                    val median = 86.0f
                    if (height < median) {
                        (height - median) / (median - 83.1f)
                    } else {
                        (height - median) / (89.0f - median)
                    }
                }

                23 -> {
                    val median = 86.9f
                    if (height < median) {
                        (height - median) / (median - 83.9f)
                    } else {
                        (height - median) / (89.9f - median)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 87.8f
                        if (height < median) {
                            (height - median) / (median - 84.8f)
                        } else {
                            (height - median) / (90.9f - median)
                        }
                    } else {
                        val median = 87.1f
                        if (height < median) {
                            (height - median) / (median - 84.1f)
                        } else {
                            (height - median) / (90.2f - median)
                        }
                    }
                }

                25 -> {
                    val median = 88.0f
                    if (height < median) {
                        (height - median) / (median - 84.9f)
                    } else {
                        (height - median) / (91.1f - median)
                    }
                }

                26 -> {
                    val median = 88.8f
                    if (height < median) {
                        (height - median) / (median - 85.6f)
                    } else {
                        (height - median) / (92.0f - median)
                    }
                }

                27 -> {
                    val median = 89.6f
                    if (height < median) {
                        (height - median) / (median - 86.4f)
                    } else {
                        (height - median) / (92.9f - median)
                    }
                }

                28 -> {
                    val median = 90.4f
                    if (height < median) {
                        (height - median) / (median - 87.1f)
                    } else {
                        (height - median) / (93.7f - median)
                    }
                }

                29 -> {
                    val median = 91.2f
                    if (height < median) {
                        (height - median) / (median - 87.8f)
                    } else {
                        (height - median) / (94.5f - median)
                    }
                }

                30 -> {
                    val median = 91.9f
                    if (height < median) {
                        (height - median) / (median - 88.5f)
                    } else {
                        (height - median) / (95.3f - median)
                    }
                }

                31 -> {
                    val median = 92.7f
                    if (height < median) {
                        (height - median) / (median - 89.2f)
                    } else {
                        (height - median) / (96.1f - median)
                    }
                }

                32 -> {
                    val median = 93.4f
                    if (height < median) {
                        (height - median) / (median - 89.9f)
                    } else {
                        (height - median) / (96.9f - median)
                    }
                }

                33 -> {
                    val median = 94.1f
                    if (height < median) {
                        (height - median) / (median - 90.5f)
                    } else {
                        (height - median) / (97.6f - median)
                    }
                }

                34 -> {
                    val median = 94.8f
                    if (height < median) {
                        (height - median) / (median - 91.1f)
                    } else {
                        (height - median) / (98.4f - median)
                    }
                }

                35 -> {
                    val median = 95.4f
                    if (height < median) {
                        (height - median) / (median - 91.8f)
                    } else {
                        (height - median) / (99.1f - median)
                    }
                }

                36 -> {
                    val median = 96.1f
                    if (height < median) {
                        (height - median) / (median - 92.4f)
                    } else {
                        (height - median) / (99.8f - median)
                    }
                }

                37 -> {
                    val median = 96.7f
                    if (height < median) {
                        (height - median) / (median - 93.0f)
                    } else {
                        (height - median) / (100.5f - median)
                    }
                }

                38 -> {
                    val median = 97.4f
                    if (height < median) {
                        (height - median) / (median - 93.6f)
                    } else {
                        (height - median) / (101.2f - median)
                    }
                }

                39 -> {
                    val median = 98.0f
                    if (height < median) {
                        (height - median) / (median - 94.2f)
                    } else {
                        (height - median) / (101.8f - median)
                    }
                }

                40 -> {
                    val median = 98.6f
                    if (height < median) {
                        (height - median) / (median - 94.7f)
                    } else {
                        (height - median) / (102.5f - median)
                    }
                }

                41 -> {
                    val median = 99.2f
                    if (height < median) {
                        (height - median) / (median - 95.3f)
                    } else {
                        (height - median) / (103.2f - median)
                    }
                }

                42 -> {
                    val median = 99.9f
                    if (height < median) {
                        (height - median) / (median - 95.9f)
                    } else {
                        (height - median) / (103.8f - median)
                    }
                }

                43 -> {
                    val median = 100.4f
                    if (height < median) {
                        (height - median) / (median - 96.4f)
                    } else {
                        (height - median) / (104.5f - median)
                    }
                }

                44 -> {
                    val median = 101.0f
                    if (height < median) {
                        (height - median) / (median - 97.0f)
                    } else {
                        (height - median) / (105.1f - median)
                    }
                }

                45 -> {
                    val median = 101.6f
                    if (height < median) {
                        (height - median) / (median - 97.5f)
                    } else {
                        (height - median) / (105.7f - median)
                    }
                }

                46 -> {
                    val median = 102.2f
                    if (height < median) {
                        (height - median) / (median - 98.1f)
                    } else {
                        (height - median) / (106.3f - median)
                    }
                }

                47 -> {
                    val median = 102.8f
                    if (height < median) {
                        (height - median) / (median - 98.6f)
                    } else {
                        (height - median) / (106.9f - median)
                    }
                }

                48 -> {
                    val median = 103.3f
                    if (height < median) {
                        (height - median) / (median - 99.1f)
                    } else {
                        (height - median) / (107.5f - median)
                    }
                }

                49 -> {
                    val median = 103.9f
                    if (height < median) {
                        (height - median) / (median - 99.7f)
                    } else {
                        (height - median) / (108.1f - median)
                    }
                }

                50 -> {
                    val median = 104.4f
                    if (height < median) {
                        (height - median) / (median - 100.2f)
                    } else {
                        (height - median) / (108.7f - median)
                    }
                }

                51 -> {
                    val median = 105.0f
                    if (height < median) {
                        (height - median) / (median - 100.7f)
                    } else {
                        (height - median) / (109.3f - median)
                    }
                }

                52 -> {
                    val median = 105.6f
                    if (height < median) {
                        (height - median) / (median - 101.2f)
                    } else {
                        (height - median) / (109.9f - median)
                    }
                }

                53 -> {
                    val median = 106.1f
                    if (height < median) {
                        (height - median) / (median - 101.7f)
                    } else {
                        (height - median) / (110.5f - median)
                    }
                }

                54 -> {
                    val median = 106.7f
                    if (height < median) {
                        (height - median) / (median - 102.3f)
                    } else {
                        (height - median) / (111.1f - median)
                    }
                }

                55 -> {
                    val median = 107.2f
                    if (height < median) {
                        (height - median) / (median - 102.8f)
                    } else {
                        (height - median) / (111.7f - median)
                    }
                }

                56 -> {
                    val median = 107.8f
                    if (height < median) {
                        (height - median) / (median - 103.3f)
                    } else {
                        (height - median) / (112.3f - median)
                    }
                }

                57 -> {
                    val median = 108.3f
                    if (height < median) {
                        (height - median) / (median - 103.8f)
                    } else {
                        (height - median) / (112.8f - median)
                    }
                }

                58 -> {
                    val median = 108.9f
                    if (height < median) {
                        (height - median) / (median - 104.3f)
                    } else {
                        (height - median) / (113.4f - median)
                    }
                }

                59 -> {
                    val median = 109.4f
                    if (height < median) {
                        (height - median) / (median - 104.8f)
                    } else {
                        (height - median) / (114.0f - median)
                    }
                }

                60 -> {
                    val median = 110.0f
                    if (height < median) {
                        (height - median) / (median - 105.3f)
                    } else {
                        (height - median) / (114.6f - median)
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

    val rounded = String.format("%.1f", number)
    return rounded.toFloat()
}

fun getValueTMU(value: Float): String {
    return when {
        value < -3.0f -> "Sangat Pendek"
        value in -3.0f..<-2.0f -> "Pendek"
        value in -2.0f..3.0f -> "Normal"
        else -> "Tinggi"
    }
}