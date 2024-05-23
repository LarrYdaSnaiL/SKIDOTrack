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
                        (height - median) / (height - 48.0f)
                    } else {
                        (height - median) / (height - 51.8f)
                    }
                }

                1 -> {
                    val median = 54.7f
                    if (height < median) {
                        (height - median) / (height - 52.8f)
                    } else {
                        (height - median) / (height - 56.7f)
                    }
                }

                2 -> {
                    val median = 58.4f
                    if (height < median) {
                        (height - median) / (height - 56.4f)
                    } else {
                        (height - median) / (height - 60.4f)
                    }
                }

                3 -> {
                    val median = 61.4f
                    if (height < median) {
                        (height - median) / (height - 59.4f)
                    } else {
                        (height - median) / (height - 63.5f)
                    }
                }

                4 -> {
                    val median = 63.9f
                    if (height < median) {
                        (height - median) / (height - 61.8f)
                    } else {
                        (height - median) / (height - 66.0f)
                    }
                }

                5 -> {
                    val median = 65.9f
                    if (height < median) {
                        (height - median) / (height - 63.8f)
                    } else {
                        (height - median) / (height - 68.0f)
                    }
                }

                6 -> {
                    val median = 67.6f
                    if (height < median) {
                        (height - median) / (height - 65.5f)
                    } else {
                        (height - median) / (height - 69.8f)
                    }
                }

                7 -> {
                    val median = 69.2f
                    if (height < median) {
                        (height - median) / (height - 67.0f)
                    } else {
                        (height - median) / (height - 71.3f)
                    }
                }

                8 -> {
                    val median = 70.6f
                    if (height < median) {
                        (height - median) / (height - 68.4f)
                    } else {
                        (height - median) / (height - 72.8f)
                    }
                }

                9 -> {
                    val median = 72.0f
                    if (height < median) {
                        (height - median) / (height - 69.7f)
                    } else {
                        (height - median) / (height - 74.2f)
                    }
                }

                10 -> {
                    val median = 73.3f
                    if (height < median) {
                        (height - median) / (height - 71.0f)
                    } else {
                        (height - median) / (height - 75.6f)
                    }
                }

                11 -> {
                    val median = 74.5f
                    if (height < median) {
                        (height - median) / (height - 72.2f)
                    } else {
                        (height - median) / (height - 76.9f)
                    }
                }

                12 -> {
                    val median = 75.7f
                    if (height < median) {
                        (height - median) / (height - 73.4f)
                    } else {
                        (height - median) / (height - 78.1f)
                    }
                }

                13 -> {
                    val median = 76.9f
                    if (height < median) {
                        (height - median) / (height - 74.5f)
                    } else {
                        (height - median) / (height - 79.3f)
                    }
                }

                14 -> {
                    val median = 78.0f
                    if (height < median) {
                        (height - median) / (height - 75.6f)
                    } else {
                        (height - median) / (height - 80.5f)
                    }
                }

                15 -> {
                    val median = 79.1f
                    if (height < median) {
                        (height - median) / (height - 76.6f)
                    } else {
                        (height - median) / (height - 81.7f)
                    }
                }

                16 -> {
                    val median = 80.2f
                    if (height < median) {
                        (height - median) / (height - 77.6f)
                    } else {
                        (height - median) / (height - 82.8f)
                    }
                }

                17 -> {
                    val median = 81.2f
                    if (height < median) {
                        (height - median) / (height - 78.6f)
                    } else {
                        (height - median) / (height - 83.9f)
                    }
                }

                18 -> {
                    val median = 82.3f
                    if (height < median) {
                        (height - median) / (height - 79.6f)
                    } else {
                        (height - median) / (height - 85.0f)
                    }
                }

                19 -> {
                    val median = 83.2f
                    if (height < median) {
                        (height - median) / (height - 80.5f)
                    } else {
                        (height - median) / (height - 86.0f)
                    }
                }

                20 -> {
                    val median = 84.2f
                    if (height < median) {
                        (height - median) / (height - 81.4f)
                    } else {
                        (height - median) / (height - 87.0f)
                    }
                }

                21 -> {
                    val median = 85.1f
                    if (height < median) {
                        (height - median) / (height - 82.3f)
                    } else {
                        (height - median) / (height - 88.0f)
                    }
                }

                22 -> {
                    val median = 86.0f
                    if (height < median) {
                        (height - median) / (height - 83.1f)
                    } else {
                        (height - median) / (height - 89.0f)
                    }
                }

                23 -> {
                    val median = 86.9f
                    if (height < median) {
                        (height - median) / (height - 83.9f)
                    } else {
                        (height - median) / (height - 89.9f)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 87.8f
                        if (height < median) {
                            (height - median) / (height - 84.8f)
                        } else {
                            (height - median) / (height - 90.9f)
                        }
                    } else {
                        val median = 87.1f
                        if (height < median) {
                            (height - median) / (height - 84.1f)
                        } else {
                            (height - median) / (height - 90.2f)
                        }
                    }
                }

                25 -> {
                    val median = 88.0f
                    if (height < median) {
                        (height - median) / (height - 84.9f)
                    } else {
                        (height - median) / (height - 91.1f)
                    }
                }

                26 -> {
                    val median = 88.8f
                    if (height < median) {
                        (height - median) / (height - 85.6f)
                    } else {
                        (height - median) / (height - 92.0f)
                    }
                }

                27 -> {
                    val median = 89.6f
                    if (height < median) {
                        (height - median) / (height - 86.4f)
                    } else {
                        (height - median) / (height - 92.9f)
                    }
                }

                28 -> {
                    val median = 90.4f
                    if (height < median) {
                        (height - median) / (height - 87.1f)
                    } else {
                        (height - median) / (height - 93.7f)
                    }
                }

                29 -> {
                    val median = 91.2f
                    if (height < median) {
                        (height - median) / (height - 87.8f)
                    } else {
                        (height - median) / (height - 94.5f)
                    }
                }

                30 -> {
                    val median = 91.9f
                    if (height < median) {
                        (height - median) / (height - 88.5f)
                    } else {
                        (height - median) / (height - 95.3f)
                    }
                }

                31 -> {
                    val median = 92.7f
                    if (height < median) {
                        (height - median) / (height - 89.2f)
                    } else {
                        (height - median) / (height - 96.1f)
                    }
                }

                32 -> {
                    val median = 93.4f
                    if (height < median) {
                        (height - median) / (height - 89.9f)
                    } else {
                        (height - median) / (height - 96.9f)
                    }
                }

                33 -> {
                    val median = 94.1f
                    if (height < median) {
                        (height - median) / (height - 90.5f)
                    } else {
                        (height - median) / (height - 97.6f)
                    }
                }

                34 -> {
                    val median = 94.8f
                    if (height < median) {
                        (height - median) / (height - 91.1f)
                    } else {
                        (height - median) / (height - 98.4f)
                    }
                }

                35 -> {
                    val median = 95.4f
                    if (height < median) {
                        (height - median) / (height - 91.8f)
                    } else {
                        (height - median) / (height - 99.1f)
                    }
                }

                36 -> {
                    val median = 96.1f
                    if (height < median) {
                        (height - median) / (height - 92.4f)
                    } else {
                        (height - median) / (height - 99.8f)
                    }
                }

                37 -> {
                    val median = 96.7f
                    if (height < median) {
                        (height - median) / (height - 93.0f)
                    } else {
                        (height - median) / (height - 100.5f)
                    }
                }

                38 -> {
                    val median = 97.4f
                    if (height < median) {
                        (height - median) / (height - 93.6f)
                    } else {
                        (height - median) / (height - 101.2f)
                    }
                }

                39 -> {
                    val median = 98.0f
                    if (height < median) {
                        (height - median) / (height - 94.2f)
                    } else {
                        (height - median) / (height - 101.8f)
                    }
                }

                40 -> {
                    val median = 98.6f
                    if (height < median) {
                        (height - median) / (height - 94.7f)
                    } else {
                        (height - median) / (height - 102.5f)
                    }
                }

                41 -> {
                    val median = 99.2f
                    if (height < median) {
                        (height - median) / (height - 95.3f)
                    } else {
                        (height - median) / (height - 103.2f)
                    }
                }

                42 -> {
                    val median = 99.9f
                    if (height < median) {
                        (height - median) / (height - 95.9f)
                    } else {
                        (height - median) / (height - 103.8f)
                    }
                }

                43 -> {
                    val median = 100.4f
                    if (height < median) {
                        (height - median) / (height - 96.4f)
                    } else {
                        (height - median) / (height - 104.5f)
                    }
                }

                44 -> {
                    val median = 101.0f
                    if (height < median) {
                        (height - median) / (height - 97.0f)
                    } else {
                        (height - median) / (height - 105.1f)
                    }
                }

                45 -> {
                    val median = 101.6f
                    if (height < median) {
                        (height - median) / (height - 97.5f)
                    } else {
                        (height - median) / (height - 105.7f)
                    }
                }

                46 -> {
                    val median = 102.2f
                    if (height < median) {
                        (height - median) / (height - 98.1f)
                    } else {
                        (height - median) / (height - 106.3f)
                    }
                }

                47 -> {
                    val median = 102.8f
                    if (height < median) {
                        (height - median) / (height - 98.6f)
                    } else {
                        (height - median) / (height - 106.9f)
                    }
                }

                48 -> {
                    val median = 103.3f
                    if (height < median) {
                        (height - median) / (height - 99.1f)
                    } else {
                        (height - median) / (height - 107.5f)
                    }
                }

                49 -> {
                    val median = 103.9f
                    if (height < median) {
                        (height - median) / (height - 99.7f)
                    } else {
                        (height - median) / (height - 108.1f)
                    }
                }

                50 -> {
                    val median = 104.4f
                    if (height < median) {
                        (height - median) / (height - 100.2f)
                    } else {
                        (height - median) / (height - 108.7f)
                    }
                }

                51 -> {
                    val median = 105.0f
                    if (height < median) {
                        (height - median) / (height - 100.7f)
                    } else {
                        (height - median) / (height - 109.3f)
                    }
                }

                52 -> {
                    val median = 105.6f
                    if (height < median) {
                        (height - median) / (height - 101.2f)
                    } else {
                        (height - median) / (height - 109.9f)
                    }
                }

                53 -> {
                    val median = 106.1f
                    if (height < median) {
                        (height - median) / (height - 101.7f)
                    } else {
                        (height - median) / (height - 110.5f)
                    }
                }

                54 -> {
                    val median = 106.7f
                    if (height < median) {
                        (height - median) / (height - 102.3f)
                    } else {
                        (height - median) / (height - 111.1f)
                    }
                }

                55 -> {
                    val median = 107.2f
                    if (height < median) {
                        (height - median) / (height - 102.8f)
                    } else {
                        (height - median) / (height - 111.7f)
                    }
                }

                56 -> {
                    val median = 107.8f
                    if (height < median) {
                        (height - median) / (height - 103.3f)
                    } else {
                        (height - median) / (height - 112.3f)
                    }
                }

                57 -> {
                    val median = 108.3f
                    if (height < median) {
                        (height - median) / (height - 103.8f)
                    } else {
                        (height - median) / (height - 112.8f)
                    }
                }

                58 -> {
                    val median = 108.9f
                    if (height < median) {
                        (height - median) / (height - 104.3f)
                    } else {
                        (height - median) / (height - 113.4f)
                    }
                }

                59 -> {
                    val median = 109.4f
                    if (height < median) {
                        (height - median) / (height - 104.8f)
                    } else {
                        (height - median) / (height - 114.0f)
                    }
                }

                60 -> {
                    val median = 110.0f
                    if (height < median) {
                        (height - median) / (height - 105.3f)
                    } else {
                        (height - median) / (height - 114.6f)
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
                        (height - median) / (height - 47.3f)
                    } else {
                        (height - median) / (height - 51.0f)
                    }
                }

                1 -> {
                    val median = 53.7f
                    if (height < median) {
                        (height - median) / (height - 51.7f)
                    } else {
                        (height - median) / (height - 55.6f)
                    }
                }

                2 -> {
                    val median = 57.1f
                    if (height < median) {
                        (height - median) / (height - 55.0f)
                    } else {
                        (height - median) / (height - 59.1f)
                    }
                }

                3 -> {
                    val median = 59.8f
                    if (height < median) {
                        (height - median) / (height - 57.7f)
                    } else {
                        (height - median) / (height - 61.9f)
                    }
                }

                4 -> {
                    val median = 62.1f
                    if (height < median) {
                        (height - median) / (height - 59.9f)
                    } else {
                        (height - median) / (height - 64.3f)
                    }
                }

                5 -> {
                    val median = 64.0f
                    if (height < median) {
                        (height - median) / (height - 61.8f)
                    } else {
                        (height - median) / (height - 66.2f)
                    }
                }

                6 -> {
                    val median = 65.7f
                    if (height < median) {
                        (height - median) / (height - 63.5f)
                    } else {
                        (height - median) / (height - 68.0f)
                    }
                }

                7 -> {
                    val median = 67.3f
                    if (height < median) {
                        (height - median) / (height - 65.0f)
                    } else {
                        (height - median) / (height - 69.6f)
                    }
                }

                8 -> {
                    val median = 68.7f
                    if (height < median) {
                        (height - median) / (height - 66.4f)
                    } else {
                        (height - median) / (height - 71.1f)
                    }
                }

                9 -> {
                    val median = 70.1f
                    if (height < median) {
                        (height - median) / (height - 67.7f)
                    } else {
                        (height - median) / (height - 72.6f)
                    }
                }

                10 -> {
                    val median = 71.5f
                    if (height < median) {
                        (height - median) / (height - 69.0f)
                    } else {
                        (height - median) / (height - 73.9f)
                    }
                }

                11 -> {
                    val median = 72.8f
                    if (height < median) {
                        (height - median) / (height - 70.3f)
                    } else {
                        (height - median) / (height - 75.3f)
                    }
                }

                12 -> {
                    val median = 74.0f
                    if (height < median) {
                        (height - median) / (height - 71.4f)
                    } else {
                        (height - median) / (height - 76.6f)
                    }
                }

                13 -> {
                    val median = 75.2f
                    if (height < median) {
                        (height - median) / (height - 72.6f)
                    } else {
                        (height - median) / (height - 77.8f)
                    }
                }

                14 -> {
                    val median = 76.4f
                    if (height < median) {
                        (height - median) / (height - 73.7f)
                    } else {
                        (height - median) / (height - 79.1f)
                    }
                }

                15 -> {
                    val median = 77.5f
                    if (height < median) {
                        (height - median) / (height - 74.8f)
                    } else {
                        (height - median) / (height - 80.2f)
                    }
                }

                16 -> {
                    val median = 78.6f
                    if (height < median) {
                        (height - median) / (height - 75.8f)
                    } else {
                        (height - median) / (height - 81.4f)
                    }
                }

                17 -> {
                    val median = 79.7f
                    if (height < median) {
                        (height - median) / (height - 76.8f)
                    } else {
                        (height - median) / (height - 82.5f)
                    }
                }

                18 -> {
                    val median = 80.7f
                    if (height < median) {
                        (height - median) / (height - 77.8f)
                    } else {
                        (height - median) / (height - 83.6f)
                    }
                }

                19 -> {
                    val median = 81.7f
                    if (height < median) {
                        (height - median) / (height - 78.8f)
                    } else {
                        (height - median) / (height - 84.7f)
                    }
                }

                20 -> {
                    val median = 82.7f
                    if (height < median) {
                        (height - median) / (height - 79.7f)
                    } else {
                        (height - median) / (height - 85.7f)
                    }
                }

                21 -> {
                    val median = 83.7f
                    if (height < median) {
                        (height - median) / (height - 80.6f)
                    } else {
                        (height - median) / (height - 86.7f)
                    }
                }

                22 -> {
                    val median = 84.6f
                    if (height < median) {
                        (height - median) / (height - 81.5f)
                    } else {
                        (height - median) / (height - 87.7f)
                    }
                }

                23 -> {
                    val median = 85.5f
                    if (height < median) {
                        (height - median) / (height - 82.3f)
                    } else {
                        (height - median) / (height - 88.7f)
                    }
                }

                24 -> {
                    if (jenisUkur == "Telentang") {
                        val median = 86.4f
                        if (height < median) {
                            (height - median) / (height - 83.2f)
                        } else {
                            (height - median) / (height - 89.6f)
                        }
                    } else {
                        val median = 85.7f
                        if (height < median) {
                            (height - median) / (height - 82.5f)
                        } else {
                            (height - median) / (height - 88.9f)
                        }
                    }
                }

                25 -> {
                    val median = 86.6f
                    if (height < median) {
                        (height - median) / (height - 83.3f)
                    } else {
                        (height - median) / (height - 89.9f)
                    }
                }

                26 -> {
                    val median = 87.4f
                    if (height < median) {
                        (height - median) / (height - 84.1f)
                    } else {
                        (height - median) / (height - 90.8f)
                    }
                }

                27 -> {
                    val median = 88.3f
                    if (height < median) {
                        (height - median) / (height - 84.9f)
                    } else {
                        (height - median) / (height - 91.7f)
                    }
                }

                28 -> {
                    val median = 89.1f
                    if (height < median) {
                        (height - median) / (height - 85.7f)
                    } else {
                        (height - median) / (height - 92.5f)
                    }
                }

                29 -> {
                    val median = 89.9f
                    if (height < median) {
                        (height - median) / (height - 86.4f)
                    } else {
                        (height - median) / (height - 93.4f)
                    }
                }

                30 -> {
                    val median = 90.7f
                    if (height < median) {
                        (height - median) / (height - 87.1f)
                    } else {
                        (height - median) / (height - 94.2f)
                    }
                }

                31 -> {
                    val median = 91.4f
                    if (height < median) {
                        (height - median) / (height - 87.9f)
                    } else {
                        (height - median) / (height - 95.0f)
                    }
                }

                32 -> {
                    val median = 92.2f
                    if (height < median) {
                        (height - median) / (height - 88.6f)
                    } else {
                        (height - median) / (height - 95.8f)
                    }
                }

                33 -> {
                    val median = 92.9f
                    if (height < median) {
                        (height - median) / (height - 89.3f)
                    } else {
                        (height - median) / (height - 96.6f)
                    }
                }

                34 -> {
                    val median = 93.6f
                    if (height < median) {
                        (height - median) / (height - 89.9f)
                    } else {
                        (height - median) / (height - 97.4f)
                    }
                }

                35 -> {
                    val median = 94.4f
                    if (height < median) {
                        (height - median) / (height - 90.6f)
                    } else {
                        (height - median) / (height - 98.1f)
                    }
                }

                36 -> {
                    val median = 95.1f
                    if (height < median) {
                        (height - median) / (height - 91.2f)
                    } else {
                        (height - median) / (height - 98.9f)
                    }
                }

                37 -> {
                    val median = 95.7f
                    if (height < median) {
                        (height - median) / (height - 91.9f)
                    } else {
                        (height - median) / (height - 99.6f)
                    }
                }

                38 -> {
                    val median = 96.4f
                    if (height < median) {
                        (height - median) / (height - 92.5f)
                    } else {
                        (height - median) / (height - 100.3f)
                    }
                }

                39 -> {
                    val median = 97.1f
                    if (height < median) {
                        (height - median) / (height - 93.1f)
                    } else {
                        (height - median) / (height - 101.0f)
                    }
                }

                40 -> {
                    val median = 97.7f
                    if (height < median) {
                        (height - median) / (height - 93.8f)
                    } else {
                        (height - median) / (height - 101.7f)
                    }
                }

                41 -> {
                    val median = 98.4f
                    if (height < median) {
                        (height - median) / (height - 94.4f)
                    } else {
                        (height - median) / (height - 102.4f)
                    }
                }

                42 -> {
                    val median = 99.0f
                    if (height < median) {
                        (height - median) / (height - 95.0f)
                    } else {
                        (height - median) / (height - 103.1f)
                    }
                }

                43 -> {
                    val median = 99.7f
                    if (height < median) {
                        (height - median) / (height - 95.6f)
                    } else {
                        (height - median) / (height - 103.8f)
                    }
                }

                44 -> {
                    val median = 100.3f
                    if (height < median) {
                        (height - median) / (height - 96.2f)
                    } else {
                        (height - median) / (height - 104.5f)
                    }
                }


                45 -> {
                    val median = 100.9f
                    if (height < median) {
                        (height - median) / (height - 96.7f)
                    } else {
                        (height - median) / (height - 105.1f)
                    }
                }

                46 -> {
                    val median = 101.5f
                    if (height < median) {
                        (height - median) / (height - 97.3f)
                    } else {
                        (height - median) / (height - 105.8f)
                    }
                }

                47 -> {
                    val median = 102.1f
                    if (height < median) {
                        (height - median) / (height - 97.9f)
                    } else {
                        (height - median) / (height - 106.4f)
                    }
                }

                48 -> {
                    val median = 102.7f
                    if (height < median) {
                        (height - median) / (height - 98.4f)
                    } else {
                        (height - median) / (height - 107.0f)
                    }
                }

                49 -> {
                    val median = 103.3f
                    if (height < median) {
                        (height - median) / (height - 99.0f)
                    } else {
                        (height - median) / (height - 107.7f)
                    }
                }

                50 -> {
                    val median = 103.9f
                    if (height < median) {
                        (height - median) / (height - 99.5f)
                    } else {
                        (height - median) / (height - 108.3f)
                    }
                }

                51 -> {
                    val median = 104.5f
                    if (height < median) {
                        (height - median) / (height - 100.1f)
                    } else {
                        (height - median) / (height - 108.9f)
                    }
                }

                52 -> {
                    val median = 105.0f
                    if (height < median) {
                        (height - median) / (height - 100.6f)
                    } else {
                        (height - median) / (height - 109.5f)
                    }
                }

                53 -> {
                    val median = 105.6f
                    if (height < median) {
                        (height - median) / (height - 101.1f)
                    } else {
                        (height - median) / (height - 110.1f)
                    }
                }

                54 -> {
                    val median = 106.2f
                    if (height < median) {
                        (height - median) / (height - 101.6f)
                    } else {
                        (height - median) / (height - 110.7f)
                    }
                }

                55 -> {
                    val median = 106.7f
                    if (height < median) {
                        (height - median) / (height - 102.2f)
                    } else {
                        (height - median) / (height - 111.3f)
                    }
                }

                56 -> {
                    val median = 107.3f
                    if (height < median) {
                        (height - median) / (height - 102.7f)
                    } else {
                        (height - median) / (height - 111.9f)
                    }
                }

                57 -> {
                    val median = 107.8f
                    if (height < median) {
                        (height - median) / (height - 103.2f)
                    } else {
                        (height - median) / (height - 112.5f)
                    }
                }

                58 -> {
                    val median = 108.4f
                    if (height < median) {
                        (height - median) / (height - 103.7f)
                    } else {
                        (height - median) / (height - 113.0f)
                    }
                }

                59 -> {
                    val median = 108.9f
                    if (height < median) {
                        (height - median) / (height - 104.2f)
                    } else {
                        (height - median) / (height - 113.6f)
                    }
                }

                60 -> {
                    val median = 109.4f
                    if (height < median) {
                        (height - median) / (height - 104.7f)
                    } else {
                        (height - median) / (height - 114.2f)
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