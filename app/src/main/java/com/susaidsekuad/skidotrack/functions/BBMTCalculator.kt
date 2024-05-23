package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPT(weight: Float, height: Float, birthDate: String, jkAnak: String): Float {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                in 0..24 -> {
                    when (height) {
                        45.0f -> {
                            val median = 2.4f
                            if (weight < median) {
                                (weight - median) / (weight - 2.2f)
                            } else {
                                (weight - median) / (weight - 2.7f)
                            }
                        }

                        45.5f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (weight - 2.3f)
                            } else {
                                (weight - median) / (weight - 2.8f)
                            }
                        }

                        46.0f -> {
                            val median = 2.6f
                            if (weight < median) {
                                (weight - median) / (weight - 2.4f)
                            } else {
                                (weight - median) / (weight - 2.9f)
                            }
                        }

                        46.5f -> {
                            val median = 2.7f
                            if (weight < median) {
                                (weight - median) / (weight - 2.5f)
                            } else {
                                (weight - median) / (weight - 3.0f)
                            }
                        }

                        47.0f -> {
                            val median = 2.8f
                            if (weight < median) {
                                (weight - median) / (weight - 2.5f)
                            } else {
                                (weight - median) / (weight - 3.0f)
                            }
                        }

                        47.5f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (weight - 2.6f)
                            } else {
                                (weight - median) / (weight - 3.1f)
                            }
                        }

                        48.0f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (weight - 2.7f)
                            } else {
                                (weight - median) / (weight - 3.2f)
                            }
                        }

                        48.5f -> {
                            val median = 3.0f
                            if (weight < median) {
                                (weight - median) / (weight - 2.8f)
                            } else {
                                (weight - median) / (weight - 3.3f)
                            }
                        }

                        49.0f -> {
                            val median = 3.1f
                            if (weight < median) {
                                (weight - median) / (weight - 2.9f)
                            } else {
                                (weight - median) / (weight - 3.4f)
                            }
                        }

                        49.5f -> {
                            val median = 3.2f
                            if (weight < median) {
                                (weight - median) / (weight - 3.0f)
                            } else {
                                (weight - median) / (weight - 3.5f)
                            }
                        }

                        50.0f -> {
                            val median = 3.3f
                            if (weight < median) {
                                (weight - median) / (weight - 3.0f)
                            } else {
                                (weight - median) / (weight - 3.6f)
                            }
                        }

                        50.5f -> {
                            val median = 3.4f
                            if (weight < median) {
                                (weight - median) / (weight - 3.1f)
                            } else {
                                (weight - median) / (weight - 3.8f)
                            }
                        }

                        51.0f -> {
                            val median = 3.5f
                            if (weight < median) {
                                (weight - median) / (weight - 3.2f)
                            } else {
                                (weight - median) / (weight - 3.9f)
                            }
                        }

                        51.5f -> {
                            val median = 3.6f
                            if (weight < median) {
                                (weight - median) / (weight - 3.3f)
                            } else {
                                (weight - median) / (weight - 4.0f)
                            }
                        }

                        52.0f -> {
                            val median = 3.8f
                            if (weight < median) {
                                (weight - median) / (weight - 3.5f)
                            } else {
                                (weight - median) / (weight - 4.1f)
                            }
                        }

                        52.5f -> {
                            val median = 3.9f
                            if (weight < median) {
                                (weight - median) / (weight - 3.6f)
                            } else {
                                (weight - median) / (weight - 4.2f)
                            }
                        }

                        53.0f -> {
                            val median = 4.0f
                            if (weight < median) {
                                (weight - median) / (weight - 3.7f)
                            } else {
                                (weight - median) / (weight - 4.4f)
                            }
                        }

                        53.5f -> {
                            val median = 4.1f
                            if (weight < median) {
                                (weight - median) / (weight - 3.8f)
                            } else {
                                (weight - median) / (weight - 4.5f)
                            }
                        }

                        54.0f -> {
                            val median = 4.3f
                            if (weight < median) {
                                (weight - median) / (weight - 3.9f)
                            } else {
                                (weight - median) / (weight - 4.7f)
                            }
                        }

                        54.5f -> {
                            val median = 4.4f
                            if (weight < median) {
                                (weight - median) / (weight - 4.0f)
                            } else {
                                (weight - median) / (weight - 4.8f)
                            }
                        }

                        55.0f -> {
                            val median = 4.5f
                            if (weight < median) {
                                (weight - median) / (weight - 4.2f)
                            } else {
                                (weight - median) / (weight - 5.0f)
                            }
                        }

                        55.5f -> {
                            val median = 4.7f
                            if (weight < median) {
                                (weight - median) / (weight - 4.3f)
                            } else {
                                (weight - median) / (weight - 5.1f)
                            }
                        }

                        56.0f -> {
                            val median = 4.8f
                            if (weight < median) {
                                (weight - median) / (weight - 4.4f)
                            } else {
                                (weight - median) / (weight - 5.3f)
                            }
                        }

                        56.5f -> {
                            val median = 5.0f
                            if (weight < median) {
                                (weight - median) / (weight - 4.6f)
                            } else {
                                (weight - median) / (weight - 5.4f)
                            }
                        }

                        57.0f -> {
                            val median = 5.1f
                            if (weight < median) {
                                (weight - median) / (weight - 4.7f)
                            } else {
                                (weight - median) / (weight - 5.6f)
                            }
                        }

                        57.5f -> {
                            val median = 5.3f
                            if (weight < median) {
                                (weight - median) / (weight - 4.9f)
                            } else {
                                (weight - median) / (weight - 5.7f)
                            }
                        }

                        58.0f -> {
                            val median = 5.4f
                            if (weight < median) {
                                (weight - median) / (weight - 5.0f)
                            } else {
                                (weight - median) / (weight - 5.9f)
                            }
                        }

                        58.5f -> {
                            val median = 5.6f
                            if (weight < median) {
                                (weight - median) / (weight - 5.1f)
                            } else {
                                (weight - median) / (weight - 6.1f)
                            }
                        }

                        59.0f -> {
                            val median = 5.7f
                            if (weight < median) {
                                (weight - median) / (weight - 5.3f)
                            } else {
                                (weight - median) / (weight - 6.2f)
                            }
                        }

                        59.5f -> {
                            val median = 5.9f
                            if (weight < median) {
                                (weight - median) / (weight - 5.4f)
                            } else {
                                (weight - median) / (weight - 6.4f)
                            }
                        }

                        60.0f -> {
                            val median = 6.0f
                            if (weight < median) {
                                (weight - median) / (weight - 5.5f)
                            } else {
                                (weight - median) / (weight - 6.5f)
                            }
                        }

                        60.5f -> {
                            val median = 6.1f
                            if (weight < median) {
                                (weight - median) / (weight - 5.6f)
                            } else {
                                (weight - median) / (weight - 6.7f)
                            }
                        }

                        61.0f -> {
                            val median = 6.3f
                            if (weight < median) {
                                (weight - median) / (weight - 5.8f)
                            } else {
                                (weight - median) / (weight - 6.8f)
                            }
                        }

                        61.5f -> {
                            val median = 6.4f
                            if (weight < median) {
                                (weight - median) / (weight - 5.9f)
                            } else {
                                (weight - median) / (weight - 7.0f)
                            }
                        }

                        62.0f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (weight - 6.1f)
                            } else {
                                (weight - median) / (weight - 7.2f)
                            }
                        }

                        62.5f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (weight - 6.1f)
                            } else {
                                (weight - median) / (weight - 7.2f)
                            }
                        }

                        63.0f -> {
                            val median = 6.8f
                            if (weight < median) {
                                (weight - median) / (weight - 6.2f)
                            } else {
                                (weight - median) / (weight - 7.4f)
                            }
                        }

                        63.5f -> {
                            val median = 6.9f
                            if (weight < median) {
                                (weight - median) / (weight - 6.4f)
                            } else {
                                (weight - median) / (weight - 7.5f)
                            }
                        }

                        64.0f -> {
                            val median = 7.1f
                            if (weight < median) {
                                (weight - median) / (weight - 6.6f)
                            } else {
                                (weight - median) / (weight - 7.8f)
                            }
                        }

                        64.5f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (weight - 6.7f)
                            } else {
                                (weight - median) / (weight - 8.9f)
                            }
                        }

                        65.0f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (weight - 6.7f)
                            } else {
                                (weight - median) / (weight - 7.9f)
                            }
                        }

                        65.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (weight - 6.8f)
                            } else {
                                (weight - median) / (weight - 8.0f)
                            }
                        }

                        66.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (weight - 6.9f)
                            } else {
                                (weight - median) / (weight - 8.2f)
                            }
                        }

                        66.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (weight - 7.0f)
                            } else {
                                (weight - median) / (weight - 8.3f)
                            }
                        }

                        67.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (weight - 7.1f)
                            } else {
                                (weight - median) / (weight - 8.4f)
                            }
                        }

                        67.5f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (weight - 7.2f)
                            } else {
                                (weight - median) / (weight - 8.5f)
                            }
                        }

                        68.0f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (weight - 7.3f)
                            } else {
                                (weight - median) / (weight - 8.7f)
                            }
                        }

                        68.5f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (weight - 7.3f)
                            } else {
                                (weight - median) / (weight - 8.7f)
                            }
                        }

                        69.0f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (weight - 7.6f)
                            } else {
                                (weight - median) / (weight - 8.9f)
                            }
                        }

                        69.5f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (weight - 7.7f)
                            } else {
                                (weight - median) / (weight - 9.0f)
                            }
                        }

                        70.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (weight - 7.8f)
                            } else {
                                (weight - median) / (weight - 9.2f)
                            }
                        }

                        70.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (weight - 7.9f)
                            } else {
                                (weight - median) / (weight - 9.3f)
                            }
                        }

                        71.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (weight - 8.0f)
                            } else {
                                (weight - median) / (weight - 9.4f)
                            }
                        }

                        71.5f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (weight - 8.1f)
                            } else {
                                (weight - median) / (weight - 9.5f)
                            }
                        }

                        72.0f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (weight - 8.2f)
                            } else {
                                (weight - median) / (weight - 9.6f)
                            }
                        }

                        72.5f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (weight - 8.3f)
                            } else {
                                (weight - median) / (weight - 9.8f)
                            }
                        }

                        73.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (weight - 8.4f)
                            } else {
                                (weight - median) / (weight - 9.9f)
                            }
                        }

                        73.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (weight - 8.5f)
                            } else {
                                (weight - median) / (weight - 10.0f)
                            }
                        }

                        74.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (weight - 8.6f)
                            } else {
                                (weight - median) / (weight - 10.1f)
                            }
                        }

                        74.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (weight - 8.7f)
                            } else {
                                (weight - median) / (weight - 10.2f)
                            }
                        }

                        75.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (weight - 8.8f)
                            } else {
                                (weight - median) / (weight - 10.3f)
                            }
                        }

                        75.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (weight - 8.8f)
                            } else {
                                (weight - median) / (weight - 10.4f)
                            }
                        }

                        76.0f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (weight - 8.9f)
                            } else {
                                (weight - median) / (weight - 10.6f)
                            }
                        }

                        76.5f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (weight - 9.0f)
                            } else {
                                (weight - median) / (weight - 10.7f)
                            }
                        }

                        77.0f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (weight - 9.1f)
                            } else {
                                (weight - median) / (weight - 10.8f)
                            }
                        }

                        77.5f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (weight - 9.2f)
                            } else {
                                (weight - median) / (weight - 10.9f)
                            }
                        }

                        78.0f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (weight - 9.3f)
                            } else {
                                (weight - median) / (weight - 11.0f)
                            }
                        }

                        78.5f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (weight - 9.4f)
                            } else {
                                (weight - median) / (weight - 11.1f)
                            }
                        }

                        79.0f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (weight - 9.5f)
                            } else {
                                (weight - median) / (weight - 11.2f)
                            }
                        }

                        79.5f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (weight - 9.5f)
                            } else {
                                (weight - median) / (weight - 11.3f)
                            }
                        }

                        80.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (weight - 9.6f)
                            } else {
                                (weight - median) / (weight - 11.4f)
                            }
                        }

                        80.5f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (weight - 9.7f)
                            } else {
                                (weight - median) / (weight - 11.5f)
                            }
                        }

                        81.0f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (weight - 9.8f)
                            } else {
                                (weight - median) / (weight - 11.6f)
                            }
                        }

                        81.5f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (weight - 9.9f)
                            } else {
                                (weight - median) / (weight - 11.7f)
                            }
                        }

                        82.0f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (weight - 10.0f)
                            } else {
                                (weight - median) / (weight - 11.8f)
                            }
                        }

                        82.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (weight - 10.1f)
                            } else {
                                (weight - median) / (weight - 11.9f)
                            }
                        }

                        83.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (weight - 10.2f)
                            } else {
                                (weight - median) / (weight - 12.0f)
                            }
                        }

                        83.5f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (weight - 10.3f)
                            } else {
                                (weight - median) / (weight - 12.1f)
                            }
                        }

                        84.0f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (weight - 10.4f)
                            } else {
                                (weight - median) / (weight - 12.2f)
                            }
                        }

                        84.5f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (weight - 10.5f)
                            } else {
                                (weight - median) / (weight - 12.4f)
                            }
                        }

                        85.0f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (weight - 10.6f)
                            } else {
                                (weight - median) / (weight - 12.5f)
                            }
                        }

                        85.5f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (weight - 10.7f)
                            } else {
                                (weight - median) / (weight - 12.6f)
                            }
                        }

                        86.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (weight - 10.8f)
                            } else {
                                (weight - median) / (weight - 12.8f)
                            }
                        }

                        86.5f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (weight - 11.0f)
                            } else {
                                (weight - median) / (weight - 12.9f)
                            }
                        }

                        87.0f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (weight - 11.1f)
                            } else {
                                (weight - median) / (weight - 13.0f)
                            }
                        }

                        87.5f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (weight - 11.2f)
                            } else {
                                (weight - median) / (weight - 13.2f)
                            }
                        }

                        88.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (weight - 11.3f)
                            } else {
                                (weight - median) / (weight - 13.3f)
                            }
                        }

                        88.5f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (weight - 11.4f)
                            } else {
                                (weight - median) / (weight - 13.4f)
                            }
                        }

                        89.0f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (weight - 11.5f)
                            } else {
                                (weight - median) / (weight - 13.5f)
                            }
                        }

                        89.5f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (weight - 11.6f)
                            } else {
                                (weight - median) / (weight - 13.7f)
                            }
                        }

                        90.0f -> {
                            val median = 12.7f
                            if (weight < median) {
                                (weight - median) / (weight - 11.8f)
                            } else {
                                (weight - median) / (weight - 13.8f)
                            }
                        }

                        90.5f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (weight - 11.9f)
                            } else {
                                (weight - median) / (weight - 13.9f)
                            }
                        }

                        91.0f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (weight - 12.0f)
                            } else {
                                (weight - median) / (weight - 14.1f)
                            }
                        }

                        91.5f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (weight - 12.1f)
                            } else {
                                (weight - median) / (weight - 14.2f)
                            }
                        }

                        92.0f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (weight - 12.2f)
                            } else {
                                (weight - median) / (weight - 14.3f)
                            }
                        }

                        92.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (weight - 12.3f)
                            } else {
                                (weight - median) / (weight - 14.4f)
                            }
                        }

                        93.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (weight - 12.4f)
                            } else {
                                (weight - median) / (weight - 14.6f)
                            }
                        }

                        93.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (weight - 12.5f)
                            } else {
                                (weight - median) / (weight - 14.7f)
                            }
                        }

                        94.0f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (weight - 12.6f)
                            } else {
                                (weight - median) / (weight - 14.8f)
                            }
                        }

                        94.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (weight - 12.7f)
                            } else {
                                (weight - median) / (weight - 14.9f)
                            }
                        }

                        95.0f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (weight - 12.8f)
                            } else {
                                (weight - median) / (weight - 15.1f)
                            }
                        }

                        95.5f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (weight - 12.9f)
                            } else {
                                (weight - median) / (weight - 15.2f)
                            }
                        }

                        96.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (weight - 13.1f)
                            } else {
                                (weight - median) / (weight - 15.3f)
                            }
                        }

                        96.5f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (weight - 13.2f)
                            } else {
                                (weight - median) / (weight - 15.5f)
                            }
                        }

                        97.0f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (weight - 13.3f)
                            } else {
                                (weight - median) / (weight - 15.6f)
                            }
                        }

                        97.5f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (weight - 13.4f)
                            } else {
                                (weight - median) / (weight - 15.7f)
                            }
                        }

                        98.0f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (weight - 13.5f)
                            } else {
                                (weight - median) / (weight - 15.9f)
                            }
                        }

                        98.5f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (weight - 13.6f)
                            } else {
                                (weight - median) / (weight - 16.0f)
                            }
                        }

                        99.0f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (weight - 13.7f)
                            } else {
                                (weight - median) / (weight - 16.2f)
                            }
                        }

                        99.5f -> {
                            val median = 15.0f
                            if (weight < median) {
                                (weight - median) / (weight - 13.9f)
                            } else {
                                (weight - median) / (weight - 16.3f)
                            }
                        }

                        100.0f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (weight - 14.0f)
                            } else {
                                (weight - median) / (weight - 16.5f)
                            }
                        }

                        100.5f -> {
                            val median = 15.3f
                            if (weight < median) {
                                (weight - median) / (weight - 14.1f)
                            } else {
                                (weight - median) / (weight - 16.6f)
                            }
                        }

                        101.0f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (weight - 14.2f)
                            } else {
                                (weight - median) / (weight - 16.8f)
                            }
                        }

                        101.5f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (weight - 14.4f)
                            } else {
                                (weight - median) / (weight - 16.9f)
                            }
                        }

                        102.0f -> {
                            val median = 15.7f
                            if (weight < median) {
                                (weight - median) / (weight - 14.5f)
                            } else {
                                (weight - median) / (weight - 17.1f)
                            }
                        }

                        102.5f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (weight - 14.6f)
                            } else {
                                (weight - median) / (weight - 17.3f)
                            }
                        }

                        103.0f -> {
                            val median = 16.0f
                            if (weight < median) {
                                (weight - median) / (weight - 14.8f)
                            } else {
                                (weight - median) / (weight - 17.4f)
                            }
                        }

                        103.5f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (weight - 14.9f)
                            } else {
                                (weight - median) / (weight - 17.6f)
                            }
                        }

                        104.0f -> {
                            val median = 16.3f
                            if (weight < median) {
                                (weight - median) / (weight - 15.0f)
                            } else {
                                (weight - median) / (weight - 17.8f)
                            }
                        }

                        104.5f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (weight - 15.2f)
                            } else {
                                (weight - median) / (weight - 17.9f)
                            }
                        }

                        105.0f -> {
                            val median = 16.6f
                            if (weight < median) {
                                (weight - median) / (weight - 15.3f)
                            } else {
                                (weight - median) / (weight - 18.1f)
                            }
                        }

                        105.5f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (weight - 15.4f)
                            } else {
                                (weight - median) / (weight - 18.3f)
                            }
                        }

                        106.0f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (weight - 15.6f)
                            } else {
                                (weight - median) / (weight - 18.5f)
                            }
                        }

                        106.5f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (weight - 15.7f)
                            } else {
                                (weight - median) / (weight - 18.6f)
                            }
                        }

                        107.0f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (weight - 15.9f)
                            } else {
                                (weight - median) / (weight - 18.8f)
                            }
                        }

                        107.5f -> {
                            val median = 17.4f
                            if (weight < median) {
                                (weight - median) / (weight - 16.0f)
                            } else {
                                (weight - median) / (weight - 19.0f)
                            }
                        }

                        108.0f -> {
                            val median = 17.6f
                            if (weight < median) {
                                (weight - median) / (weight - 16.2f)
                            } else {
                                (weight - median) / (weight - 19.2f)
                            }
                        }

                        108.5f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (weight - 16.3f)
                            } else {
                                (weight - median) / (weight - 19.4f)
                            }
                        }

                        109.0f -> {
                            val median = 17.9f
                            if (weight < median) {
                                (weight - median) / (weight - 16.5f)
                            } else {
                                (weight - median) / (weight - 19.6f)
                            }
                        }

                        109.5f -> {
                            val median = 18.1f
                            if (weight < median) {
                                (weight - median) / (weight - 16.6f)
                            } else {
                                (weight - median) / (weight - 19.8f)
                            }
                        }

                        110.0f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (weight - 16.8f)
                            } else {
                                (weight - median) / (weight - 20.0f)
                            }
                        }

                        else -> {
                            0f
                        }
                    }
                }

                in 25..60 -> {
                    when (height) {
                        65.0f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (weight - 6.9f)
                            } else {
                                (weight - median) / (weight - 8.1f)
                            }
                        }

                        65.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (weight - 7.0f)
                            } else {
                                (weight - median) / (weight - 8.2f)
                            }
                        }

                        66.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (weight - 7.1f)
                            } else {
                                (weight - median) / (weight - 8.3f)
                            }
                        }

                        66.5f -> {
                            val median = 7.8f
                            if (weight < median) {
                                (weight - median) / (weight - 7.2f)
                            } else {
                                (weight - median) / (weight - 8.5f)
                            }
                        }

                        67.0f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (weight - 7.3f)
                            } else {
                                (weight - median) / (weight - 8.6f)
                            }
                        }

                        67.5f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (weight - 7.4f)
                            } else {
                                (weight - median) / (weight - 8.7f)
                            }
                        }

                        68.0f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (weight - 7.5f)
                            } else {
                                (weight - median) / (weight - 8.8f)
                            }
                        }

                        68.5f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (weight - 7.6f)
                            } else {
                                (weight - median) / (weight - 9.0f)
                            }
                        }

                        69.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (weight - 7.7f)
                            } else {
                                (weight - median) / (weight - 9.1f)
                            }
                        }

                        69.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (weight - 7.8f)
                            } else {
                                (weight - median) / (weight - 9.2f)
                            }
                        }

                        70.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (weight - 7.9f)
                            } else {
                                (weight - median) / (weight - 9.3f)
                            }
                        }

                        70.5f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (weight - 8.0f)
                            } else {
                                (weight - median) / (weight - 9.5f)
                            }
                        }

                        71.0f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (weight - 8.1f)
                            } else {
                                (weight - median) / (weight - 9.6f)
                            }
                        }

                        71.5f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (weight - 8.2f)
                            } else {
                                (weight - median) / (weight - 9.7f)
                            }
                        }

                        72.0f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (weight - 8.3f)
                            } else {
                                (weight - median) / (weight - 9.8f)
                            }
                        }

                        72.5f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (weight - 8.4f)
                            } else {
                                (weight - median) / (weight - 9.9f)
                            }
                        }

                        73.0f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (weight - 8.5f)
                            } else {
                                (weight - median) / (weight - 10.0f)
                            }
                        }

                        73.5f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (weight - 8.6f)
                            } else {
                                (weight - median) / (weight - 10.2f)
                            }
                        }

                        74.0f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (weight - 8.7f)
                            } else {
                                (weight - median) / (weight - 10.3f)
                            }
                        }

                        74.5f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (weight - 8.8f)
                            } else {
                                (weight - median) / (weight - 10.4f)
                            }
                        }

                        75.0f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (weight - 8.9f)
                            } else {
                                (weight - median) / (weight - 10.5f)
                            }
                        }

                        75.5f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (weight - 9.0f)
                            } else {
                                (weight - median) / (weight - 10.6f)
                            }
                        }

                        76.0f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (weight - 9.1f)
                            } else {
                                (weight - median) / (weight - 10.7f)
                            }
                        }

                        76.5f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (weight - 9.2f)
                            } else {
                                (weight - median) / (weight - 10.8f)
                            }
                        }

                        77.0f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (weight - 9.2f)
                            } else {
                                (weight - median) / (weight - 10.9f)
                            }
                        }

                        77.5f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (weight - 9.3f)
                            } else {
                                (weight - median) / (weight - 11.0f)
                            }
                        }

                        78.0f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (weight - 9.4f)
                            } else {
                                (weight - median) / (weight - 11.1f)
                            }
                        }

                        78.5f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (weight - 9.5f)
                            } else {
                                (weight - median) / (weight - 11.2f)
                            }
                        }

                        79.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (weight - 9.6f)
                            } else {
                                (weight - median) / (weight - 11.3f)
                            }
                        }

                        79.5f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (weight - 9.7f)
                            } else {
                                (weight - median) / (weight - 11.4f)
                            }
                        }

                        80.0f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (weight - 9.7f)
                            } else {
                                (weight - median) / (weight - 11.5f)
                            }
                        }

                        80.5f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (weight - 9.8f)
                            } else {
                                (weight - median) / (weight - 11.6f)
                            }
                        }

                        81.0f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (weight - 9.9f)
                            } else {
                                (weight - median) / (weight - 11.7f)
                            }
                        }

                        81.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (weight - 10.0f)
                            } else {
                                (weight - median) / (weight - 11.8f)
                            }
                        }

                        82.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (weight - 10.1f)
                            } else {
                                (weight - median) / (weight - 11.9f)
                            }
                        }

                        82.5f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (weight - 10.2f)
                            } else {
                                (weight - median) / (weight - 12.1f)
                            }
                        }

                        83.0f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (weight - 10.3f)
                            } else {
                                (weight - median) / (weight - 12.2f)
                            }
                        }

                        83.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (weight - 10.4f)
                            } else {
                                (weight - median) / (weight - 12.3f)
                            }
                        }

                        84.0f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (weight - 10.5f)
                            } else {
                                (weight - median) / (weight - 12.4f)
                            }
                        }

                        84.5f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (weight - 10.7f)
                            } else {
                                (weight - median) / (weight - 12.5f)
                            }
                        }

                        85.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (weight - 10.8f)
                            } else {
                                (weight - median) / (weight - 12.7f)
                            }
                        }

                        85.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (weight - 10.9f)
                            } else {
                                (weight - median) / (weight - 12.8f)
                            }
                        }

                        86.0f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (weight - 11.0f)
                            } else {
                                (weight - median) / (weight - 12.9f)
                            }
                        }

                        86.5f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (weight - 11.1f)
                            } else {
                                (weight - median) / (weight - 13.1f)
                            }
                        }

                        87.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (weight - 11.2f)
                            } else {
                                (weight - median) / (weight - 13.2f)
                            }
                        }

                        87.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (weight - 11.3f)
                            } else {
                                (weight - median) / (weight - 13.3f)
                            }
                        }

                        88.0f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (weight - 11.5f)
                            } else {
                                (weight - median) / (weight - 13.5f)
                            }
                        }

                        88.5f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (weight - 11.6f)
                            } else {
                                (weight - median) / (weight - 13.6f)
                            }
                        }

                        89.0f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (weight - 11.7f)
                            } else {
                                (weight - median) / (weight - 13.7f)
                            }
                        }

                        89.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (weight - 11.8f)
                            } else {
                                (weight - median) / (weight - 13.9f)
                            }
                        }

                        90.0f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (weight - 11.9f)
                            } else {
                                (weight - median) / (weight - 14.0f)
                            }
                        }

                        90.5f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (weight - 12.0f)
                            } else {
                                (weight - median) / (weight - 14.1f)
                            }
                        }

                        91.0f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (weight - 12.1f)
                            } else {
                                (weight - median) / (weight - 14.2f)
                            }
                        }

                        91.5f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (weight - 12.2f)
                            } else {
                                (weight - median) / (weight - 14.4f)
                            }
                        }

                        92.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (weight - 12.3f)
                            } else {
                                (weight - median) / (weight - 14.5f)
                            }
                        }

                        92.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (weight - 12.4f)
                            } else {
                                (weight - median) / (weight - 14.6f)
                            }
                        }

                        93.0f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (weight - 12.6f)
                            } else {
                                (weight - median) / (weight - 14.7f)
                            }
                        }

                        93.5f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (weight - 12.7f)
                            } else {
                                (weight - median) / (weight - 14.9f)
                            }
                        }

                        94.0f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (weight - 12.8f)
                            } else {
                                (weight - median) / (weight - 15.0f)
                            }
                        }

                        94.5f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (weight - 12.9f)
                            } else {
                                (weight - median) / (weight - 15.1f)
                            }
                        }

                        95.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (weight - 13.0f)
                            } else {
                                (weight - median) / (weight - 15.3f)
                            }
                        }

                        95.5f -> {
                            val median = 14.2f
                            if (weight < median) {
                                (weight - median) / (weight - 13.1f)
                            } else {
                                (weight - median) / (weight - 15.4f)
                            }
                        }

                        96.0f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (weight - 13.2f)
                            } else {
                                (weight - median) / (weight - 15.5f)
                            }
                        }

                        96.5f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (weight - 13.3f)
                            } else {
                                (weight - median) / (weight - 15.7f)
                            }
                        }

                        97.0f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (weight - 13.4f)
                            } else {
                                (weight - median) / (weight - 15.8f)
                            }
                        }

                        97.5f -> {
                            val median = 14.7f
                            if (weight < median) {
                                (weight - median) / (weight - 13.6f)
                            } else {
                                (weight - median) / (weight - 15.9f)
                            }
                        }

                        98.0f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (weight - 13.7f)
                            } else {
                                (weight - median) / (weight - 16.1f)
                            }
                        }

                        98.5f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (weight - 13.8f)
                            } else {
                                (weight - median) / (weight - 16.2f)
                            }
                        }

                        99.0f -> {
                            val median = 15.1f
                            if (weight < median) {
                                (weight - median) / (weight - 13.9f)
                            } else {
                                (weight - median) / (weight - 16.4f)
                            }
                        }

                        99.5f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (weight - 14.0f)
                            } else {
                                (weight - median) / (weight - 16.5f)
                            }
                        }

                        100.0f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (weight - 14.2f)
                            } else {
                                (weight - median) / (weight - 16.7f)
                            }
                        }

                        100.5f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (weight - 14.3f)
                            } else {
                                (weight - median) / (weight - 16.8f)
                            }
                        }

                        101.0f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (weight - 14.4f)
                            } else {
                                (weight - median) / (weight - 17.0f)
                            }
                        }

                        101.5f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (weight - 14.5f)
                            } else {
                                (weight - median) / (weight - 17.2f)
                            }
                        }

                        102.0f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (weight - 14.7f)
                            } else {
                                (weight - median) / (weight - 17.3f)
                            }
                        }

                        102.5f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (weight - 14.8f)
                            } else {
                                (weight - median) / (weight - 17.5f)
                            }
                        }

                        103.0f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (weight - 14.9f)
                            } else {
                                (weight - median) / (weight - 17.7f)
                            }
                        }

                        103.5f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (weight - 15.1f)
                            } else {
                                (weight - median) / (weight - 17.8f)
                            }
                        }

                        104.0f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (weight - 15.2f)
                            } else {
                                (weight - median) / (weight - 18.0f)
                            }
                        }

                        104.5f -> {
                            val median = 16.7f
                            if (weight < median) {
                                (weight - median) / (weight - 15.4f)
                            } else {
                                (weight - median) / (weight - 18.2f)
                            }
                        }

                        105.0f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (weight - 15.5f)
                            } else {
                                (weight - median) / (weight - 18.4f)
                            }
                        }

                        105.5f -> {
                            val median = 17.0f
                            if (weight < median) {
                                (weight - median) / (weight - 15.6f)
                            } else {
                                (weight - median) / (weight - 18.5f)
                            }
                        }

                        106.0f -> {
                            val median = 17.2f
                            if (weight < median) {
                                (weight - median) / (weight - 15.8f)
                            } else {
                                (weight - median) / (weight - 18.7f)
                            }
                        }

                        106.5f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (weight - 15.9f)
                            } else {
                                (weight - median) / (weight - 18.9f)
                            }
                        }

                        107.0f -> {
                            val median = 17.5f
                            if (weight < median) {
                                (weight - median) / (weight - 16.1f)
                            } else {
                                (weight - median) / (weight - 19.1f)
                            }
                        }

                        107.5f -> {
                            val median = 17.7f
                            if (weight < median) {
                                (weight - median) / (weight - 16.2f)
                            } else {
                                (weight - median) / (weight - 19.3f)
                            }
                        }

                        108.0f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (weight - 16.4f)
                            } else {
                                (weight - median) / (weight - 19.5f)
                            }
                        }

                        108.5f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (weight - 16.5f)
                            } else {
                                (weight - median) / (weight - 19.7f)
                            }
                        }

                        109.0f -> {
                            val median = 18.2f
                            if (weight < median) {
                                (weight - median) / (weight - 16.7f)
                            } else {
                                (weight - median) / (weight - 19.8f)
                            }
                        }

                        109.5f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (weight - 16.8f)
                            } else {
                                (weight - median) / (weight - 20.0f)
                            }
                        }

                        110.0f -> {
                            val median = 18.5f
                            if (weight < median) {
                                (weight - median) / (weight - 17.0f)
                            } else {
                                (weight - median) / (weight - 20.2f)
                            }
                        }

                        110.5f -> {
                            val median = 18.7f
                            if (weight < median) {
                                (weight - median) / (weight - 17.1f)
                            } else {
                                (weight - median) / (weight - 20.4f)
                            }
                        }

                        111f -> {
                            val median = 18.9f
                            if (weight < median) {
                                (weight - median) / (weight - 17.3f)
                            } else {
                                (weight - median) / (weight - 20.7f)
                            }
                        }

                        111.5f -> {
                            val median = 19.1f
                            if (weight < median) {
                                (weight - median) / (weight - 17.5f)
                            } else {
                                (weight - median) / (weight - 20.9f)
                            }
                        }

                        112.0f -> {
                            val median = 19.2f
                            if (weight < median) {
                                (weight - median) / (weight - 17.6f)
                            } else {
                                (weight - median) / (weight - 21.1f)
                            }
                        }

                        112.5f -> {
                            val median = 19.4f
                            if (weight < median) {
                                (weight - median) / (weight - 17.8f)
                            } else {
                                (weight - median) / (weight - 21.3f)
                            }
                        }

                        113.0f -> {
                            val median = 19.6f
                            if (weight < median) {
                                (weight - median) / (weight - 18.0f)
                            } else {
                                (weight - median) / (weight - 21.5f)
                            }
                        }

                        113.5f -> {
                            val median = 19.8f
                            if (weight < median) {
                                (weight - median) / (weight - 18.1f)
                            } else {
                                (weight - median) / (weight - 21.7f)
                            }
                        }

                        114.0f -> {
                            val median = 20.0f
                            if (weight < median) {
                                (weight - median) / (weight - 18.3f)
                            } else {
                                (weight - median) / (weight - 21.9f)
                            }
                        }

                        114.5f -> {
                            val median = 20.2f
                            if (weight < median) {
                                (weight - median) / (weight - 18.5f)
                            } else {
                                (weight - median) / (weight - 22.1f)
                            }
                        }

                        115.0f -> {
                            val median = 20.4f
                            if (weight < median) {
                                (weight - median) / (weight - 18.6f)
                            } else {
                                (weight - median) / (weight - 22.4f)
                            }
                        }

                        115.5f -> {
                            val median = 20.6f
                            if (weight < median) {
                                (weight - median) / (weight - 18.8f)
                            } else {
                                (weight - median) / (weight - 22.6f)
                            }
                        }

                        116.0f -> {
                            val median = 20.8f
                            if (weight < median) {
                                (weight - median) / (weight - 19.0f)
                            } else {
                                (weight - median) / (weight - 22.8f)
                            }
                        }

                        116.5f -> {
                            val median = 21.0f
                            if (weight < median) {
                                (weight - median) / (weight - 19.2f)
                            } else {
                                (weight - median) / (weight - 23.0f)
                            }
                        }

                        117.0f -> {
                            val median = 21.2f
                            if (weight < median) {
                                (weight - median) / (weight - 19.3f)
                            } else {
                                (weight - median) / (weight - 23.3f)
                            }
                        }

                        117.5f -> {
                            val median = 21.4f
                            if (weight < median) {
                                (weight - median) / (weight - 19.5f)
                            } else {
                                (weight - median) / (weight - 23.5f)
                            }
                        }

                        118.0f -> {
                            val median = 21.6f
                            if (weight < median) {
                                (weight - median) / (weight - 19.7f)
                            } else {
                                (weight - median) / (weight - 23.7f)
                            }
                        }

                        118.5f -> {
                            val median = 21.8f
                            if (weight < median) {
                                (weight - median) / (weight - 19.9f)
                            } else {
                                (weight - median) / (weight - 23.9f)
                            }
                        }

                        119.0f -> {
                            val median = 22.0f
                            if (weight < median) {
                                (weight - median) / (weight - 20.0f)
                            } else {
                                (weight - median) / (weight - 24.1f)
                            }
                        }

                        119.5f -> {
                            val median = 22.2f
                            if (weight < median) {
                                (weight - median) / (weight - 20.2f)
                            } else {
                                (weight - median) / (weight - 24.4f)
                            }
                        }

                        120.0f -> {
                            val median = 22.4f
                            if (weight < median) {
                                (weight - median) / (weight - 20.4f)
                            } else {
                                (weight - median) / (weight - 24.6f)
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

        "Perempuan" -> {
            when (totalMonths(birthDate)) {
                in 0..24 -> {
                    when (height) {
                        45.0f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (weight - 2.3f)
                            } else {
                                (weight - median) / (weight - 2.7f)
                            }
                        }

                        45.5f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (weight - 2.3f)
                            } else {
                                (weight - median) / (weight - 2.8f)
                            }
                        }

                        46.0f -> {
                            val median = 2.6f
                            if (weight < median) {
                                (weight - median) / (weight - 2.4f)
                            } else {
                                (weight - median) / (weight - 2.9f)
                            }
                        }

                        46.5f -> {
                            val median = 2.7f
                            if (weight < median) {
                                (weight - median) / (weight - 2.5f)
                            } else {
                                (weight - median) / (weight - 3.0f)
                            }
                        }

                        47.0f -> {
                            val median = 2.8f
                            if (weight < median) {
                                (weight - median) / (weight - 2.6f)
                            } else {
                                (weight - median) / (weight - 3.1f)
                            }
                        }

                        47.5f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (weight - 2.6f)
                            } else {
                                (weight - median) / (weight - 3.2f)
                            }
                        }

                        48.0f -> {
                            val median = 3.0f
                            if (weight < median) {
                                (weight - median) / (weight - 2.7f)
                            } else {
                                (weight - median) / (weight - 3.3f)
                            }
                        }

                        48.5f -> {
                            val median = 3.1f
                            if (weight < median) {
                                (weight - median) / (weight - 2.8f)
                            } else {
                                (weight - median) / (weight - 3.4f)
                            }
                        }

                        49.0f -> {
                            val median = 3.2f
                            if (weight < median) {
                                (weight - median) / (weight - 2.9f)
                            } else {
                                (weight - median) / (weight - 3.5f)
                            }
                        }

                        49.5f -> {
                            val median = 3.3f
                            if (weight < median) {
                                (weight - median) / (weight - 3.0f)
                            } else {
                                (weight - median) / (weight - 3.6f)
                            }
                        }

                        50.0f -> {
                            val median = 3.4f
                            if (weight < median) {
                                (weight - median) / (weight - 3.1f)
                            } else {
                                (weight - median) / (weight - 3.7f)
                            }
                        }

                        50.5f -> {
                            val median = 3.5f
                            if (weight < median) {
                                (weight - median) / (weight - 3.2f)
                            } else {
                                (weight - median) / (weight - 3.8f)
                            }
                        }

                        51.0f -> {
                            val median = 3.6f
                            if (weight < median) {
                                (weight - median) / (weight - 3.3f)
                            } else {
                                (weight - median) / (weight - 3.9f)
                            }
                        }

                        51.5f -> {
                            val median = 3.7f
                            if (weight < median) {
                                (weight - median) / (weight - 3.4f)
                            } else {
                                (weight - median) / (weight - 4.0f)
                            }
                        }

                        52.0f -> {
                            val median = 3.8f
                            if (weight < median) {
                                (weight - median) / (weight - 3.5f)
                            } else {
                                (weight - median) / (weight - 4.2f)
                            }
                        }

                        52.5f -> {
                            val median = 3.9f
                            if (weight < median) {
                                (weight - median) / (weight - 3.6f)
                            } else {
                                (weight - median) / (weight - 4.3f)
                            }
                        }

                        53.0f -> {
                            val median = 4.0f
                            if (weight < median) {
                                (weight - median) / (weight - 3.7f)
                            } else {
                                (weight - median) / (weight - 4.4f)
                            }
                        }

                        53.5f -> {
                            val median = 4.2f
                            if (weight < median) {
                                (weight - median) / (weight - 3.8f)
                            } else {
                                (weight - median) / (weight - 4.6f)
                            }
                        }

                        54.0f -> {
                            val median = 4.3f
                            if (weight < median) {
                                (weight - median) / (weight - 3.9f)
                            } else {
                                (weight - median) / (weight - 4.7f)
                            }
                        }

                        54.5f -> {
                            val median = 4.4f
                            if (weight < median) {
                                (weight - median) / (weight - 4.0f)
                            } else {
                                (weight - median) / (weight - 4.8f)
                            }
                        }

                        55.0f -> {
                            val median = 4.5f
                            if (weight < median) {
                                (weight - median) / (weight - 4.2f)
                            } else {
                                (weight - median) / (weight - 5.0f)
                            }
                        }

                        55.5f -> {
                            val median = 4.7f
                            if (weight < median) {
                                (weight - median) / (weight - 4.3f)
                            } else {
                                (weight - median) / (weight - 5.1f)
                            }
                        }

                        56.0f -> {
                            val median = 4.8f
                            if (weight < median) {
                                (weight - median) / (weight - 4.4f)
                            } else {
                                (weight - median) / (weight - 5.3f)
                            }
                        }

                        56.5f -> {
                            val median = 5.0f
                            if (weight < median) {
                                (weight - median) / (weight - 4.5f)
                            } else {
                                (weight - median) / (weight - 5.4f)
                            }
                        }

                        57.0f -> {
                            val median = 5.1f
                            if (weight < median) {
                                (weight - median) / (weight - 4.6f)
                            } else {
                                (weight - median) / (weight - 5.6f)
                            }
                        }

                        57.5f -> {
                            val median = 5.2f
                            if (weight < median) {
                                (weight - median) / (weight - 4.8f)
                            } else {
                                (weight - median) / (weight - 5.7f)
                            }
                        }

                        58.0f -> {
                            val median = 5.4f
                            if (weight < median) {
                                (weight - median) / (weight - 4.9f)
                            } else {
                                (weight - median) / (weight - 5.9f)
                            }
                        }

                        58.5f -> {
                            val median = 5.5f
                            if (weight < median) {
                                (weight - median) / (weight - 5.0f)
                            } else {
                                (weight - median) / (weight - 6.0f)
                            }
                        }

                        59.0f -> {
                            val median = 5.6f
                            if (weight < median) {
                                (weight - median) / (weight - 5.1f)
                            } else {
                                (weight - median) / (weight - 6.2f)
                            }
                        }

                        59.5f -> {
                            val median = 5.7f
                            if (weight < median) {
                                (weight - median) / (weight - 5.3f)
                            } else {
                                (weight - median) / (weight - 6.3f)
                            }
                        }

                        60.0f -> {
                            val median = 5.9f
                            if (weight < median) {
                                (weight - median) / (weight - 5.4f)
                            } else {
                                (weight - median) / (weight - 6.4f)
                            }
                        }

                        60.5f -> {
                            val median = 6.0f
                            if (weight < median) {
                                (weight - median) / (weight - 5.5f)
                            } else {
                                (weight - median) / (weight - 6.6f)
                            }
                        }

                        61.0f -> {
                            val median = 6.1f
                            if (weight < median) {
                                (weight - median) / (weight - 5.6f)
                            } else {
                                (weight - median) / (weight - 6.7f)
                            }
                        }

                        61.5f -> {
                            val median = 6.3f
                            if (weight < median) {
                                (weight - median) / (weight - 5.7f)
                            } else {
                                (weight - median) / (weight - 6.9f)
                            }
                        }

                        62.0f -> {
                            val median = 6.4f
                            if (weight < median) {
                                (weight - median) / (weight - 5.8f)
                            } else {
                                (weight - median) / (weight - 7.0f)
                            }
                        }

                        62.5f -> {
                            val median = 6.5f
                            if (weight < median) {
                                (weight - median) / (weight - 5.9f)
                            } else {
                                (weight - median) / (weight - 7.1f)
                            }
                        }

                        63.0f -> {
                            val median = 6.6f
                            if (weight < median) {
                                (weight - median) / (weight - 6.0f)
                            } else {
                                (weight - median) / (weight - 7.3f)
                            }
                        }

                        63.5f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (weight - 6.2f)
                            } else {
                                (weight - median) / (weight - 7.4f)
                            }
                        }

                        64.0f -> {
                            val median = 6.9f
                            if (weight < median) {
                                (weight - median) / (weight - 6.3f)
                            } else {
                                (weight - median) / (weight - 7.5f)
                            }
                        }

                        64.5f -> {
                            val median = 7.0f
                            if (weight < median) {
                                (weight - median) / (weight - 6.4f)
                            } else {
                                (weight - median) / (weight - 7.6f)
                            }
                        }

                        65.0f -> {
                            val median = 7.1f
                            if (weight < median) {
                                (weight - median) / (weight - 6.5f)
                            } else {
                                (weight - median) / (weight - 7.8f)
                            }
                        }

                        65.5f -> {
                            val median = 7.2f
                            if (weight < median) {
                                (weight - median) / (weight - 6.6f)
                            } else {
                                (weight - median) / (weight - 7.9f)
                            }
                        }

                        66.0f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (weight - 6.7f)
                            } else {
                                (weight - median) / (weight - 8.0f)
                            }
                        }

                        66.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (weight - 6.8f)
                            } else {
                                (weight - median) / (weight - 8.1f)
                            }
                        }

                        67.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (weight - 6.9f)
                            } else {
                                (weight - median) / (weight - 8.3f)
                            }
                        }

                        67.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (weight - 7.0f)
                            } else {
                                (weight - median) / (weight - 8.4f)
                            }
                        }

                        68.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (weight - 7.1f)
                            } else {
                                (weight - median) / (weight - 8.5f)
                            }
                        }

                        68.5f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (weight - 7.2f)
                            } else {
                                (weight - median) / (weight - 8.6f)
                            }
                        }

                        69.0f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (weight - 7.3f)
                            } else {
                                (weight - median) / (weight - 8.7f)
                            }
                        }

                        69.5f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (weight - 7.4f)
                            } else {
                                (weight - median) / (weight - 8.8f)
                            }
                        }

                        70.0f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (weight - 7.5f)
                            } else {
                                (weight - median) / (weight - 9.0f)
                            }
                        }

                        70.5f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (weight - 7.6f)
                            } else {
                                (weight - median) / (weight - 9.1f)
                            }
                        }

                        71.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (weight - 7.7f)
                            } else {
                                (weight - median) / (weight - 9.2f)
                            }
                        }

                        71.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (weight - 7.7f)
                            } else {
                                (weight - median) / (weight - 9.3f)
                            }
                        }

                        72.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (weight - 7.8f)
                            } else {
                                (weight - median) / (weight - 9.4f)
                            }
                        }

                        72.5f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (weight - 7.9f)
                            } else {
                                (weight - median) / (weight - 9.5f)
                            }
                        }

                        73.0f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (weight - 8.0f)
                            } else {
                                (weight - median) / (weight - 9.6f)
                            }
                        }

                        73.5f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (weight - 8.1f)
                            } else {
                                (weight - median) / (weight - 9.7f)
                            }
                        }

                        74.0f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (weight - 8.2f)
                            } else {
                                (weight - median) / (weight - 9.8f)
                            }
                        }

                        74.5f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (weight - 8.3f)
                            } else {
                                (weight - median) / (weight - 9.9f)
                            }
                        }

                        75.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (weight - 8.4f)
                            } else {
                                (weight - median) / (weight - 10.0f)
                            }
                        }

                        75.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (weight - 8.5f)
                            } else {
                                (weight - median) / (weight - 10.1f)
                            }
                        }

                        76.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (weight - 8.5f)
                            } else {
                                (weight - median) / (weight - 10.2f)
                            }
                        }

                        76.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (weight - 8.6f)
                            } else {
                                (weight - median) / (weight - 10.3f)
                            }
                        }

                        77.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (weight - 8.7f)
                            } else {
                                (weight - median) / (weight - 10.4f)
                            }
                        }

                        77.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (weight - 8.8f)
                            } else {
                                (weight - median) / (weight - 10.5f)
                            }
                        }

                        78.0f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (weight - 8.9f)
                            } else {
                                (weight - median) / (weight - 10.6f)
                            }
                        }

                        78.5f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (weight - 9.0f)
                            } else {
                                (weight - median) / (weight - 10.7f)
                            }
                        }

                        79.0f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (weight - 9.1f)
                            } else {
                                (weight - median) / (weight - 10.8f)
                            }
                        }

                        79.5f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (weight - 9.1f)
                            } else {
                                (weight - median) / (weight - 10.9f)
                            }
                        }

                        80.0f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (weight - 9.2f)
                            } else {
                                (weight - median) / (weight - 11.0f)
                            }
                        }

                        80.5f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (weight - 9.3f)
                            } else {
                                (weight - median) / (weight - 11.2f)
                            }
                        }

                        81.0f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (weight - 9.4f)
                            } else {
                                (weight - median) / (weight - 11.3f)
                            }
                        }

                        81.5f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (weight - 9.5f)
                            } else {
                                (weight - median) / (weight - 11.4f)
                            }
                        }

                        82.0f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (weight - 9.6f)
                            } else {
                                (weight - median) / (weight - 11.5f)
                            }
                        }

                        82.5f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (weight - 9.7f)
                            } else {
                                (weight - median) / (weight - 11.6f)
                            }
                        }

                        83.0f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (weight - 9.8f)
                            } else {
                                (weight - median) / (weight - 11.8f)
                            }
                        }

                        83.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (weight - 9.9f)
                            } else {
                                (weight - median) / (weight - 11.9f)
                            }
                        }

                        84.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (weight - 10.1f)
                            } else {
                                (weight - median) / (weight - 12.0f)
                            }
                        }

                        84.5f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (weight - 10.2f)
                            } else {
                                (weight - median) / (weight - 12.1f)
                            }
                        }

                        85.0f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (weight - 10.3f)
                            } else {
                                (weight - median) / (weight - 12.3f)
                            }
                        }

                        85.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (weight - 10.4f)
                            } else {
                                (weight - median) / (weight - 12.4f)
                            }
                        }

                        86.0f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (weight - 10.5f)
                            } else {
                                (weight - median) / (weight - 12.6f)
                            }
                        }

                        86.5f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (weight - 10.6f)
                            } else {
                                (weight - median) / (weight - 12.7f)
                            }
                        }

                        87.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (weight - 10.7f)
                            } else {
                                (weight - median) / (weight - 12.8f)
                            }
                        }

                        87.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (weight - 10.9f)
                            } else {
                                (weight - median) / (weight - 13.0f)
                            }
                        }

                        88.0f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (weight - 11.0f)
                            } else {
                                (weight - median) / (weight - 13.1f)
                            }
                        }

                        88.5f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (weight - 11.1f)
                            } else {
                                (weight - median) / (weight - 13.2f)
                            }
                        }

                        89.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (weight - 11.2f)
                            } else {
                                (weight - median) / (weight - 13.4f)
                            }
                        }

                        89.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (weight - 11.3f)
                            } else {
                                (weight - median) / (weight - 13.5f)
                            }
                        }

                        90.0f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (weight - 11.4f)
                            } else {
                                (weight - median) / (weight - 13.7f)
                            }
                        }

                        90.5f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (weight - 11.5f)
                            } else {
                                (weight - median) / (weight - 13.8f)
                            }
                        }

                        91.0f -> {
                            val median = 12.7f
                            if (weight < median) {
                                (weight - median) / (weight - 11.7f)
                            } else {
                                (weight - median) / (weight - 13.9f)
                            }
                        }

                        91.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (weight - 11.8f)
                            } else {
                                (weight - median) / (weight - 14.1f)
                            }
                        }

                        92.0f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (weight - 11.9f)
                            } else {
                                (weight - median) / (weight - 14.2f)
                            }
                        }

                        92.5f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (weight - 12.0f)
                            } else {
                                (weight - median) / (weight - 14.3f)
                            }
                        }

                        93.0f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (weight - 12.1f)
                            } else {
                                (weight - median) / (weight - 14.5f)
                            }
                        }

                        93.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (weight - 12.2f)
                            } else {
                                (weight - median) / (weight - 14.6f)
                            }
                        }

                        94.0f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (weight - 12.3f)
                            } else {
                                (weight - median) / (weight - 14.7f)
                            }
                        }

                        94.5f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (weight - 12.4f)
                            } else {
                                (weight - median) / (weight - 14.9f)
                            }
                        }

                        95.0f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (weight - 12.6f)
                            } else {
                                (weight - median) / (weight - 15.0f)
                            }
                        }

                        95.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (weight - 12.7f)
                            } else {
                                (weight - median) / (weight - 15.2f)
                            }
                        }

                        96.0f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (weight - 12.8f)
                            } else {
                                (weight - median) / (weight - 15.3f)
                            }
                        }

                        96.5f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (weight - 12.9f)
                            } else {
                                (weight - median) / (weight - 15.4f)
                            }
                        }

                        97.0f -> {
                            val median = 14.2f
                            if (weight < median) {
                                (weight - median) / (weight - 13.0f)
                            } else {
                                (weight - median) / (weight - 15.6f)
                            }
                        }

                        97.5f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (weight - 13.1f)
                            } else {
                                (weight - median) / (weight - 15.7f)
                            }
                        }

                        98.0f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (weight - 13.2f)
                            } else {
                                (weight - median) / (weight - 15.9f)
                            }
                        }

                        98.5f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (weight - 13.4f)
                            } else {
                                (weight - median) / (weight - 16.0f)
                            }
                        }

                        99.0f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (weight - 13.5f)
                            } else {
                                (weight - median) / (weight - 16.2f)
                            }
                        }

                        99.5f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (weight - 13.6f)
                            } else {
                                (weight - median) / (weight - 16.3f)
                            }
                        }

                        100.0f -> {
                            val median = 15.0f
                            if (weight < median) {
                                (weight - median) / (weight - 13.7f)
                            } else {
                                (weight - median) / (weight - 16.5f)
                            }
                        }

                        100.5f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (weight - 13.9f)
                            } else {
                                (weight - median) / (weight - 16.6f)
                            }
                        }

                        101.0f -> {
                            val median = 15.3f
                            if (weight < median) {
                                (weight - median) / (weight - 14.0f)
                            } else {
                                (weight - median) / (weight - 16.8f)
                            }
                        }

                        101.5f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (weight - 14.1f)
                            } else {
                                (weight - median) / (weight - 16.9f)
                            }
                        }

                        102.0f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (weight - 14.3f)
                            } else {
                                (weight - median) / (weight - 17.1f)
                            }
                        }

                        102.5f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (weight - 14.4f)
                            } else {
                                (weight - median) / (weight - 17.3f)
                            }
                        }

                        103.0f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (weight - 14.5f)
                            } else {
                                (weight - median) / (weight - 17.5f)
                            }
                        }

                        103.5f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (weight - 14.7f)
                            } else {
                                (weight - median) / (weight - 17.6f)
                            }
                        }

                        104.0f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (weight - 14.8f)
                            } else {
                                (weight - median) / (weight - 17.8f)
                            }
                        }

                        104.5f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (weight - 15.0f)
                            } else {
                                (weight - median) / (weight - 18.0f)
                            }
                        }

                        105.0f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (weight - 15.1f)
                            } else {
                                (weight - median) / (weight - 18.2f)
                            }
                        }

                        105.5f -> {
                            val median = 16.7f
                            if (weight < median) {
                                (weight - median) / (weight - 15.3f)
                            } else {
                                (weight - median) / (weight - 18.4f)
                            }
                        }

                        106.0f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (weight - 15.4f)
                            } else {
                                (weight - median) / (weight - 18.5f)
                            }
                        }

                        106.5f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (weight - 15.6f)
                            } else {
                                (weight - median) / (weight - 18.7f)
                            }
                        }

                        107.0f -> {
                            val median = 17.2f
                            if (weight < median) {
                                (weight - median) / (weight - 15.7f)
                            } else {
                                (weight - median) / (weight - 18.9f)
                            }
                        }

                        107.5f -> {
                            val median = 17.4f
                            if (weight < median) {
                                (weight - median) / (weight - 15.9f)
                            } else {
                                (weight - median) / (weight - 19.1f)
                            }
                        }

                        108.0f -> {
                            val median = 17.6f
                            if (weight < median) {
                                (weight - median) / (weight - 16.0f)
                            } else {
                                (weight - median) / (weight - 19.3f)
                            }
                        }

                        108.5f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (weight - 16.2f)
                            } else {
                                (weight - median) / (weight - 19.5f)
                            }
                        }

                        109.0f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (weight - 16.4f)
                            } else {
                                (weight - median) / (weight - 19.7f)
                            }
                        }

                        109.5f -> {
                            val median = 18.1f
                            if (weight < median) {
                                (weight - median) / (weight - 16.5f)
                            } else {
                                (weight - median) / (weight - 20.0f)
                            }
                        }

                        110.0f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (weight - 16.7f)
                            } else {
                                (weight - median) / (weight - 20.2f)
                            }
                        }

                        else -> {
                            0f
                        }
                    }
                }

                in 25..60 -> {
                    when (height) {
                        65.0f -> {
                            val median = 7.2f
                            if (weight < median) {
                                (weight - median) / (weight - 6.6f)
                            } else {
                                (weight - median) / (weight - 7.9f)
                            }
                        }

                        65.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (weight - 6.7f)
                            } else {
                                (weight - median) / (weight - 8.1f)
                            }
                        }

                        66.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (weight - 6.8f)
                            } else {
                                (weight - median) / (weight - 8.2f)
                            }
                        }

                        66.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (weight - 6.9f)
                            } else {
                                (weight - median) / (weight - 8.3f)
                            }
                        }

                        67.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (weight - 7.0f)
                            } else {
                                (weight - median) / (weight - 8.4f)
                            }
                        }

                        67.5f -> {
                            val median = 7.8f
                            if (weight < median) {
                                (weight - median) / (weight - 7.1f)
                            } else {
                                (weight - median) / (weight - 8.5f)
                            }
                        }

                        68.0f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (weight - 7.2f)
                            } else {
                                (weight - median) / (weight - 8.7f)
                            }
                        }

                        68.5f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (weight - 7.3f)
                            } else {
                                (weight - median) / (weight - 8.8f)
                            }
                        }

                        69.0f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (weight - 7.4f)
                            } else {
                                (weight - median) / (weight - 8.9f)
                            }
                        }

                        69.5f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (weight - 7.5f)
                            } else {
                                (weight - median) / (weight - 9.0f)
                            }
                        }

                        70.0f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (weight - 7.6f)
                            } else {
                                (weight - median) / (weight - 9.1f)
                            }
                        }

                        70.5f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (weight - 7.7f)
                            } else {
                                (weight - median) / (weight - 9.2f)
                            }
                        }

                        71.0f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (weight - 7.8f)
                            } else {
                                (weight - median) / (weight - 9.3f)
                            }
                        }

                        71.5f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (weight - 7.9f)
                            } else {
                                (weight - median) / (weight - 9.4f)
                            }
                        }

                        72.0f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (weight - 8.0f)
                            } else {
                                (weight - median) / (weight - 9.5f)
                            }
                        }

                        72.5f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (weight - 8.1f)
                            } else {
                                (weight - median) / (weight - 9.7f)
                            }
                        }

                        73.0f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (weight - 8.1f)
                            } else {
                                (weight - median) / (weight - 9.8f)
                            }
                        }

                        73.5f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (weight - 8.2f)
                            } else {
                                (weight - median) / (weight - 9.9f)
                            }
                        }

                        74.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (weight - 8.3f)
                            } else {
                                (weight - median) / (weight - 10.0f)
                            }
                        }

                        74.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (weight - 8.4f)
                            } else {
                                (weight - median) / (weight - 10.1f)
                            }
                        }

                        75.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (weight - 8.5f)
                            } else {
                                (weight - median) / (weight - 10.2f)
                            }
                        }

                        75.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (weight - 8.6f)
                            } else {
                                (weight - median) / (weight - 10.3f)
                            }
                        }

                        76.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (weight - 8.7f)
                            } else {
                                (weight - median) / (weight - 10.4f)
                            }
                        }

                        76.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (weight - 8.7f)
                            } else {
                                (weight - median) / (weight - 10.5f)
                            }
                        }

                        77.0f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (weight - 8.8f)
                            } else {
                                (weight - median) / (weight - 10.6f)
                            }
                        }

                        77.5f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (weight - 8.9f)
                            } else {
                                (weight - median) / (weight - 10.7f)
                            }
                        }

                        78.0f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (weight - 9.0f)
                            } else {
                                (weight - median) / (weight - 10.8f)
                            }
                        }

                        78.5f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (weight - 9.1f)
                            } else {
                                (weight - median) / (weight - 10.9f)
                            }
                        }

                        79.0f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (weight - 9.2f)
                            } else {
                                (weight - median) / (weight - 11.0f)
                            }
                        }

                        79.5f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (weight - 9.3f)
                            } else {
                                (weight - median) / (weight - 11.1f)
                            }
                        }

                        80.0f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (weight - 9.4f)
                            } else {
                                (weight - median) / (weight - 11.2f)
                            }
                        }

                        80.5f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (weight - 9.5f)
                            } else {
                                (weight - median) / (weight - 11.3f)
                            }
                        }

                        81.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (weight - 9.6f)
                            } else {
                                (weight - median) / (weight - 11.4f)
                            }
                        }

                        81.5f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (weight - 9.7f)
                            } else {
                                (weight - median) / (weight - 11.6f)
                            }
                        }

                        82.0f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (weight - 9.8f)
                            } else {
                                (weight - median) / (weight - 11.7f)
                            }
                        }

                        82.5f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (weight - 9.9f)
                            } else {
                                (weight - median) / (weight - 11.8f)
                            }
                        }

                        83.0f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (weight - 10.0f)
                            } else {
                                (weight - median) / (weight - 11.9f)
                            }
                        }

                        83.5f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (weight - 10.1f)
                            } else {
                                (weight - median) / (weight - 12.1f)
                            }
                        }

                        84.0f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (weight - 10.2f)
                            } else {
                                (weight - median) / (weight - 12.2f)
                            }
                        }

                        84.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (weight - 10.3f)
                            } else {
                                (weight - median) / (weight - 12.3f)
                            }
                        }

                        85.0f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (weight - 10.4f)
                            } else {
                                (weight - median) / (weight - 12.5f)
                            }
                        }

                        85.5f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (weight - 10.6f)
                            } else {
                                (weight - median) / (weight - 12.6f)
                            }
                        }

                        86.0f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (weight - 10.7f)
                            } else {
                                (weight - median) / (weight - 12.7f)
                            }
                        }

                        86.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (weight - 10.8f)
                            } else {
                                (weight - median) / (weight - 12.9f)
                            }
                        }

                        87.0f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (weight - 10.9f)
                            } else {
                                (weight - median) / (weight - 13.0f)
                            }
                        }

                        87.5f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (weight - 11.0f)
                            } else {
                                (weight - median) / (weight - 13.2f)
                            }
                        }

                        88.0f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (weight - 11.1f)
                            } else {
                                (weight - median) / (weight - 13.3f)
                            }
                        }

                        88.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (weight - 11.2f)
                            } else {
                                (weight - median) / (weight - 13.4f)
                            }
                        }

                        89.0f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (weight - 11.4f)
                            } else {
                                (weight - median) / (weight - 13.6f)
                            }
                        }

                        89.5f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (weight - 11.5f)
                            } else {
                                (weight - median) / (weight - 13.7f)
                            }
                        }

                        90.0f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (weight - 11.6f)
                            } else {
                                (weight - median) / (weight - 13.8f)
                            }
                        }

                        90.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (weight - 11.7f)
                            } else {
                                (weight - median) / (weight - 14.0f)
                            }
                        }

                        91.0f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (weight - 11.8f)
                            } else {
                                (weight - median) / (weight - 14.1f)
                            }
                        }

                        91.5f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (weight - 11.9f)
                            } else {
                                (weight - median) / (weight - 14.3f)
                            }
                        }

                        92.0f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (weight - 12.0f)
                            } else {
                                (weight - median) / (weight - 14.4f)
                            }
                        }

                        92.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (weight - 12.1f)
                            } else {
                                (weight - median) / (weight - 14.5f)
                            }
                        }

                        93.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (weight - 12.3f)
                            } else {
                                (weight - median) / (weight - 14.7f)
                            }
                        }

                        93.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (weight - 12.4f)
                            } else {
                                (weight - median) / (weight - 14.8f)
                            }
                        }

                        94.0f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (weight - 12.5f)
                            } else {
                                (weight - median) / (weight - 14.9f)
                            }
                        }

                        94.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (weight - 12.6f)
                            } else {
                                (weight - median) / (weight - 15.1f)
                            }
                        }

                        95.0f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (weight - 12.7f)
                            } else {
                                (weight - median) / (weight - 15.2f)
                            }
                        }

                        95.5f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (weight - 12.8f)
                            } else {
                                (weight - median) / (weight - 15.4f)
                            }
                        }

                        96.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (weight - 12.9f)
                            } else {
                                (weight - median) / (weight - 15.5f)
                            }
                        }

                        96.5f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (weight - 13.1f)
                            } else {
                                (weight - median) / (weight - 15.6f)
                            }
                        }

                        97.0f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (weight - 13.2f)
                            } else {
                                (weight - median) / (weight - 15.8f)
                            }
                        }

                        97.5f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (weight - 13.3f)
                            } else {
                                (weight - median) / (weight - 15.9f)
                            }
                        }

                        98.0f -> {
                            val median = 14.7f
                            if (weight < median) {
                                (weight - median) / (weight - 13.4f)
                            } else {
                                (weight - median) / (weight - 16.1f)
                            }
                        }

                        98.5f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (weight - 13.5f)
                            } else {
                                (weight - median) / (weight - 16.2f)
                            }
                        }

                        99.0f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (weight - 13.7f)
                            } else {
                                (weight - median) / (weight - 16.4f)
                            }
                        }

                        99.5f -> {
                            val median = 15.1f
                            if (weight < median) {
                                (weight - median) / (weight - 13.8f)
                            } else {
                                (weight - median) / (weight - 16.5f)
                            }
                        }

                        100.0f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (weight - 13.9f)
                            } else {
                                (weight - median) / (weight - 16.7f)
                            }
                        }

                        100.5f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (weight - 14.1f)
                            } else {
                                (weight - median) / (weight - 16.9f)
                            }
                        }

                        101.0f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (weight - 14.2f)
                            } else {
                                (weight - median) / (weight - 17.0f)
                            }
                        }

                        101.5f -> {
                            val median = 15.7f
                            if (weight < median) {
                                (weight - median) / (weight - 14.3f)
                            } else {
                                (weight - median) / (weight - 17.2f)
                            }
                        }

                        102.0f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (weight - 14.5f)
                            } else {
                                (weight - median) / (weight - 17.4f)
                            }
                        }

                        102.5f -> {
                            val median = 16.0f
                            if (weight < median) {
                                (weight - median) / (weight - 14.6f)
                            } else {
                                (weight - median) / (weight - 17.5f)
                            }
                        }

                        103.0f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (weight - 14.7f)
                            } else {
                                (weight - median) / (weight - 17.7f)
                            }
                        }

                        103.5f -> {
                            val median = 16.3f
                            if (weight < median) {
                                (weight - median) / (weight - 14.9f)
                            } else {
                                (weight - median) / (weight - 17.9f)
                            }
                        }

                        104.0f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (weight - 15.0f)
                            } else {
                                (weight - median) / (weight - 18.1f)
                            }
                        }

                        104.5f -> {
                            val median = 16.6f
                            if (weight < median) {
                                (weight - median) / (weight - 15.2f)
                            } else {
                                (weight - median) / (weight - 18.2f)
                            }
                        }

                        105.0f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (weight - 15.3f)
                            } else {
                                (weight - median) / (weight - 18.4f)
                            }
                        }

                        105.5f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (weight - 15.5f)
                            } else {
                                (weight - median) / (weight - 18.6f)
                            }
                        }

                        106.0f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (weight - 15.6f)
                            } else {
                                (weight - median) / (weight - 18.8f)
                            }
                        }

                        106.5f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (weight - 15.8f)
                            } else {
                                (weight - median) / (weight - 19.0f)
                            }
                        }

                        107.0f -> {
                            val median = 17.5f
                            if (weight < median) {
                                (weight - median) / (weight - 15.9f)
                            } else {
                                (weight - median) / (weight - 19.2f)
                            }
                        }

                        107.5f -> {
                            val median = 17.7f
                            if (weight < median) {
                                (weight - median) / (weight - 16.1f)
                            } else {
                                (weight - median) / (weight - 19.4f)
                            }
                        }

                        108.0f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (weight - 16.3f)
                            } else {
                                (weight - median) / (weight - 19.6f)
                            }
                        }

                        108.5f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (weight - 16.4f)
                            } else {
                                (weight - median) / (weight - 19.8f)
                            }
                        }

                        109.0f -> {
                            val median = 18.2f
                            if (weight < median) {
                                (weight - median) / (weight - 16.6f)
                            } else {
                                (weight - median) / (weight - 20.0f)
                            }
                        }

                        109.5f -> {
                            val median = 18.4f
                            if (weight < median) {
                                (weight - median) / (weight - 16.8f)
                            } else {
                                (weight - median) / (weight - 20.3f)
                            }
                        }

                        110.0f -> {
                            val median = 18.6f
                            if (weight < median) {
                                (weight - median) / (weight - 17.0f)
                            } else {
                                (weight - median) / (weight - 20.5f)
                            }
                        }

                        110.5f -> {
                            val median = 18.8f
                            if (weight < median) {
                                (weight - median) / (weight - 17.1f)
                            } else {
                                (weight - median) / (weight - 20.7f)
                            }
                        }

                        111.0f -> {
                            val median = 19.0f
                            if (weight < median) {
                                (weight - median) / (weight - 17.3f)
                            } else {
                                (weight - median) / (weight - 20.9f)
                            }
                        }

                        111.5f -> {
                            val median = 19.2f
                            if (weight < median) {
                                (weight - median) / (weight - 17.5f)
                            } else {
                                (weight - median) / (weight - 21.2f)
                            }
                        }

                        112.0f -> {
                            val median = 19.4f
                            if (weight < median) {
                                (weight - median) / (weight - 17.7f)
                            } else {
                                (weight - median) / (weight - 21.4f)
                            }
                        }

                        112.5f -> {
                            val median = 19.6f
                            if (weight < median) {
                                (weight - median) / (weight - 17.9f)
                            } else {
                                (weight - median) / (weight - 21.6f)
                            }
                        }

                        113.0f -> {
                            val median = 19.8f
                            if (weight < median) {
                                (weight - median) / (weight - 18.0f)
                            } else {
                                (weight - median) / (weight - 21.8f)
                            }
                        }

                        113.5f -> {
                            val median = 20.0f
                            if (weight < median) {
                                (weight - median) / (weight - 18.2f)
                            } else {
                                (weight - median) / (weight - 22.1f)
                            }
                        }

                        114.0f -> {
                            val median = 20.2f
                            if (weight < median) {
                                (weight - median) / (weight - 18.4f)
                            } else {
                                (weight - median) / (weight - 22.3f)
                            }
                        }

                        114.5f -> {
                            val median = 20.5f
                            if (weight < median) {
                                (weight - median) / (weight - 18.6f)
                            } else {
                                (weight - median) / (weight - 22.6f)
                            }
                        }

                        115.0f -> {
                            val median = 20.7f
                            if (weight < median) {
                                (weight - median) / (weight - 18.8f)
                            } else {
                                (weight - median) / (weight - 22.8f)
                            }
                        }

                        115.5f -> {
                            val median = 20.9f
                            if (weight < median) {
                                (weight - median) / (weight - 19.0f)
                            } else {
                                (weight - median) / (weight - 23.0f)
                            }
                        }

                        116.0f -> {
                            val median = 21.1f
                            if (weight < median) {
                                (weight - median) / (weight - 19.2f)
                            } else {
                                (weight - median) / (weight - 23.3f)
                            }
                        }

                        116.5f -> {
                            val median = 21.3f
                            if (weight < median) {
                                (weight - median) / (weight - 19.4f)
                            } else {
                                (weight - median) / (weight - 23.5f)
                            }
                        }

                        117.0f -> {
                            val median = 21.5f
                            if (weight < median) {
                                (weight - median) / (weight - 19.6f)
                            } else {
                                (weight - median) / (weight - 23.8f)
                            }
                        }

                        117.5f -> {
                            val median = 21.7f
                            if (weight < median) {
                                (weight - median) / (weight - 19.8f)
                            } else {
                                (weight - median) / (weight - 24.0f)
                            }
                        }

                        118.0f -> {
                            val median = 22.0f
                            if (weight < median) {
                                (weight - median) / (weight - 19.9f)
                            } else {
                                (weight - median) / (weight - 24.2f)
                            }
                        }

                        118.5f -> {
                            val median = 22.2f
                            if (weight < median) {
                                (weight - median) / (weight - 20.1f)
                            } else {
                                (weight - median) / (weight - 24.5f)
                            }
                        }

                        119.0f -> {
                            val median = 22.4f
                            if (weight < median) {
                                (weight - median) / (weight - 20.3f)
                            } else {
                                (weight - median) / (weight - 24.7f)
                            }
                        }

                        119.5f -> {
                            val median = 22.6f
                            if (weight < median) {
                                (weight - median) / (weight - 20.5f)
                            } else {
                                (weight - median) / (weight - 25.0f)
                            }
                        }

                        120.0f -> {
                            val median = 22.8f
                            if (weight < median) {
                                (weight - median) / (weight - 20.7f)
                            } else {
                                (weight - median) / (weight - 25.2f)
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

        else -> {
            0f
        }
    }
}