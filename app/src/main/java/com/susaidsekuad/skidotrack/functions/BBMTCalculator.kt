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
                        in 0f..45.0f -> {
                            val median = 2.4f
                            if (weight < median) {
                                (weight - median) / (2.2f - weight)
                            } else {
                                (weight - median) / (2.7f - weight)
                            }
                        }

                        in 45.1f..45.5f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (2.3f - weight)
                            } else {
                                (weight - median) / (2.8f - weight)
                            }
                        }

                        in 45.6f..46.0f -> {
                            val median = 2.6f
                            if (weight < median) {
                                (weight - median) / (2.4f - weight)
                            } else {
                                (weight - median) / (2.9f - weight)
                            }
                        }

                        in 46.0f..46.5f -> {
                            val median = 2.7f
                            if (weight < median) {
                                (weight - median) / (2.5f - weight)
                            } else {
                                (weight - median) / (3.0f - weight)
                            }
                        }

                        in 46.6f..47.0f -> {
                            val median = 2.8f
                            if (weight < median) {
                                (weight - median) / (2.5f - weight)
                            } else {
                                (weight - median) / (3.0f - weight)
                            }
                        }

                        in 47.1f..47.5f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (2.6f - weight)
                            } else {
                                (weight - median) / (3.1f - weight)
                            }
                        }

                        in 47.6f..48.0f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (2.7f - weight)
                            } else {
                                (weight - median) / (3.2f - weight)
                            }
                        }

                        in 48.1f..48.5f -> {
                            val median = 3.0f
                            if (weight < median) {
                                (weight - median) / (2.8f - weight)
                            } else {
                                (weight - median) / (3.3f - weight)
                            }
                        }

                        in 48.6f..49.0f -> {
                            val median = 3.1f
                            if (weight < median) {
                                (weight - median) / (2.9f - weight)
                            } else {
                                (weight - median) / (3.4f - weight)
                            }
                        }

                        in 49.1f..49.5f -> {
                            val median = 3.2f
                            if (weight < median) {
                                (weight - median) / (3.0f - weight)
                            } else {
                                (weight - median) / (3.5f - weight)
                            }
                        }

                        in 49.6f..50.0f -> {
                            val median = 3.3f
                            if (weight < median) {
                                (weight - median) / (3.0f - weight)
                            } else {
                                (weight - median) / (3.6f - weight)
                            }
                        }

                        in 50.1f..50.5f -> {
                            val median = 3.4f
                            if (weight < median) {
                                (weight - median) / (3.1f - weight)
                            } else {
                                (weight - median) / (3.8f - weight)
                            }
                        }

                        in 50.6f..51.0f -> {
                            val median = 3.5f
                            if (weight < median) {
                                (weight - median) / (3.2f - weight)
                            } else {
                                (weight - median) / (3.9f - weight)
                            }
                        }

                        in 51.1f..51.5f -> {
                            val median = 3.6f
                            if (weight < median) {
                                (weight - median) / (3.3f - weight)
                            } else {
                                (weight - median) / (4.0f - weight)
                            }
                        }

                        in 51.6f..52.0f -> {
                            val median = 3.8f
                            if (weight < median) {
                                (weight - median) / (3.5f - weight)
                            } else {
                                (weight - median) / (4.1f - weight)
                            }
                        }

                        in 52.1f..52.5f -> {
                            val median = 3.9f
                            if (weight < median) {
                                (weight - median) / (3.6f - weight)
                            } else {
                                (weight - median) / (4.2f - weight)
                            }
                        }

                        in 52.6f..53.0f -> {
                            val median = 4.0f
                            if (weight < median) {
                                (weight - median) / (3.7f - weight)
                            } else {
                                (weight - median) / (4.4f - weight)
                            }
                        }

                        in 53.1f..53.5f -> {
                            val median = 4.1f
                            if (weight < median) {
                                (weight - median) / (3.8f - weight)
                            } else {
                                (weight - median) / (4.5f - weight)
                            }
                        }

                        in 53.6f..54.0f -> {
                            val median = 4.3f
                            if (weight < median) {
                                (weight - median) / (3.9f - weight)
                            } else {
                                (weight - median) / (4.7f - weight)
                            }
                        }

                        in 54.1f..54.5f -> {
                            val median = 4.4f
                            if (weight < median) {
                                (weight - median) / (4.0f - weight)
                            } else {
                                (weight - median) / (4.8f - weight)
                            }
                        }

                        in 53.6f..55.0f -> {
                            val median = 4.5f
                            if (weight < median) {
                                (weight - median) / (4.2f - weight)
                            } else {
                                (weight - median) / (5.0f - weight)
                            }
                        }

                        in 55.1f..55.5f -> {
                            val median = 4.7f
                            if (weight < median) {
                                (weight - median) / (4.3f - weight)
                            } else {
                                (weight - median) / (5.1f - weight)
                            }
                        }

                        in 55.6f..56.0f -> {
                            val median = 4.8f
                            if (weight < median) {
                                (weight - median) / (4.4f - weight)
                            } else {
                                (weight - median) / (5.3f - weight)
                            }
                        }

                        in 56.1f..56.5f -> {
                            val median = 5.0f
                            if (weight < median) {
                                (weight - median) / (4.6f - weight)
                            } else {
                                (weight - median) / (5.4f - weight)
                            }
                        }

                        in 56.6f..57.0f -> {
                            val median = 5.1f
                            if (weight < median) {
                                (weight - median) / (4.7f - weight)
                            } else {
                                (weight - median) / (5.6f - weight)
                            }
                        }

                        in 57.1f..57.5f -> {
                            val median = 5.3f
                            if (weight < median) {
                                (weight - median) / (4.9f - weight)
                            } else {
                                (weight - median) / (5.7f - weight)
                            }
                        }

                        in 57.6f..58.0f -> {
                            val median = 5.4f
                            if (weight < median) {
                                (weight - median) / (5.0f - weight)
                            } else {
                                (weight - median) / (5.9f - weight)
                            }
                        }

                        in 58.1f..58.5f -> {
                            val median = 5.6f
                            if (weight < median) {
                                (weight - median) / (5.1f - weight)
                            } else {
                                (weight - median) / (6.1f - weight)
                            }
                        }

                        in 58.6f..59.0f -> {
                            val median = 5.7f
                            if (weight < median) {
                                (weight - median) / (5.3f - weight)
                            } else {
                                (weight - median) / (6.2f - weight)
                            }
                        }

                        in 59.1f..59.5f -> {
                            val median = 5.9f
                            if (weight < median) {
                                (weight - median) / (5.4f - weight)
                            } else {
                                (weight - median) / (6.4f - weight)
                            }
                        }

                        in 59.6f..60.0f -> {
                            val median = 6.0f
                            if (weight < median) {
                                (weight - median) / (5.5f - weight)
                            } else {
                                (weight - median) / (6.5f - weight)
                            }
                        }

                        in 60.1f..60.5f -> {
                            val median = 6.1f
                            if (weight < median) {
                                (weight - median) / (5.6f - weight)
                            } else {
                                (weight - median) / (6.7f - weight)
                            }
                        }

                        in 60.6f..61.0f -> {
                            val median = 6.3f
                            if (weight < median) {
                                (weight - median) / (5.8f - weight)
                            } else {
                                (weight - median) / (6.8f - weight)
                            }
                        }

                        in 61.1f..61.5f -> {
                            val median = 6.4f
                            if (weight < median) {
                                (weight - median) / (5.9f - weight)
                            } else {
                                (weight - median) / (7.0f - weight)
                            }
                        }

                        in 61.6f..62.0f -> {
                            val median = 6.5f
                            if (weight < median) {
                                (weight - median) / (6.0f - weight)
                            } else {
                                (weight - median) / (7.1f - weight)
                            }
                        }

                        in 62.1f..62.5f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (6.1f - weight)
                            } else {
                                (weight - median) / (7.2f - weight)
                            }
                        }

                        in 62.6f..63.0f -> {
                            val median = 6.8f
                            if (weight < median) {
                                (weight - median) / (6.2f - weight)
                            } else {
                                (weight - median) / (7.4f - weight)
                            }
                        }

                        in 63.1f..63.5f -> {
                            val median = 6.9f
                            if (weight < median) {
                                (weight - median) / (6.4f - weight)
                            } else {
                                (weight - median) / (7.5f - weight)
                            }
                        }

                        in 63.6f..64.0f -> {
                            val median = 7.1f
                            if (weight < median) {
                                (weight - median) / (6.6f - weight)
                            } else {
                                (weight - median) / (7.8f - weight)
                            }
                        }

                        in 64.1f..64.5f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (6.7f - weight)
                            } else {
                                (weight - median) / (8.9f - weight)
                            }
                        }

                        in 64.6f..65.0f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (6.7f - weight)
                            } else {
                                (weight - median) / (7.9f - weight)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (6.8f - weight)
                            } else {
                                (weight - median) / (8.0f - weight)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (6.9f - weight)
                            } else {
                                (weight - median) / (8.2f - weight)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (7.0f - weight)
                            } else {
                                (weight - median) / (8.3f - weight)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (7.1f - weight)
                            } else {
                                (weight - median) / (8.4f - weight)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (7.2f - weight)
                            } else {
                                (weight - median) / (8.5f - weight)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (7.3f - weight)
                            } else {
                                (weight - median) / (8.7f - weight)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (7.3f - weight)
                            } else {
                                (weight - median) / (8.7f - weight)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (7.6f - weight)
                            } else {
                                (weight - median) / (8.9f - weight)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (7.7f - weight)
                            } else {
                                (weight - median) / (9.0f - weight)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (7.8f - weight)
                            } else {
                                (weight - median) / (9.2f - weight)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (7.9f - weight)
                            } else {
                                (weight - median) / (9.3f - weight)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (8.0f - weight)
                            } else {
                                (weight - median) / (9.4f - weight)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (8.1f - weight)
                            } else {
                                (weight - median) / (9.5f - weight)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (8.2f - weight)
                            } else {
                                (weight - median) / (9.6f - weight)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (8.3f - weight)
                            } else {
                                (weight - median) / (9.8f - weight)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (8.4f - weight)
                            } else {
                                (weight - median) / (9.9f - weight)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (8.5f - weight)
                            } else {
                                (weight - median) / (weight - 10.0f)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (8.6f - weight)
                            } else {
                                (weight - median) / (10.1f - weight)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (8.7f - weight)
                            } else {
                                (weight - median) / (10.2f - weight)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (8.8f - weight)
                            } else {
                                (weight - median) / (10.3f - weight)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (8.8f - weight)
                            } else {
                                (weight - median) / (10.4f - weight)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (8.9f - weight)
                            } else {
                                (weight - median) / (10.6f - weight)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (9.0f - weight)
                            } else {
                                (weight - median) / (10.7f - weight)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (9.1f - weight)
                            } else {
                                (weight - median) / (10.8f - weight)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (9.2f - weight)
                            } else {
                                (weight - median) / (10.9f - weight)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (9.3f - weight)
                            } else {
                                (weight - median) / (11.0f - weight)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (9.4f - weight)
                            } else {
                                (weight - median) / (11.1f - weight)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (9.5f - weight)
                            } else {
                                (weight - median) / (11.2f - weight)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (9.5f - weight)
                            } else {
                                (weight - median) / (11.3f - weight)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (9.6f - weight)
                            } else {
                                (weight - median) / (11.4f - weight)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (9.7f - weight)
                            } else {
                                (weight - median) / (11.5f - weight)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (9.8f - weight)
                            } else {
                                (weight - median) / (11.6f - weight)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (9.9f - weight)
                            } else {
                                (weight - median) / (11.7f - weight)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (10.0f - weight)
                            } else {
                                (weight - median) / (11.8f - weight)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (10.1f - weight)
                            } else {
                                (weight - median) / (11.9f - weight)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (10.2f - weight)
                            } else {
                                (weight - median) / (12.0f - weight)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (10.3f - weight)
                            } else {
                                (weight - median) / (12.1f - weight)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (10.4f - weight)
                            } else {
                                (weight - median) / (12.2f - weight)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (10.5f - weight)
                            } else {
                                (weight - median) / (12.4f - weight)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (10.6f - weight)
                            } else {
                                (weight - median) / (12.5f - weight)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (10.7f - weight)
                            } else {
                                (weight - median) / (12.6f - weight)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (10.8f - weight)
                            } else {
                                (weight - median) / (12.8f - weight)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (11.0f - weight)
                            } else {
                                (weight - median) / (12.9f - weight)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (11.1f - weight)
                            } else {
                                (weight - median) / (13.0f - weight)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (11.2f - weight)
                            } else {
                                (weight - median) / (13.2f - weight)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (11.3f - weight)
                            } else {
                                (weight - median) / (13.3f - weight)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (11.4f - weight)
                            } else {
                                (weight - median) / (13.4f - weight)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (11.5f - weight)
                            } else {
                                (weight - median) / (13.5f - weight)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (11.6f - weight)
                            } else {
                                (weight - median) / (13.7f - weight)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.7f
                            if (weight < median) {
                                (weight - median) / (11.8f - weight)
                            } else {
                                (weight - median) / (13.8f - weight)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (11.9f - weight)
                            } else {
                                (weight - median) / (13.9f - weight)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (12.0f - weight)
                            } else {
                                (weight - median) / (14.1f - weight)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (12.1f - weight)
                            } else {
                                (weight - median) / (14.2f - weight)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (12.2f - weight)
                            } else {
                                (weight - median) / (14.3f - weight)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (12.3f - weight)
                            } else {
                                (weight - median) / (14.4f - weight)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (12.4f - weight)
                            } else {
                                (weight - median) / (14.6f - weight)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (12.5f - weight)
                            } else {
                                (weight - median) / (14.7f - weight)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (12.6f - weight)
                            } else {
                                (weight - median) / (14.8f - weight)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (12.7f - weight)
                            } else {
                                (weight - median) / (14.9f - weight)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (12.8f - weight)
                            } else {
                                (weight - median) / (15.1f - weight)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (12.9f - weight)
                            } else {
                                (weight - median) / (15.2f - weight)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (13.1f - weight)
                            } else {
                                (weight - median) / (15.3f - weight)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (13.2f - weight)
                            } else {
                                (weight - median) / (15.5f - weight)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (13.3f - weight)
                            } else {
                                (weight - median) / (15.6f - weight)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (13.4f - weight)
                            } else {
                                (weight - median) / (15.7f - weight)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (13.5f - weight)
                            } else {
                                (weight - median) / (15.9f - weight)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (13.6f - weight)
                            } else {
                                (weight - median) / (16.0f - weight)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (13.7f - weight)
                            } else {
                                (weight - median) / (16.2f - weight)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 15.0f
                            if (weight < median) {
                                (weight - median) / (13.9f - weight)
                            } else {
                                (weight - median) / (16.3f - weight)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (14.0f - weight)
                            } else {
                                (weight - median) / (16.5f - weight)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.3f
                            if (weight < median) {
                                (weight - median) / (14.1f - weight)
                            } else {
                                (weight - median) / (16.6f - weight)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (14.2f - weight)
                            } else {
                                (weight - median) / (16.8f - weight)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (14.4f - weight)
                            } else {
                                (weight - median) / (16.9f - weight)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.7f
                            if (weight < median) {
                                (weight - median) / (14.5f - weight)
                            } else {
                                (weight - median) / (17.1f - weight)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (14.6f - weight)
                            } else {
                                (weight - median) / (17.3f - weight)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 16.0f
                            if (weight < median) {
                                (weight - median) / (14.8f - weight)
                            } else {
                                (weight - median) / (17.4f - weight)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (14.9f - weight)
                            } else {
                                (weight - median) / (17.6f - weight)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.3f
                            if (weight < median) {
                                (weight - median) / (15.0f - weight)
                            } else {
                                (weight - median) / (17.8f - weight)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (15.2f - weight)
                            } else {
                                (weight - median) / (17.9f - weight)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.6f
                            if (weight < median) {
                                (weight - median) / (15.3f - weight)
                            } else {
                                (weight - median) / (18.1f - weight)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (15.4f - weight)
                            } else {
                                (weight - median) / (18.3f - weight)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (15.6f - weight)
                            } else {
                                (weight - median) / (18.5f - weight)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (15.7f - weight)
                            } else {
                                (weight - median) / (18.6f - weight)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (15.9f - weight)
                            } else {
                                (weight - median) / (18.8f - weight)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.4f
                            if (weight < median) {
                                (weight - median) / (16.0f - weight)
                            } else {
                                (weight - median) / (19.0f - weight)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.6f
                            if (weight < median) {
                                (weight - median) / (16.2f - weight)
                            } else {
                                (weight - median) / (19.2f - weight)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (16.3f - weight)
                            } else {
                                (weight - median) / (19.4f - weight)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 17.9f
                            if (weight < median) {
                                (weight - median) / (16.5f - weight)
                            } else {
                                (weight - median) / (19.6f - weight)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.1f
                            if (weight < median) {
                                (weight - median) / (16.6f - weight)
                            } else {
                                (weight - median) / (19.8f - weight)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (16.8f - weight)
                            } else {
                                (weight - median) / (20.0f - weight)
                            }
                        }

                        else -> {
                            0f
                        }
                    }
                }

                in 25..60 -> {
                    when (height) {
                        in 0f..65.0f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (6.9f - weight)
                            } else {
                                (weight - median) / (8.1f - weight)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (7.0f - weight)
                            } else {
                                (weight - median) / (8.2f - weight)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (7.1f - weight)
                            } else {
                                (weight - median) / (8.3f - weight)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.8f
                            if (weight < median) {
                                (weight - median) / (7.2f - weight)
                            } else {
                                (weight - median) / (8.5f - weight)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (7.3f - weight)
                            } else {
                                (weight - median) / (8.6f - weight)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (7.4f - weight)
                            } else {
                                (weight - median) / (8.7f - weight)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (7.5f - weight)
                            } else {
                                (weight - median) / (8.8f - weight)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (7.6f - weight)
                            } else {
                                (weight - median) / (9.0f - weight)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (7.7f - weight)
                            } else {
                                (weight - median) / (9.1f - weight)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (7.8f - weight)
                            } else {
                                (weight - median) / (9.2f - weight)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (7.9f - weight)
                            } else {
                                (weight - median) / (9.3f - weight)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (8.0f - weight)
                            } else {
                                (weight - median) / (9.5f - weight)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (8.1f - weight)
                            } else {
                                (weight - median) / (9.6f - weight)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (8.2f - weight)
                            } else {
                                (weight - median) / (9.7f - weight)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (8.3f - weight)
                            } else {
                                (weight - median) / (9.8f - weight)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (8.4f - weight)
                            } else {
                                (weight - median) / (9.9f - weight)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (8.5f - weight)
                            } else {
                                (weight - median) / (10.0f - weight)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (8.6f - weight)
                            } else {
                                (weight - median) / (10.2f - weight)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (8.7f - weight)
                            } else {
                                (weight - median) / (10.3f - weight)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (8.8f - weight)
                            } else {
                                (weight - median) / (10.4f - weight)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (8.9f - weight)
                            } else {
                                (weight - median) / (10.5f - weight)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (9.0f - weight)
                            } else {
                                (weight - median) / (10.6f - weight)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (9.1f - weight)
                            } else {
                                (weight - median) / (10.7f - weight)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (9.2f - weight)
                            } else {
                                (weight - median) / (10.8f - weight)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (9.2f - weight)
                            } else {
                                (weight - median) / (10.9f - weight)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (9.3f - weight)
                            } else {
                                (weight - median) / (11.0f - weight)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (9.4f - weight)
                            } else {
                                (weight - median) / (11.1f - weight)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (9.5f - weight)
                            } else {
                                (weight - median) / (11.2f - weight)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (9.6f - weight)
                            } else {
                                (weight - median) / (11.3f - weight)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (9.7f - weight)
                            } else {
                                (weight - median) / (11.4f - weight)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (9.7f - weight)
                            } else {
                                (weight - median) / (11.5f - weight)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (9.8f - weight)
                            } else {
                                (weight - median) / (11.6f - weight)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (9.9f - weight)
                            } else {
                                (weight - median) / (11.7f - weight)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (10.0f - weight)
                            } else {
                                (weight - median) / (11.8f - weight)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (10.1f - weight)
                            } else {
                                (weight - median) / (11.9f - weight)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (10.2f - weight)
                            } else {
                                (weight - median) / (12.1f - weight)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (10.3f - weight)
                            } else {
                                (weight - median) / (12.2f - weight)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (10.4f - weight)
                            } else {
                                (weight - median) / (12.3f - weight)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (10.5f - weight)
                            } else {
                                (weight - median) / (12.4f - weight)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (10.7f - weight)
                            } else {
                                (weight - median) / (12.5f - weight)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (10.8f - weight)
                            } else {
                                (weight - median) / (12.7f - weight)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (10.9f - weight)
                            } else {
                                (weight - median) / (12.8f - weight)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (11.0f - weight)
                            } else {
                                (weight - median) / (12.9f - weight)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (11.1f - weight)
                            } else {
                                (weight - median) / (13.1f - weight)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (11.2f - weight)
                            } else {
                                (weight - median) / (13.2f - weight)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (11.3f - weight)
                            } else {
                                (weight - median) / (13.3f - weight)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (11.5f - weight)
                            } else {
                                (weight - median) / (13.5f - weight)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (11.6f - weight)
                            } else {
                                (weight - median) / (13.6f - weight)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (11.7f - weight)
                            } else {
                                (weight - median) / (13.7f - weight)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (11.8f - weight)
                            } else {
                                (weight - median) / (13.9f - weight)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (11.9f - weight)
                            } else {
                                (weight - median) / (14.0f - weight)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (12.0f - weight)
                            } else {
                                (weight - median) / (14.1f - weight)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (12.1f - weight)
                            } else {
                                (weight - median) / (14.2f - weight)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (12.2f - weight)
                            } else {
                                (weight - median) / (14.4f - weight)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (12.3f - weight)
                            } else {
                                (weight - median) / (14.5f - weight)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (12.4f - weight)
                            } else {
                                (weight - median) / (14.6f - weight)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (12.6f - weight)
                            } else {
                                (weight - median) / (14.7f - weight)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (12.7f - weight)
                            } else {
                                (weight - median) / (14.9f - weight)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (12.8f - weight)
                            } else {
                                (weight - median) / (15.0f - weight)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (12.9f - weight)
                            } else {
                                (weight - median) / (15.1f - weight)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (13.0f - weight)
                            } else {
                                (weight - median) / (15.3f - weight)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 14.2f
                            if (weight < median) {
                                (weight - median) / (13.1f - weight)
                            } else {
                                (weight - median) / (15.4f - weight)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (13.2f - weight)
                            } else {
                                (weight - median) / (15.5f - weight)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (13.3f - weight)
                            } else {
                                (weight - median) / (15.7f - weight)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (13.4f - weight)
                            } else {
                                (weight - median) / (15.8f - weight)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.7f
                            if (weight < median) {
                                (weight - median) / (13.6f - weight)
                            } else {
                                (weight - median) / (15.9f - weight)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (13.7f - weight)
                            } else {
                                (weight - median) / (16.1f - weight)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (13.8f - weight)
                            } else {
                                (weight - median) / (16.2f - weight)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 15.1f
                            if (weight < median) {
                                (weight - median) / (13.9f - weight)
                            } else {
                                (weight - median) / (16.4f - weight)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (14.0f - weight)
                            } else {
                                (weight - median) / (16.5f - weight)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (14.2f - weight)
                            } else {
                                (weight - median) / (16.7f - weight)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (14.3f - weight)
                            } else {
                                (weight - median) / (16.9f - weight)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (14.4f - weight)
                            } else {
                                (weight - median) / (17.0f - weight)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (14.5f - weight)
                            } else {
                                (weight - median) / (17.2f - weight)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (14.7f - weight)
                            } else {
                                (weight - median) / (17.3f - weight)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (14.8f - weight)
                            } else {
                                (weight - median) / (17.5f - weight)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (14.9f - weight)
                            } else {
                                (weight - median) / (17.7f - weight)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (15.1f - weight)
                            } else {
                                (weight - median) / (17.8f - weight)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (15.2f - weight)
                            } else {
                                (weight - median) / (18.0f - weight)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.7f
                            if (weight < median) {
                                (weight - median) / (15.4f - weight)
                            } else {
                                (weight - median) / (18.2f - weight)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (15.5f - weight)
                            } else {
                                (weight - median) / (18.4f - weight)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 17.0f
                            if (weight < median) {
                                (weight - median) / (15.6f - weight)
                            } else {
                                (weight - median) / (18.5f - weight)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 17.2f
                            if (weight < median) {
                                (weight - median) / (15.8f - weight)
                            } else {
                                (weight - median) / (18.7f - weight)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (15.9f - weight)
                            } else {
                                (weight - median) / (18.9f - weight)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.5f
                            if (weight < median) {
                                (weight - median) / (16.1f - weight)
                            } else {
                                (weight - median) / (19.1f - weight)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.7f
                            if (weight < median) {
                                (weight - median) / (16.2f - weight)
                            } else {
                                (weight - median) / (19.3f - weight)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (16.4f - weight)
                            } else {
                                (weight - median) / (19.5f - weight)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (16.5f - weight)
                            } else {
                                (weight - median) / (19.7f - weight)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 18.2f
                            if (weight < median) {
                                (weight - median) / (16.7f - weight)
                            } else {
                                (weight - median) / (19.8f - weight)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (16.8f - weight)
                            } else {
                                (weight - median) / (20.0f - weight)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.5f
                            if (weight < median) {
                                (weight - median) / (17.0f - weight)
                            } else {
                                (weight - median) / (20.2f - weight)
                            }
                        }

                        in 110.1f..110.5f -> {
                            val median = 18.7f
                            if (weight < median) {
                                (weight - median) / (17.1f - weight)
                            } else {
                                (weight - median) / (20.4f - weight)
                            }
                        }

                        in 110.6f..111.0f -> {
                            val median = 18.9f
                            if (weight < median) {
                                (weight - median) / (17.3f - weight)
                            } else {
                                (weight - median) / (20.7f - weight)
                            }
                        }

                        in 111.1f..111.5f -> {
                            val median = 19.1f
                            if (weight < median) {
                                (weight - median) / (17.5f - weight)
                            } else {
                                (weight - median) / (20.9f - weight)
                            }
                        }

                        in 111.6f..112.0f -> {
                            val median = 19.2f
                            if (weight < median) {
                                (weight - median) / (17.6f - weight)
                            } else {
                                (weight - median) / (21.1f - weight)
                            }
                        }

                        in 112.1f..112.5f -> {
                            val median = 19.4f
                            if (weight < median) {
                                (weight - median) / (17.8f - weight)
                            } else {
                                (weight - median) / (21.3f - weight)
                            }
                        }

                        in 112.6f..113.0f -> {
                            val median = 19.6f
                            if (weight < median) {
                                (weight - median) / (18.0f - weight)
                            } else {
                                (weight - median) / (21.5f - weight)
                            }
                        }

                        in 113.1f..113.5f -> {
                            val median = 19.8f
                            if (weight < median) {
                                (weight - median) / (18.1f - weight)
                            } else {
                                (weight - median) / (21.7f - weight)
                            }
                        }

                        in 113.6f..114.0f -> {
                            val median = 20.0f
                            if (weight < median) {
                                (weight - median) / (18.3f - weight)
                            } else {
                                (weight - median) / (21.9f - weight)
                            }
                        }

                        in 114.1f..114.5f -> {
                            val median = 20.2f
                            if (weight < median) {
                                (weight - median) / (18.5f - weight)
                            } else {
                                (weight - median) / (22.1f - weight)
                            }
                        }

                        in 114.6f..115.0f -> {
                            val median = 20.4f
                            if (weight < median) {
                                (weight - median) / (18.6f - weight)
                            } else {
                                (weight - median) / (22.4f - weight)
                            }
                        }

                        in 115.1f..115.5f -> {
                            val median = 20.6f
                            if (weight < median) {
                                (weight - median) / (18.8f - weight)
                            } else {
                                (weight - median) / (22.6f - weight)
                            }
                        }

                        in 115.6f..116.0f -> {
                            val median = 20.8f
                            if (weight < median) {
                                (weight - median) / (19.0f - weight)
                            } else {
                                (weight - median) / (22.8f - weight)
                            }
                        }

                        in 116.1f..116.5f -> {
                            val median = 21.0f
                            if (weight < median) {
                                (weight - median) / (19.2f - weight)
                            } else {
                                (weight - median) / (23.0f - weight)
                            }
                        }

                        in 116.6f..117.0f -> {
                            val median = 21.2f
                            if (weight < median) {
                                (weight - median) / (19.3f - weight)
                            } else {
                                (weight - median) / (23.3f - weight)
                            }
                        }

                        in 117.1f..117.5f -> {
                            val median = 21.4f
                            if (weight < median) {
                                (weight - median) / (19.5f - weight)
                            } else {
                                (weight - median) / (23.5f - weight)
                            }
                        }

                        in 117.6f..118.0f -> {
                            val median = 21.6f
                            if (weight < median) {
                                (weight - median) / (19.7f - weight)
                            } else {
                                (weight - median) / (23.7f - weight)
                            }
                        }

                        in 118.1f..118.5f -> {
                            val median = 21.8f
                            if (weight < median) {
                                (weight - median) / (19.9f - weight)
                            } else {
                                (weight - median) / (23.9f - weight)
                            }
                        }

                        in 118.6f..119.0f -> {
                            val median = 22.0f
                            if (weight < median) {
                                (weight - median) / (20.0f - weight)
                            } else {
                                (weight - median) / (24.1f - weight)
                            }
                        }

                        in 119.1f..119.5f -> {
                            val median = 22.2f
                            if (weight < median) {
                                (weight - median) / (20.2f - weight)
                            } else {
                                (weight - median) / (24.4f - weight)
                            }
                        }

                        in 119.6f..120.0f -> {
                            val median = 22.4f
                            if (weight < median) {
                                (weight - median) / (20.4f - weight)
                            } else {
                                (weight - median) / (24.6f - weight)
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
                        in 0f..45f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (2.3f - weight)
                            } else {
                                (weight - median) / (2.7f - weight)
                            }
                        }

                        in 45.1f..45.5f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (2.3f - weight)
                            } else {
                                (weight - median) / (2.8f - weight)
                            }
                        }

                        in 45.6f..46.0f -> {
                            val median = 2.6f
                            if (weight < median) {
                                (weight - median) / (2.4f - weight)
                            } else {
                                (weight - median) / (2.9f - weight)
                            }
                        }

                        in 46.1f..46.5f -> {
                            val median = 2.7f
                            if (weight < median) {
                                (weight - median) / (2.5f - weight)
                            } else {
                                (weight - median) / (3.0f - weight)
                            }
                        }

                        in 46.6f..47.0f -> {
                            val median = 2.8f
                            if (weight < median) {
                                (weight - median) / (2.6f - weight)
                            } else {
                                (weight - median) / (3.1f - weight)
                            }
                        }

                        in 47.1f..47.5f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (2.6f - weight)
                            } else {
                                (weight - median) / (3.2f - weight)
                            }
                        }

                        in 47.6f..48.0f -> {
                            val median = 3.0f
                            if (weight < median) {
                                (weight - median) / (2.7f - weight)
                            } else {
                                (weight - median) / (3.3f - weight)
                            }
                        }

                        in 48.1f..48.5f -> {
                            val median = 3.1f
                            if (weight < median) {
                                (weight - median) / (2.8f - weight)
                            } else {
                                (weight - median) / (3.4f - weight)
                            }
                        }

                        in 48.6f..49.0f -> {
                            val median = 3.2f
                            if (weight < median) {
                                (weight - median) / (2.9f - weight)
                            } else {
                                (weight - median) / (3.5f - weight)
                            }
                        }

                        in 49.1f..49.5f -> {
                            val median = 3.3f
                            if (weight < median) {
                                (weight - median) / (3.0f - weight)
                            } else {
                                (weight - median) / (3.6f - weight)
                            }
                        }

                        in 49.6f..50.0f -> {
                            val median = 3.4f
                            if (weight < median) {
                                (weight - median) / (3.1f - weight)
                            } else {
                                (weight - median) / (3.7f - weight)
                            }
                        }

                        in 50.1f..50.5f -> {
                            val median = 3.5f
                            if (weight < median) {
                                (weight - median) / (3.2f - weight)
                            } else {
                                (weight - median) / (3.8f - weight)
                            }
                        }

                        in 50.6f..51.0f -> {
                            val median = 3.6f
                            if (weight < median) {
                                (weight - median) / (3.3f - weight)
                            } else {
                                (weight - median) / (3.9f - weight)
                            }
                        }

                        in 51.1f..51.5f -> {
                            val median = 3.7f
                            if (weight < median) {
                                (weight - median) / (3.4f - weight)
                            } else {
                                (weight - median) / (4.0f - weight)
                            }
                        }

                        in 51.6f..52.0f -> {
                            val median = 3.8f
                            if (weight < median) {
                                (weight - median) / (3.5f - weight)
                            } else {
                                (weight - median) / (4.2f - weight)
                            }
                        }

                        in 52.1f..52.5f -> {
                            val median = 3.9f
                            if (weight < median) {
                                (weight - median) / (3.6f - weight)
                            } else {
                                (weight - median) / (4.3f - weight)
                            }
                        }

                        in 52.6f..53.0f -> {
                            val median = 4.0f
                            if (weight < median) {
                                (weight - median) / (3.7f - weight)
                            } else {
                                (weight - median) / (4.4f - weight)
                            }
                        }

                        in 53.1f..53.5f -> {
                            val median = 4.2f
                            if (weight < median) {
                                (weight - median) / (3.8f - weight)
                            } else {
                                (weight - median) / (4.6f - weight)
                            }
                        }

                        in 53.6f..54.0f -> {
                            val median = 4.3f
                            if (weight < median) {
                                (weight - median) / (3.9f - weight)
                            } else {
                                (weight - median) / (4.7f - weight)
                            }
                        }

                        in 54.1f..54.5f -> {
                            val median = 4.4f
                            if (weight < median) {
                                (weight - median) / (4.0f - weight)
                            } else {
                                (weight - median) / (4.8f - weight)
                            }
                        }

                        in 54.6f..55.0f -> {
                            val median = 4.5f
                            if (weight < median) {
                                (weight - median) / (4.2f - weight)
                            } else {
                                (weight - median) / (5.0f - weight)
                            }
                        }

                        in 55.1f..55.5f -> {
                            val median = 4.7f
                            if (weight < median) {
                                (weight - median) / (4.3f - weight)
                            } else {
                                (weight - median) / (5.1f - weight)
                            }
                        }

                        in 55.6f..56.0f -> {
                            val median = 4.8f
                            if (weight < median) {
                                (weight - median) / (4.4f - weight)
                            } else {
                                (weight - median) / (5.3f - weight)
                            }
                        }

                        in 56.1f..56.5f -> {
                            val median = 5.0f
                            if (weight < median) {
                                (weight - median) / (4.5f - weight)
                            } else {
                                (weight - median) / (5.4f - weight)
                            }
                        }

                        in 56.6f..57.0f -> {
                            val median = 5.1f
                            if (weight < median) {
                                (weight - median) / (4.6f - weight)
                            } else {
                                (weight - median) / (5.6f - weight)
                            }
                        }

                        in 57.1f..57.5f -> {
                            val median = 5.2f
                            if (weight < median) {
                                (weight - median) / (4.8f - weight)
                            } else {
                                (weight - median) / (5.7f - weight)
                            }
                        }

                        in 57.6f..58.0f -> {
                            val median = 5.4f
                            if (weight < median) {
                                (weight - median) / (4.9f - weight)
                            } else {
                                (weight - median) / (5.9f - weight)
                            }
                        }

                        in 58.1f..58.5f -> {
                            val median = 5.5f
                            if (weight < median) {
                                (weight - median) / (5.0f - weight)
                            } else {
                                (weight - median) / (6.0f - weight)
                            }
                        }

                        in 58.6f..59.0f -> {
                            val median = 5.6f
                            if (weight < median) {
                                (weight - median) / (5.1f - weight)
                            } else {
                                (weight - median) / (6.2f - weight)
                            }
                        }

                        in 59.1f..59.5f -> {
                            val median = 5.7f
                            if (weight < median) {
                                (weight - median) / (5.3f - weight)
                            } else {
                                (weight - median) / (6.3f - weight)
                            }
                        }

                        in 59.6f..60.0f -> {
                            val median = 5.9f
                            if (weight < median) {
                                (weight - median) / (5.4f - weight)
                            } else {
                                (weight - median) / (6.4f - weight)
                            }
                        }

                        in 60.1f..60.5f -> {
                            val median = 6.0f
                            if (weight < median) {
                                (weight - median) / (5.5f - weight)
                            } else {
                                (weight - median) / (6.6f - weight)
                            }
                        }

                        in 60.6f..61.0f -> {
                            val median = 6.1f
                            if (weight < median) {
                                (weight - median) / (5.6f - weight)
                            } else {
                                (weight - median) / (6.7f - weight)
                            }
                        }

                        in 61.1f..61.5f -> {
                            val median = 6.3f
                            if (weight < median) {
                                (weight - median) / (5.7f - weight)
                            } else {
                                (weight - median) / (6.9f - weight)
                            }
                        }

                        in 61.6f..62.0f -> {
                            val median = 6.4f
                            if (weight < median) {
                                (weight - median) / (5.8f - weight)
                            } else {
                                (weight - median) / (7.0f - weight)
                            }
                        }

                        in 62.1f..62.5f -> {
                            val median = 6.5f
                            if (weight < median) {
                                (weight - median) / (5.9f - weight)
                            } else {
                                (weight - median) / (7.1f - weight)
                            }
                        }

                        in 62.6f..63.0f -> {
                            val median = 6.6f
                            if (weight < median) {
                                (weight - median) / (6.0f - weight)
                            } else {
                                (weight - median) / (7.3f - weight)
                            }
                        }

                        in 63.1f..63.5f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (6.2f - weight)
                            } else {
                                (weight - median) / (7.4f - weight)
                            }
                        }

                        in 63.6f..64.0f -> {
                            val median = 6.9f
                            if (weight < median) {
                                (weight - median) / (6.3f - weight)
                            } else {
                                (weight - median) / (7.5f - weight)
                            }
                        }

                        in 64.1f..64.5f -> {
                            val median = 7.0f
                            if (weight < median) {
                                (weight - median) / (6.4f - weight)
                            } else {
                                (weight - median) / (7.6f - weight)
                            }
                        }

                        in 64.6f..65.0f -> {
                            val median = 7.1f
                            if (weight < median) {
                                (weight - median) / (6.5f - weight)
                            } else {
                                (weight - median) / (7.8f - weight)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.2f
                            if (weight < median) {
                                (weight - median) / (6.6f - weight)
                            } else {
                                (weight - median) / (7.9f - weight)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (6.7f - weight)
                            } else {
                                (weight - median) / (8.0f - weight)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (6.8f - weight)
                            } else {
                                (weight - median) / (8.1f - weight)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (6.9f - weight)
                            } else {
                                (weight - median) / (8.3f - weight)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (7.0f - weight)
                            } else {
                                (weight - median) / (8.4f - weight)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (7.1f - weight)
                            } else {
                                (weight - median) / (8.5f - weight)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (7.2f - weight)
                            } else {
                                (weight - median) / (8.6f - weight)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (7.3f - weight)
                            } else {
                                (weight - median) / (8.7f - weight)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (7.4f - weight)
                            } else {
                                (weight - median) / (8.8f - weight)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (7.5f - weight)
                            } else {
                                (weight - median) / (9.0f - weight)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (7.6f - weight)
                            } else {
                                (weight - median) / (9.1f - weight)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (7.7f - weight)
                            } else {
                                (weight - median) / (9.2f - weight)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (7.7f - weight)
                            } else {
                                (weight - median) / (9.3f - weight)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (7.8f - weight)
                            } else {
                                (weight - median) / (9.4f - weight)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (7.9f - weight)
                            } else {
                                (weight - median) / (9.5f - weight)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (8.0f - weight)
                            } else {
                                (weight - median) / (9.6f - weight)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (8.1f - weight)
                            } else {
                                (weight - median) / (9.7f - weight)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (8.2f - weight)
                            } else {
                                (weight - median) / (9.8f - weight)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (8.3f - weight)
                            } else {
                                (weight - median) / (9.9f - weight)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (8.4f - weight)
                            } else {
                                (weight - median) / (10.0f - weight)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (8.5f - weight)
                            } else {
                                (weight - median) / (10.1f - weight)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (8.5f - weight)
                            } else {
                                (weight - median) / (10.2f - weight)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (8.6f - weight)
                            } else {
                                (weight - median) / (10.3f - weight)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (8.7f - weight)
                            } else {
                                (weight - median) / (10.4f - weight)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (8.8f - weight)
                            } else {
                                (weight - median) / (10.5f - weight)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (8.9f - weight)
                            } else {
                                (weight - median) / (10.6f - weight)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (9.0f - weight)
                            } else {
                                (weight - median) / (10.7f - weight)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (9.1f - weight)
                            } else {
                                (weight - median) / (10.8f - weight)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (9.1f - weight)
                            } else {
                                (weight - median) / (10.9f - weight)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (9.2f - weight)
                            } else {
                                (weight - median) / (11.0f - weight)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (9.3f - weight)
                            } else {
                                (weight - median) / (11.2f - weight)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (9.4f - weight)
                            } else {
                                (weight - median) / (11.3f - weight)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (9.5f - weight)
                            } else {
                                (weight - median) / (11.4f - weight)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (9.6f - weight)
                            } else {
                                (weight - median) / (11.5f - weight)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (9.7f - weight)
                            } else {
                                (weight - median) / (11.6f - weight)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (9.8f - weight)
                            } else {
                                (weight - median) / (11.8f - weight)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (9.9f - weight)
                            } else {
                                (weight - median) / (11.9f - weight)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (10.1f - weight)
                            } else {
                                (weight - median) / (12.0f - weight)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (10.2f - weight)
                            } else {
                                (weight - median) / (12.1f - weight)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (10.3f - weight)
                            } else {
                                (weight - median) / (12.3f - weight)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (10.4f - weight)
                            } else {
                                (weight - median) / (12.4f - weight)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (10.5f - weight)
                            } else {
                                (weight - median) / (12.6f - weight)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (10.6f - weight)
                            } else {
                                (weight - median) / (12.7f - weight)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (10.7f - weight)
                            } else {
                                (weight - median) / (12.8f - weight)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (10.9f - weight)
                            } else {
                                (weight - median) / (13.0f - weight)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (11.0f - weight)
                            } else {
                                (weight - median) / (13.1f - weight)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (11.1f - weight)
                            } else {
                                (weight - median) / (13.2f - weight)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (11.2f - weight)
                            } else {
                                (weight - median) / (13.4f - weight)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (11.3f - weight)
                            } else {
                                (weight - median) / (13.5f - weight)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (11.4f - weight)
                            } else {
                                (weight - median) / (13.7f - weight)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (11.5f - weight)
                            } else {
                                (weight - median) / (13.8f - weight)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 12.7f
                            if (weight < median) {
                                (weight - median) / (11.7f - weight)
                            } else {
                                (weight - median) / (13.9f - weight)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (11.8f - weight)
                            } else {
                                (weight - median) / (14.1f - weight)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (11.9f - weight)
                            } else {
                                (weight - median) / (14.2f - weight)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (12.0f - weight)
                            } else {
                                (weight - median) / (14.3f - weight)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (12.1f - weight)
                            } else {
                                (weight - median) / (14.5f - weight)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (12.2f - weight)
                            } else {
                                (weight - median) / (14.6f - weight)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (12.3f - weight)
                            } else {
                                (weight - median) / (14.7f - weight)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (12.4f - weight)
                            } else {
                                (weight - median) / (14.9f - weight)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (12.6f - weight)
                            } else {
                                (weight - median) / (15.0f - weight)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (12.7f - weight)
                            } else {
                                (weight - median) / (15.2f - weight)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (12.8f - weight)
                            } else {
                                (weight - median) / (15.3f - weight)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (12.9f - weight)
                            } else {
                                (weight - median) / (15.4f - weight)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.2f
                            if (weight < median) {
                                (weight - median) / (13.0f - weight)
                            } else {
                                (weight - median) / (15.6f - weight)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (13.1f - weight)
                            } else {
                                (weight - median) / (15.7f - weight)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (13.2f - weight)
                            } else {
                                (weight - median) / (15.9f - weight)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (13.4f - weight)
                            } else {
                                (weight - median) / (16.0f - weight)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (13.5f - weight)
                            } else {
                                (weight - median) / (16.2f - weight)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (13.6f - weight)
                            } else {
                                (weight - median) / (16.3f - weight)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.0f
                            if (weight < median) {
                                (weight - median) / (13.7f - weight)
                            } else {
                                (weight - median) / (16.5f - weight)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (13.9f - weight)
                            } else {
                                (weight - median) / (16.6f - weight)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.3f
                            if (weight < median) {
                                (weight - median) / (14.0f - weight)
                            } else {
                                (weight - median) / (16.8f - weight)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (14.1f - weight)
                            } else {
                                (weight - median) / (16.9f - weight)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (14.3f - weight)
                            } else {
                                (weight - median) / (17.1f - weight)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (14.4f - weight)
                            } else {
                                (weight - median) / (17.3f - weight)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (14.5f - weight)
                            } else {
                                (weight - median) / (17.5f - weight)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (14.7f - weight)
                            } else {
                                (weight - median) / (17.6f - weight)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (14.8f - weight)
                            } else {
                                (weight - median) / (17.8f - weight)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (15.0f - weight)
                            } else {
                                (weight - median) / (18.0f - weight)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (15.1f - weight)
                            } else {
                                (weight - median) / (18.2f - weight)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 16.7f
                            if (weight < median) {
                                (weight - median) / (15.3f - weight)
                            } else {
                                (weight - median) / (18.4f - weight)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (15.4f - weight)
                            } else {
                                (weight - median) / (18.5f - weight)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (15.6f - weight)
                            } else {
                                (weight - median) / (18.7f - weight)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.2f
                            if (weight < median) {
                                (weight - median) / (15.7f - weight)
                            } else {
                                (weight - median) / (18.9f - weight)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.4f
                            if (weight < median) {
                                (weight - median) / (15.9f - weight)
                            } else {
                                (weight - median) / (19.1f - weight)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.6f
                            if (weight < median) {
                                (weight - median) / (16.0f - weight)
                            } else {
                                (weight - median) / (19.3f - weight)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (16.2f - weight)
                            } else {
                                (weight - median) / (19.5f - weight)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (16.4f - weight)
                            } else {
                                (weight - median) / (19.7f - weight)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.1f
                            if (weight < median) {
                                (weight - median) / (16.5f - weight)
                            } else {
                                (weight - median) / (20.0f - weight)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (16.7f - weight)
                            } else {
                                (weight - median) / (20.2f - weight)
                            }
                        }

                        else -> {
                            0f
                        }
                    }
                }

                in 25..60 -> {
                    when (height) {
                        in 0f..65.0f -> {
                            val median = 7.2f
                            if (weight < median) {
                                (weight - median) / (6.6f - weight)
                            } else {
                                (weight - median) / (7.9f - weight)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (6.7f - weight)
                            } else {
                                (weight - median) / (8.1f - weight)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (6.8f - weight)
                            } else {
                                (weight - median) / (8.2f - weight)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (6.9f - weight)
                            } else {
                                (weight - median) / (8.3f - weight)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (7.0f - weight)
                            } else {
                                (weight - median) / (8.4f - weight)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 7.8f
                            if (weight < median) {
                                (weight - median) / (7.1f - weight)
                            } else {
                                (weight - median) / (8.5f - weight)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (7.2f - weight)
                            } else {
                                (weight - median) / (8.7f - weight)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (7.3f - weight)
                            } else {
                                (weight - median) / (8.8f - weight)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (7.4f - weight)
                            } else {
                                (weight - median) / (8.9f - weight)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (7.5f - weight)
                            } else {
                                (weight - median) / (9.0f - weight)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (7.6f - weight)
                            } else {
                                (weight - median) / (9.1f - weight)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (7.7f - weight)
                            } else {
                                (weight - median) / (9.2f - weight)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (7.8f - weight)
                            } else {
                                (weight - median) / (9.3f - weight)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (7.9f - weight)
                            } else {
                                (weight - median) / (9.4f - weight)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (8.0f - weight)
                            } else {
                                (weight - median) / (9.5f - weight)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (8.1f - weight)
                            } else {
                                (weight - median) / (9.7f - weight)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (8.1f - weight)
                            } else {
                                (weight - median) / (9.8f - weight)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (8.2f - weight)
                            } else {
                                (weight - median) / (9.9f - weight)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (8.3f - weight)
                            } else {
                                (weight - median) / (10.0f - weight)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (8.4f - weight)
                            } else {
                                (weight - median) / (10.1f - weight)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (8.5f - weight)
                            } else {
                                (weight - median) / (10.2f - weight)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (8.6f - weight)
                            } else {
                                (weight - median) / (10.3f - weight)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (8.7f - weight)
                            } else {
                                (weight - median) / (10.4f - weight)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (8.7f - weight)
                            } else {
                                (weight - median) / (10.5f - weight)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (8.8f - weight)
                            } else {
                                (weight - median) / (10.6f - weight)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (8.9f - weight)
                            } else {
                                (weight - median) / (10.7f - weight)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (9.0f - weight)
                            } else {
                                (weight - median) / (10.8f - weight)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (9.1f - weight)
                            } else {
                                (weight - median) / (10.9f - weight)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (9.2f - weight)
                            } else {
                                (weight - median) / (11.0f - weight)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (9.3f - weight)
                            } else {
                                (weight - median) / (11.1f - weight)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (9.4f - weight)
                            } else {
                                (weight - median) / (11.2f - weight)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (9.5f - weight)
                            } else {
                                (weight - median) / (11.3f - weight)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (9.6f - weight)
                            } else {
                                (weight - median) / (11.4f - weight)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (9.7f - weight)
                            } else {
                                (weight - median) / (11.6f - weight)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (9.8f - weight)
                            } else {
                                (weight - median) / (11.7f - weight)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (9.9f - weight)
                            } else {
                                (weight - median) / (11.8f - weight)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (10.0f - weight)
                            } else {
                                (weight - median) / (11.9f - weight)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (10.1f - weight)
                            } else {
                                (weight - median) / (12.1f - weight)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (10.2f - weight)
                            } else {
                                (weight - median) / (12.2f - weight)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (10.3f - weight)
                            } else {
                                (weight - median) / (12.3f - weight)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (10.4f - weight)
                            } else {
                                (weight - median) / (12.5f - weight)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (10.6f - weight)
                            } else {
                                (weight - median) / (12.6f - weight)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (10.7f - weight)
                            } else {
                                (weight - median) / (12.7f - weight)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (10.8f - weight)
                            } else {
                                (weight - median) / (12.9f - weight)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (10.9f - weight)
                            } else {
                                (weight - median) / (13.0f - weight)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (11.0f - weight)
                            } else {
                                (weight - median) / (13.2f - weight)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (11.1f - weight)
                            } else {
                                (weight - median) / (13.3f - weight)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (11.2f - weight)
                            } else {
                                (weight - median) / (13.4f - weight)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (11.4f - weight)
                            } else {
                                (weight - median) / (13.6f - weight)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (11.5f - weight)
                            } else {
                                (weight - median) / (13.7f - weight)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (11.6f - weight)
                            } else {
                                (weight - median) / (13.8f - weight)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (11.7f - weight)
                            } else {
                                (weight - median) / (14.0f - weight)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (11.8f - weight)
                            } else {
                                (weight - median) / (14.1f - weight)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (11.9f - weight)
                            } else {
                                (weight - median) / (14.3f - weight)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (12.0f - weight)
                            } else {
                                (weight - median) / (14.4f - weight)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (12.1f - weight)
                            } else {
                                (weight - median) / (14.5f - weight)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (12.3f - weight)
                            } else {
                                (weight - median) / (14.7f - weight)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (12.4f - weight)
                            } else {
                                (weight - median) / (14.8f - weight)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (12.5f - weight)
                            } else {
                                (weight - median) / (14.9f - weight)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (12.6f - weight)
                            } else {
                                (weight - median) / (15.1f - weight)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (12.7f - weight)
                            } else {
                                (weight - median) / (15.2f - weight)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (12.8f - weight)
                            } else {
                                (weight - median) / (15.4f - weight)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (12.9f - weight)
                            } else {
                                (weight - median) / (15.5f - weight)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (13.1f - weight)
                            } else {
                                (weight - median) / (15.6f - weight)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (13.2f - weight)
                            } else {
                                (weight - median) / (15.8f - weight)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (13.3f - weight)
                            } else {
                                (weight - median) / (15.9f - weight)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.7f
                            if (weight < median) {
                                (weight - median) / (13.4f - weight)
                            } else {
                                (weight - median) / (16.1f - weight)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (13.5f - weight)
                            } else {
                                (weight - median) / (16.2f - weight)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (13.7f - weight)
                            } else {
                                (weight - median) / (16.4f - weight)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 15.1f
                            if (weight < median) {
                                (weight - median) / (13.8f - weight)
                            } else {
                                (weight - median) / (16.5f - weight)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (13.9f - weight)
                            } else {
                                (weight - median) / (16.7f - weight)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (14.1f - weight)
                            } else {
                                (weight - median) / (16.9f - weight)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (14.2f - weight)
                            } else {
                                (weight - median) / (17.0f - weight)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.7f
                            if (weight < median) {
                                (weight - median) / (14.3f - weight)
                            } else {
                                (weight - median) / (17.2f - weight)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (14.5f - weight)
                            } else {
                                (weight - median) / (17.4f - weight)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 16.0f
                            if (weight < median) {
                                (weight - median) / (14.6f - weight)
                            } else {
                                (weight - median) / (17.5f - weight)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (14.7f - weight)
                            } else {
                                (weight - median) / (17.7f - weight)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.3f
                            if (weight < median) {
                                (weight - median) / (14.9f - weight)
                            } else {
                                (weight - median) / (17.9f - weight)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (15.0f - weight)
                            } else {
                                (weight - median) / (18.1f - weight)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.6f
                            if (weight < median) {
                                (weight - median) / (15.2f - weight)
                            } else {
                                (weight - median) / (18.2f - weight)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (15.3f - weight)
                            } else {
                                (weight - median) / (18.4f - weight)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (15.5f - weight)
                            } else {
                                (weight - median) / (18.6f - weight)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (15.6f - weight)
                            } else {
                                (weight - median) / (18.8f - weight)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (15.8f - weight)
                            } else {
                                (weight - median) / (19.0f - weight)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.5f
                            if (weight < median) {
                                (weight - median) / (15.9f - weight)
                            } else {
                                (weight - median) / (19.2f - weight)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.7f
                            if (weight < median) {
                                (weight - median) / (16.1f - weight)
                            } else {
                                (weight - median) / (19.4f - weight)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (16.3f - weight)
                            } else {
                                (weight - median) / (19.6f - weight)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (16.4f - weight)
                            } else {
                                (weight - median) / (19.8f - weight)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 18.2f
                            if (weight < median) {
                                (weight - median) / (16.6f - weight)
                            } else {
                                (weight - median) / (20.0f - weight)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.4f
                            if (weight < median) {
                                (weight - median) / (16.8f - weight)
                            } else {
                                (weight - median) / (20.3f - weight)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.6f
                            if (weight < median) {
                                (weight - median) / (17.0f - weight)
                            } else {
                                (weight - median) / (20.5f - weight)
                            }
                        }

                        in 110.1f..110.5f -> {
                            val median = 18.8f
                            if (weight < median) {
                                (weight - median) / (17.1f - weight)
                            } else {
                                (weight - median) / (20.7f - weight)
                            }
                        }

                        in 110.6f..111.0f -> {
                            val median = 19.0f
                            if (weight < median) {
                                (weight - median) / (17.3f - weight)
                            } else {
                                (weight - median) / (20.9f - weight)
                            }
                        }

                        in 111.1f..111.5f -> {
                            val median = 19.2f
                            if (weight < median) {
                                (weight - median) / (17.5f - weight)
                            } else {
                                (weight - median) / (21.2f - weight)
                            }
                        }

                        in 111.6f..112.0f -> {
                            val median = 19.4f
                            if (weight < median) {
                                (weight - median) / (17.7f - weight)
                            } else {
                                (weight - median) / (21.4f - weight)
                            }
                        }

                        in 112.1f..112.5f -> {
                            val median = 19.6f
                            if (weight < median) {
                                (weight - median) / (17.9f - weight)
                            } else {
                                (weight - median) / (21.6f - weight)
                            }
                        }

                        in 112.6f..113.0f -> {
                            val median = 19.8f
                            if (weight < median) {
                                (weight - median) / (18.0f - weight)
                            } else {
                                (weight - median) / (21.8f - weight)
                            }
                        }

                        in 113.1f..113.5f -> {
                            val median = 20.0f
                            if (weight < median) {
                                (weight - median) / (18.2f - weight)
                            } else {
                                (weight - median) / (22.1f - weight)
                            }
                        }

                        in 113.6f..114.0f -> {
                            val median = 20.2f
                            if (weight < median) {
                                (weight - median) / (18.4f - weight)
                            } else {
                                (weight - median) / (22.3f - weight)
                            }
                        }

                        in 114.1f..114.5f -> {
                            val median = 20.5f
                            if (weight < median) {
                                (weight - median) / (18.6f - weight)
                            } else {
                                (weight - median) / (22.6f - weight)
                            }
                        }

                        in 114.6f..115.0f -> {
                            val median = 20.7f
                            if (weight < median) {
                                (weight - median) / (18.8f - weight)
                            } else {
                                (weight - median) / (22.8f - weight)
                            }
                        }

                        in 115.1f..115.5f -> {
                            val median = 20.9f
                            if (weight < median) {
                                (weight - median) / (19.0f - weight)
                            } else {
                                (weight - median) / (23.0f - weight)
                            }
                        }

                        in 115.6f..116.0f -> {
                            val median = 21.1f
                            if (weight < median) {
                                (weight - median) / (19.2f - weight)
                            } else {
                                (weight - median) / (23.3f - weight)
                            }
                        }

                        in 116.1f..116.5f -> {
                            val median = 21.3f
                            if (weight < median) {
                                (weight - median) / (19.4f - weight)
                            } else {
                                (weight - median) / (23.5f - weight)
                            }
                        }

                        in 116.6f..117.0f -> {
                            val median = 21.5f
                            if (weight < median) {
                                (weight - median) / (19.6f - weight)
                            } else {
                                (weight - median) / (23.8f - weight)
                            }
                        }

                        in 117.1f..117.5f -> {
                            val median = 21.7f
                            if (weight < median) {
                                (weight - median) / (19.8f - weight)
                            } else {
                                (weight - median) / (24.0f - weight)
                            }
                        }

                        in 117.6f..118.0f -> {
                            val median = 22.0f
                            if (weight < median) {
                                (weight - median) / (19.9f - weight)
                            } else {
                                (weight - median) / (24.2f - weight)
                            }
                        }

                        in 118.1f..118.5f -> {
                            val median = 22.2f
                            if (weight < median) {
                                (weight - median) / (20.1f - weight)
                            } else {
                                (weight - median) / (24.5f - weight)
                            }
                        }

                        in 118.6f..119.0f -> {
                            val median = 22.4f
                            if (weight < median) {
                                (weight - median) / (20.3f - weight)
                            } else {
                                (weight - median) / (24.7f - weight)
                            }
                        }

                        in 119.1f..119.5f -> {
                            val median = 22.6f
                            if (weight < median) {
                                (weight - median) / (20.5f - weight)
                            } else {
                                (weight - median) / (25.0f - weight)
                            }
                        }

                        in 119.6f..120.0f -> {
                            val median = 22.8f
                            if (weight < median) {
                                (weight - median) / (20.7f - weight)
                            } else {
                                (weight - median) / (25.2f - weight)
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

@RequiresApi(Build.VERSION_CODES.O)
fun rangeBPT(value: Float, height: Float, birthDate: String, jkAnak: String): String {
    return when (jkAnak) {
        "Laki-Laki" -> {
            when (totalMonths(birthDate)) {
                in 0..24 -> {
                    when (height) {
                        in 0f..45.0f -> {
                            val m3SD = 1.9f
                            val m2SD = 2.0f
                            val m1SD = 2.2f
                            val median = 2.4f
                            val p1SD = 2.7f
                            val p2SD = 3.0f
                            val p3SD = 3.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 45.1f..45.5f -> {
                            val m3SD = 1.9f
                            val m2SD = 2.1f
                            val m1SD = 2.3f
                            val median = 2.5f
                            val p1SD = 2.8f
                            val p2SD = 3.1f
                            val p3SD = 3.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 45.6f..46.0f -> {
                            val m3SD = 2.0f
                            val m2SD = 2.2f
                            val m1SD = 2.4f
                            val median = 2.6f
                            val p1SD = 2.9f
                            val p2SD = 3.1f
                            val p3SD = 3.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 46.1f..46.5f -> {
                            val m3SD = 2.1f
                            val m2SD = 2.3f
                            val m1SD = 2.5f
                            val median = 2.7f
                            val p1SD = 3.0f
                            val p2SD = 3.2f
                            val p3SD = 3.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 46.6f..47.0f -> {
                            val m3SD = 2.1f
                            val m2SD = 2.3f
                            val m1SD = 2.5f
                            val median = 2.8f
                            val p1SD = 3.0f
                            val p2SD = 3.3f
                            val p3SD = 3.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 47.1f..47.5f -> {
                            val m3SD = 2.2f
                            val m2SD = 2.4f
                            val m1SD = 2.6f
                            val median = 2.9f
                            val p1SD = 3.1f
                            val p2SD = 3.4f
                            val p3SD = 3.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 47.6f..48.0f -> {
                            val m3SD = 2.3f
                            val m2SD = 2.5f
                            val m1SD = 2.7f
                            val median = 2.9f
                            val p1SD = 3.2f
                            val p2SD = 3.6f
                            val p3SD = 3.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 48.1f..48.5f -> {
                            val m3SD = 2.3f
                            val m2SD = 2.6f
                            val m1SD = 2.8f
                            val median = 3.0f
                            val p1SD = 3.3f
                            val p2SD = 3.7f
                            val p3SD = 4.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 48.6f..49.0f -> {
                            val m3SD = 2.4f
                            val m2SD = 2.6f
                            val m1SD = 2.9f
                            val median = 3.1f
                            val p1SD = 3.4f
                            val p2SD = 3.8f
                            val p3SD = 4.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 49.1f..49.5f -> {
                            val m3SD = 2.5f
                            val m2SD = 2.7f
                            val m1SD = 3.0f
                            val median = 3.2f
                            val p1SD = 3.5f
                            val p2SD = 3.9f
                            val p3SD = 4.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 49.6f..50.0f -> {
                            val m3SD = 2.6f
                            val m2SD = 2.8f
                            val m1SD = 3.0f
                            val median = 3.3f
                            val p1SD = 3.6f
                            val p2SD = 4.0f
                            val p3SD = 4.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 50.1f..50.5f -> {
                            val m3SD = 2.7f
                            val m2SD = 2.9f
                            val m1SD = 3.1f
                            val median = 3.4f
                            val p1SD = 3.8f
                            val p2SD = 4.1f
                            val p3SD = 4.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 50.6f..51.0f -> {
                            val m3SD = 2.7f
                            val m2SD = 3.0f
                            val m1SD = 3.2f
                            val median = 3.5f
                            val p1SD = 3.9f
                            val p2SD = 4.2f
                            val p3SD = 4.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 51.1f..51.5f -> {
                            val m3SD = 2.8f
                            val m2SD = 3.1f
                            val m1SD = 3.3f
                            val median = 3.6f
                            val p1SD = 4.0f
                            val p2SD = 4.4f
                            val p3SD = 4.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 51.6f..52.0f -> {
                            val m3SD = 2.9f
                            val m2SD = 3.2f
                            val m1SD = 3.5f
                            val median = 3.8f
                            val p1SD = 4.1f
                            val p2SD = 4.5f
                            val p3SD = 5.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 52.1f..52.5f -> {
                            val m3SD = 3.0f
                            val m2SD = 3.3f
                            val m1SD = 3.6f
                            val median = 3.9f
                            val p1SD = 4.2f
                            val p2SD = 4.6f
                            val p3SD = 5.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 52.6f..53.0f -> {
                            val m3SD = 3.1f
                            val m2SD = 3.4f
                            val m1SD = 3.7f
                            val median = 4.0f
                            val p1SD = 4.4f
                            val p2SD = 4.8f
                            val p3SD = 5.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 53.1f..53.5f -> {
                            val m3SD = 3.2f
                            val m2SD = 3.5f
                            val m1SD = 3.8f
                            val median = 4.1f
                            val p1SD = 4.5f
                            val p2SD = 4.9f
                            val p3SD = 5.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 53.6f..54.0f -> {
                            val m3SD = 3.3f
                            val m2SD = 3.6f
                            val m1SD = 3.9f
                            val median = 4.3f
                            val p1SD = 4.7f
                            val p2SD = 5.1f
                            val p3SD = 5.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 54.1f..54.5f -> {
                            val m3SD = 3.4f
                            val m2SD = 3.7f
                            val m1SD = 4.0f
                            val median = 4.4f
                            val p1SD = 4.8f
                            val p2SD = 5.3f
                            val p3SD = 5.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 54.6f..55.0f -> {
                            val m3SD = 3.6f
                            val m2SD = 3.8f
                            val m1SD = 4.2f
                            val median = 4.5f
                            val p1SD = 4.9f
                            val p2SD = 5.4f
                            val p3SD = 6.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 55.1f..55.5f -> {
                            val m3SD = 3.7f
                            val m2SD = 4.0f
                            val m1SD = 4.3f
                            val median = 4.7f
                            val p1SD = 5.1f
                            val p2SD = 5.6f
                            val p3SD = 6.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 55.6f..56.0f -> {
                            val m3SD = 3.8f
                            val m2SD = 4.1f
                            val m1SD = 4.4f
                            val median = 4.8f
                            val p1SD = 5.3f
                            val p2SD = 5.8f
                            val p3SD = 6.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 56.1f..56.5f -> {
                            val m3SD = 3.9f
                            val m2SD = 4.2f
                            val m1SD = 4.6f
                            val median = 5.0f
                            val p1SD = 5.4f
                            val p2SD = 5.9f
                            val p3SD = 6.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 56.6f..57.0f -> {
                            val m3SD = 4.0f
                            val m2SD = 4.3f
                            val m1SD = 4.7f
                            val median = 5.1f
                            val p1SD = 5.6f
                            val p2SD = 6.1f
                            val p3SD = 6.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 57.1f..57.5f -> {
                            val m3SD = 4.1f
                            val m2SD = 4.5f
                            val m1SD = 4.9f
                            val median = 5.3f
                            val p1SD = 5.7f
                            val p2SD = 6.3f
                            val p3SD = 6.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 57.6f..58.0f -> {
                            val m3SD = 4.3f
                            val m2SD = 4.6f
                            val m1SD = 5.0f
                            val median = 5.4f
                            val p1SD = 5.9f
                            val p2SD = 6.4f
                            val p3SD = 7.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 58.1f..58.5f -> {
                            val m3SD = 4.4f
                            val m2SD = 4.7f
                            val m1SD = 5.1f
                            val median = 5.6f
                            val p1SD = 6.1f
                            val p2SD = 6.6f
                            val p3SD = 7.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 58.6f..59.0f -> {
                            val m3SD = 4.5f
                            val m2SD = 4.8f
                            val m1SD = 5.3f
                            val median = 5.7f
                            val p1SD = 6.2f
                            val p2SD = 6.8f
                            val p3SD = 7.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 59.1f..59.5f -> {
                            val m3SD = 4.6f
                            val m2SD = 5.0f
                            val m1SD = 5.4f
                            val median = 5.9f
                            val p1SD = 6.4f
                            val p2SD = 7.0f
                            val p3SD = 7.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 59.6f..60.0f -> {
                            val m3SD = 4.7f
                            val m2SD = 5.1f
                            val m1SD = 5.5f
                            val median = 6.0f
                            val p1SD = 6.5f
                            val p2SD = 7.1f
                            val p3SD = 7.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 60.1f..60.5f -> {
                            val m3SD = 4.8f
                            val m2SD = 5.2f
                            val m1SD = 5.6f
                            val median = 6.1f
                            val p1SD = 6.7f
                            val p2SD = 7.3f
                            val p3SD = 8.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 60.6f..61.0f -> {
                            val m3SD = 4.9f
                            val m2SD = 5.3f
                            val m1SD = 5.8f
                            val median = 6.3f
                            val p1SD = 6.8f
                            val p2SD = 7.4f
                            val p3SD = 8.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 61.1f..61.5f -> {
                            val m3SD = 5.0f
                            val m2SD = 5.4f
                            val m1SD = 5.9f
                            val median = 6.4f
                            val p1SD = 7.0f
                            val p2SD = 7.6f
                            val p3SD = 8.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 61.6f..62.0f -> {
                            val m3SD = 5.1f
                            val m2SD = 5.6f
                            val m1SD = 6.0f
                            val median = 6.5f
                            val p1SD = 7.1f
                            val p2SD = 7.7f
                            val p3SD = 8.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 62.1f..62.5f -> {
                            val m3SD = 5.2f
                            val m2SD = 5.7f
                            val m1SD = 6.1f
                            val median = 6.7f
                            val p1SD = 7.2f
                            val p2SD = 7.9f
                            val p3SD = 8.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 62.6f..63.0f -> {
                            val m3SD = 5.3f
                            val m2SD = 5.8f
                            val m1SD = 6.2f
                            val median = 6.8f
                            val p1SD = 7.4f
                            val p2SD = 8.0f
                            val p3SD = 8.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 63.1f..63.5f -> {
                            val m3SD = 5.4f
                            val m2SD = 5.9f
                            val m1SD = 6.4f
                            val median = 6.9f
                            val p1SD = 7.5f
                            val p2SD = 8.2f
                            val p3SD = 8.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 63.6f..64.0f -> {
                            val m3SD = 5.5f
                            val m2SD = 6.0f
                            val m1SD = 6.5f
                            val median = 7.0f
                            val p1SD = 7.6f
                            val p2SD = 8.3f
                            val p3SD = 9.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 64.1f..64.5f -> {
                            val m3SD = 5.6f
                            val m2SD = 6.1f
                            val m1SD = 6.6f
                            val median = 7.1f
                            val p1SD = 7.8f
                            val p2SD = 8.5f
                            val p3SD = 9.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 64.6f..65.0f -> {
                            val m3SD = 5.7f
                            val m2SD = 6.2f
                            val m1SD = 6.7f
                            val median = 7.3f
                            val p1SD = 7.9f
                            val p2SD = 8.6f
                            val p3SD = 9.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.1f..65.5f -> {
                            val m3SD = 5.8f
                            val m2SD = 6.3f
                            val m1SD = 6.8f
                            val median = 7.4f
                            val p1SD = 8.0f
                            val p2SD = 8.7f
                            val p3SD = 9.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.6f..66.0f -> {
                            val m3SD = 5.9f
                            val m2SD = 6.4f
                            val m1SD = 6.9f
                            val median = 7.5f
                            val p1SD = 8.2f
                            val p2SD = 8.9f
                            val p3SD = 9.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.1f..66.5f -> {
                            val m3SD = 6.0f
                            val m2SD = 6.5f
                            val m1SD = 7.0f
                            val median = 7.6f
                            val p1SD = 8.3f
                            val p2SD = 9.0f
                            val p3SD = 9.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.6f..67.0f -> {
                            val m3SD = 6.1f
                            val m2SD = 6.6f
                            val m1SD = 7.1f
                            val median = 7.7f
                            val p1SD = 8.4f
                            val p2SD = 9.2f
                            val p3SD = 10.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.1f..67.5f -> {
                            val m3SD = 6.2f
                            val m2SD = 6.7f
                            val m1SD = 7.2f
                            val median = 7.9f
                            val p1SD = 8.5f
                            val p2SD = 9.3f
                            val p3SD = 10.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.6f..68.0f -> {
                            val m3SD = 6.3f
                            val m2SD = 6.8f
                            val m1SD = 7.3f
                            val median = 8.0f
                            val p1SD = 8.7f
                            val p2SD = 9.4f
                            val p3SD = 10.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.1f..68.5f -> {
                            val m3SD = 6.4f
                            val m2SD = 6.9f
                            val m1SD = 7.5f
                            val median = 8.1f
                            val p1SD = 8.8f
                            val p2SD = 9.6f
                            val p3SD = 10.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.6f..69.0f -> {
                            val m3SD = 6.5f
                            val m2SD = 7.0f
                            val m1SD = 7.6f
                            val median = 8.2f
                            val p1SD = 8.9f
                            val p2SD = 9.7f
                            val p3SD = 10.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.1f..69.5f -> {
                            val m3SD = 6.6f
                            val m2SD = 7.1f
                            val m1SD = 7.7f
                            val median = 8.3f
                            val p1SD = 9.0f
                            val p2SD = 9.8f
                            val p3SD = 10.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.6f..70.0f -> {
                            val m3SD = 6.6f
                            val m2SD = 7.2f
                            val m1SD = 7.8f
                            val median = 8.4f
                            val p1SD = 9.2f
                            val p2SD = 10.0f
                            val p3SD = 10.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.1f..70.5f -> {
                            val m3SD = 6.7f
                            val m2SD = 7.3f
                            val m1SD = 7.9f
                            val median = 8.5f
                            val p1SD = 9.3f
                            val p2SD = 10.1f
                            val p3SD = 11.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.6f..71.0f -> {
                            val m3SD = 6.8f
                            val m2SD = 7.4f
                            val m1SD = 8.0f
                            val median = 8.6f
                            val p1SD = 9.4f
                            val p2SD = 10.2f
                            val p3SD = 11.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.1f..71.5f -> {
                            val m3SD = 6.9f
                            val m2SD = 7.5f
                            val m1SD = 8.1f
                            val median = 8.8f
                            val p1SD = 9.5f
                            val p2SD = 10.4f
                            val p3SD = 11.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.6f..72.0f -> {
                            val m3SD = 7.0f
                            val m2SD = 7.6f
                            val m1SD = 8.2f
                            val median = 8.9f
                            val p1SD = 9.6f
                            val p2SD = 10.5f
                            val p3SD = 11.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.1f..72.5f -> {
                            val m3SD = 7.1f
                            val m2SD = 7.6f
                            val m1SD = 8.3f
                            val median = 9.0f
                            val p1SD = 9.8f
                            val p2SD = 10.6f
                            val p3SD = 11.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.6f..73.0f -> {
                            val m3SD = 7.2f
                            val m2SD = 7.7f
                            val m1SD = 8.4f
                            val median = 9.1f
                            val p1SD = 9.9f
                            val p2SD = 10.8f
                            val p3SD = 11.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.1f..73.5f -> {
                            val m3SD = 7.2f
                            val m2SD = 7.8f
                            val m1SD = 8.5f
                            val median = 9.2f
                            val p1SD = 10.0f
                            val p2SD = 10.9f
                            val p3SD = 11.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.6f..74.0f -> {
                            val m3SD = 7.3f
                            val m2SD = 7.9f
                            val m1SD = 8.6f
                            val median = 9.3f
                            val p1SD = 10.1f
                            val p2SD = 11.0f
                            val p3SD = 12.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.1f..74.5f -> {
                            val m3SD = 7.4f
                            val m2SD = 8.0f
                            val m1SD = 8.7f
                            val median = 9.4f
                            val p1SD = 10.2f
                            val p2SD = 11.2f
                            val p3SD = 12.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.6f..75.0f -> {
                            val m3SD = 7.5f
                            val m2SD = 8.1f
                            val m1SD = 8.8f
                            val median = 9.5f
                            val p1SD = 10.3f
                            val p2SD = 11.3f
                            val p3SD = 12.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.1f..75.5f -> {
                            val m3SD = 7.6f
                            val m2SD = 8.2f
                            val m1SD = 8.8f
                            val median = 9.6f
                            val p1SD = 10.4f
                            val p2SD = 11.4f
                            val p3SD = 12.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.6f..76.0f -> {
                            val m3SD = 7.6f
                            val m2SD = 8.3f
                            val m1SD = 8.9f
                            val median = 9.7f
                            val p1SD = 10.6f
                            val p2SD = 11.5f
                            val p3SD = 12.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.1f..76.5f -> {
                            val m3SD = 7.7f
                            val m2SD = 8.3f
                            val m1SD = 9.0f
                            val median = 9.8f
                            val p1SD = 10.7f
                            val p2SD = 11.6f
                            val p3SD = 12.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.6f..77.0f -> {
                            val m3SD = 7.8f
                            val m2SD = 8.4f
                            val m1SD = 9.1f
                            val median = 9.9f
                            val p1SD = 10.8f
                            val p2SD = 11.7f
                            val p3SD = 12.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.1f..77.5f -> {
                            val m3SD = 7.9f
                            val m2SD = 8.5f
                            val m1SD = 9.2f
                            val median = 10.0f
                            val p1SD = 10.9f
                            val p2SD = 11.9f
                            val p3SD = 13.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.6f..78.0f -> {
                            val m3SD = 7.9f
                            val m2SD = 8.6f
                            val m1SD = 9.3f
                            val median = 10.1f
                            val p1SD = 11.0f
                            val p2SD = 12.0f
                            val p3SD = 13.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.1f..78.5f -> {
                            val m3SD = 8.0f
                            val m2SD = 8.7f
                            val m1SD = 9.4f
                            val median = 10.2f
                            val p1SD = 11.1f
                            val p2SD = 12.1f
                            val p3SD = 13.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.6f..79.0f -> {
                            val m3SD = 8.1f
                            val m2SD = 8.7f
                            val m1SD = 9.5f
                            val median = 10.3f
                            val p1SD = 11.2f
                            val p2SD = 12.2f
                            val p3SD = 13.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.1f..79.5f -> {
                            val m3SD = 8.2f
                            val m2SD = 8.8f
                            val m1SD = 9.5f
                            val median = 10.4f
                            val p1SD = 11.3f
                            val p2SD = 12.3f
                            val p3SD = 13.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.6f..80.0f -> {
                            val m3SD = 8.2f
                            val m2SD = 8.9f
                            val m1SD = 9.6f
                            val median = 10.4f
                            val p1SD = 11.4f
                            val p2SD = 12.4f
                            val p3SD = 13.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.1f..80.5f -> {
                            val m3SD = 8.3f
                            val m2SD = 9.0f
                            val m1SD = 9.7f
                            val median = 10.5f
                            val p1SD = 11.5f
                            val p2SD = 12.5f
                            val p3SD = 13.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.6f..81.0f -> {
                            val m3SD = 8.4f
                            val m2SD = 9.1f
                            val m1SD = 9.8f
                            val median = 10.6f
                            val p1SD = 11.6f
                            val p2SD = 12.6f
                            val p3SD = 13.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.1f..81.5f -> {
                            val m3SD = 8.5f
                            val m2SD = 9.1f
                            val m1SD = 9.9f
                            val median = 10.7f
                            val p1SD = 11.7f
                            val p2SD = 12.7f
                            val p3SD = 13.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.6f..82.0f -> {
                            val m3SD = 8.5f
                            val m2SD = 9.2f
                            val m1SD = 10.0f
                            val median = 10.8f
                            val p1SD = 11.8f
                            val p2SD = 12.8f
                            val p3SD = 13.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.1f..82.5f -> {
                            val m3SD = 8.6f
                            val m2SD = 9.3f
                            val m1SD = 10.1f
                            val median = 10.9f
                            val p1SD = 11.9f
                            val p2SD = 13.0f
                            val p3SD = 14.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.6f..83.0f -> {
                            val m3SD = 8.7f
                            val m2SD = 9.4f
                            val m1SD = 10.2f
                            val median = 11.0f
                            val p1SD = 12.0f
                            val p2SD = 13.1f
                            val p3SD = 14.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.1f..83.5f -> {
                            val m3SD = 8.8f
                            val m2SD = 9.5f
                            val m1SD = 10.3f
                            val median = 11.2f
                            val p1SD = 12.1f
                            val p2SD = 13.2f
                            val p3SD = 14.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.6f..84.0f -> {
                            val m3SD = 8.9f
                            val m2SD = 9.6f
                            val m1SD = 10.4f
                            val median = 11.3f
                            val p1SD = 12.2f
                            val p2SD = 13.3f
                            val p3SD = 14.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.1f..84.5f -> {
                            val m3SD = 9.0f
                            val m2SD = 9.7f
                            val m1SD = 10.5f
                            val median = 11.4f
                            val p1SD = 12.4f
                            val p2SD = 13.5f
                            val p3SD = 14.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.6f..85.0f -> {
                            val m3SD = 9.1f
                            val m2SD = 9.8f
                            val m1SD = 10.6f
                            val median = 11.5f
                            val p1SD = 12.5f
                            val p2SD = 13.6f
                            val p3SD = 14.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.1f..85.5f -> {
                            val m3SD = 9.2f
                            val m2SD = 9.9f
                            val m1SD = 10.7f
                            val median = 11.6f
                            val p1SD = 12.6f
                            val p2SD = 13.7f
                            val p3SD = 15.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.6f..86.0f -> {
                            val m3SD = 9.3f
                            val m2SD = 10.0f
                            val m1SD = 10.8f
                            val median = 11.7f
                            val p1SD = 12.8f
                            val p2SD = 13.9f
                            val p3SD = 15.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.1f..86.5f -> {
                            val m3SD = 9.4f
                            val m2SD = 10.1f
                            val m1SD = 11.0f
                            val median = 11.9f
                            val p1SD = 12.9f
                            val p2SD = 14.0f
                            val p3SD = 15.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.6f..87.0f -> {
                            val m3SD = 9.5f
                            val m2SD = 10.2f
                            val m1SD = 11.1f
                            val median = 12.0f
                            val p1SD = 13.0f
                            val p2SD = 14.2f
                            val p3SD = 15.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.1f..87.5f -> {
                            val m3SD = 9.6f
                            val m2SD = 10.4f
                            val m1SD = 11.2f
                            val median = 12.1f
                            val p1SD = 13.2f
                            val p2SD = 14.3f
                            val p3SD = 15.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.6f..88.0f -> {
                            val m3SD = 9.7f
                            val m2SD = 10.5f
                            val m1SD = 11.3f
                            val median = 12.2f
                            val p1SD = 13.3f
                            val p2SD = 14.5f
                            val p3SD = 15.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.1f..88.5f -> {
                            val m3SD = 9.8f
                            val m2SD = 10.6f
                            val m1SD = 11.4f
                            val median = 12.4f
                            val p1SD = 13.4f
                            val p2SD = 14.6f
                            val p3SD = 15.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.6f..89.0f -> {
                            val m3SD = 9.9f
                            val m2SD = 10.7f
                            val m1SD = 11.5f
                            val median = 12.5f
                            val p1SD = 13.5f
                            val p2SD = 14.7f
                            val p3SD = 16.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.1f..89.5f -> {
                            val m3SD = 10.0f
                            val m2SD = 10.8f
                            val m1SD = 11.6f
                            val median = 12.6f
                            val p1SD = 13.7f
                            val p2SD = 14.9f
                            val p3SD = 16.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.6f..90.0f -> {
                            val m3SD = 10.1f
                            val m2SD = 10.9f
                            val m1SD = 11.8f
                            val median = 12.7f
                            val p1SD = 13.8f
                            val p2SD = 15.0f
                            val p3SD = 16.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.1f..90.5f -> {
                            val m3SD = 10.2f
                            val m2SD = 11.0f
                            val m1SD = 11.9f
                            val median = 12.8f
                            val p1SD = 13.9f
                            val p2SD = 15.1f
                            val p3SD = 16.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.6f..91.0f -> {
                            val m3SD = 10.3f
                            val m2SD = 11.1f
                            val m1SD = 12.0f
                            val median = 13.0f
                            val p1SD = 14.1f
                            val p2SD = 15.3f
                            val p3SD = 16.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.1f..91.5f -> {
                            val m3SD = 10.4f
                            val m2SD = 11.2f
                            val m1SD = 12.1f
                            val median = 13.1f
                            val p1SD = 14.2f
                            val p2SD = 15.4f
                            val p3SD = 16.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.6f..92.0f -> {
                            val m3SD = 10.5f
                            val m2SD = 11.3f
                            val m1SD = 12.2f
                            val median = 13.2f
                            val p1SD = 14.3f
                            val p2SD = 15.6f
                            val p3SD = 17.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.1f..92.5f -> {
                            val m3SD = 10.6f
                            val m2SD = 11.4f
                            val m1SD = 12.3f
                            val median = 13.3f
                            val p1SD = 14.4f
                            val p2SD = 15.7f
                            val p3SD = 17.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.6f..93.0f -> {
                            val m3SD = 10.7f
                            val m2SD = 11.5f
                            val m1SD = 12.4f
                            val median = 13.4f
                            val p1SD = 14.6f
                            val p2SD = 15.8f
                            val p3SD = 17.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.1f..93.5f -> {
                            val m3SD = 10.7f
                            val m2SD = 11.6f
                            val m1SD = 12.5f
                            val median = 13.5f
                            val p1SD = 14.7f
                            val p2SD = 16.0f
                            val p3SD = 17.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.6f..94.0f -> {
                            val m3SD = 10.8f
                            val m2SD = 11.7f
                            val m1SD = 12.6f
                            val median = 13.7f
                            val p1SD = 14.8f
                            val p2SD = 16.1f
                            val p3SD = 17.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.1f..94.5f -> {
                            val m3SD = 10.9f
                            val m2SD = 11.8f
                            val m1SD = 12.7f
                            val median = 13.8f
                            val p1SD = 14.9f
                            val p2SD = 16.3f
                            val p3SD = 17.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.6f..95.0f -> {
                            val m3SD = 11.0f
                            val m2SD = 11.9f
                            val m1SD = 12.8f
                            val median = 13.9f
                            val p1SD = 15.1f
                            val p2SD = 16.4f
                            val p3SD = 17.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.1f..95.5f -> {
                            val m3SD = 11.1f
                            val m2SD = 12.0f
                            val m1SD = 12.9f
                            val median = 14.0f
                            val p1SD = 15.2f
                            val p2SD = 16.5f
                            val p3SD = 18.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.6f..96.0f -> {
                            val m3SD = 11.2f
                            val m2SD = 12.1f
                            val m1SD = 13.1f
                            val median = 14.1f
                            val p1SD = 15.3f
                            val p2SD = 16.7f
                            val p3SD = 18.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.1f..96.5f -> {
                            val m3SD = 11.3f
                            val m2SD = 12.2f
                            val m1SD = 13.2f
                            val median = 14.3f
                            val p1SD = 15.5f
                            val p2SD = 16.8f
                            val p3SD = 18.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.6f..97.0f -> {
                            val m3SD = 11.4f
                            val m2SD = 12.3f
                            val m1SD = 13.3f
                            val median = 14.4f
                            val p1SD = 15.6f
                            val p2SD = 17.0f
                            val p3SD = 18.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.1f..97.5f -> {
                            val m3SD = 11.5f
                            val m2SD = 12.4f
                            val m1SD = 13.4f
                            val median = 14.5f
                            val p1SD = 15.7f
                            val p2SD = 17.1f
                            val p3SD = 18.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.6f..98.0f -> {
                            val m3SD = 11.6f
                            val m2SD = 12.5f
                            val m1SD = 13.5f
                            val median = 14.6f
                            val p1SD = 15.9f
                            val p2SD = 17.3f
                            val p3SD = 18.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.1f..98.5f -> {
                            val m3SD = 11.7f
                            val m2SD = 12.6f
                            val m1SD = 13.6f
                            val median = 14.8f
                            val p1SD = 16.0f
                            val p2SD = 17.5f
                            val p3SD = 19.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.6f..99.0f -> {
                            val m3SD = 11.8f
                            val m2SD = 12.7f
                            val m1SD = 13.7f
                            val median = 14.9f
                            val p1SD = 16.2f
                            val p2SD = 17.6f
                            val p3SD = 19.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.1f..99.5f -> {
                            val m3SD = 11.9f
                            val m2SD = 12.8f
                            val m1SD = 13.9f
                            val median = 15.0f
                            val p1SD = 16.3f
                            val p2SD = 17.8f
                            val p3SD = 19.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.6f..100.0f -> {
                            val m3SD = 12.0f
                            val m2SD = 12.9f
                            val m1SD = 14.0f
                            val median = 15.2f
                            val p1SD = 16.5f
                            val p2SD = 18.0f
                            val p3SD = 19.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.1f..100.5f -> {
                            val m3SD = 12.1f
                            val m2SD = 13.0f
                            val m1SD = 14.1f
                            val median = 15.3f
                            val p1SD = 16.6f
                            val p2SD = 18.1f
                            val p3SD = 19.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.6f..101.0f -> {
                            val m3SD = 12.2f
                            val m2SD = 13.2f
                            val m1SD = 14.2f
                            val median = 15.4f
                            val p1SD = 16.8f
                            val p2SD = 18.3f
                            val p3SD = 20.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.1f..101.5f -> {
                            val m3SD = 12.3f
                            val m2SD = 13.3f
                            val m1SD = 14.4f
                            val median = 15.6f
                            val p1SD = 16.9f
                            val p2SD = 18.5f
                            val p3SD = 20.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.6f..102.0f -> {
                            val m3SD = 12.4f
                            val m2SD = 13.4f
                            val m1SD = 14.5f
                            val median = 15.7f
                            val p1SD = 17.1f
                            val p2SD = 18.7f
                            val p3SD = 20.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.1f..102.5f -> {
                            val m3SD = 12.5f
                            val m2SD = 13.5f
                            val m1SD = 14.6f
                            val median = 15.9f
                            val p1SD = 17.3f
                            val p2SD = 18.8f
                            val p3SD = 20.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.6f..103.0f -> {
                            val m3SD = 12.6f
                            val m2SD = 13.6f
                            val m1SD = 14.8f
                            val median = 16.0f
                            val p1SD = 17.4f
                            val p2SD = 19.0f
                            val p3SD = 20.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.1f..103.5f -> {
                            val m3SD = 12.7f
                            val m2SD = 13.7f
                            val m1SD = 14.9f
                            val median = 16.2f
                            val p1SD = 17.6f
                            val p2SD = 19.2f
                            val p3SD = 21.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.6f..104.0f -> {
                            val m3SD = 12.8f
                            val m2SD = 13.9f
                            val m1SD = 15.0f
                            val median = 16.3f
                            val p1SD = 17.8f
                            val p2SD = 19.4f
                            val p3SD = 21.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.1f..104.5f -> {
                            val m3SD = 12.9f
                            val m2SD = 14.0f
                            val m1SD = 15.2f
                            val median = 16.5f
                            val p1SD = 17.9f
                            val p2SD = 19.6f
                            val p3SD = 21.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.6f..105.0f -> {
                            val m3SD = 13.0f
                            val m2SD = 14.1f
                            val m1SD = 15.3f
                            val median = 16.6f
                            val p1SD = 18.1f
                            val p2SD = 19.8f
                            val p3SD = 21.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.1f..105.5f -> {
                            val m3SD = 13.2f
                            val m2SD = 14.2f
                            val m1SD = 15.4f
                            val median = 16.8f
                            val p1SD = 18.3f
                            val p2SD = 20.0f
                            val p3SD = 21.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.6f..106.0f -> {
                            val m3SD = 13.3f
                            val m2SD = 14.4f
                            val m1SD = 15.6f
                            val median = 16.9f
                            val p1SD = 18.5f
                            val p2SD = 20.2f
                            val p3SD = 22.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.1f..106.5f -> {
                            val m3SD = 13.4f
                            val m2SD = 14.5f
                            val m1SD = 15.7f
                            val median = 17.1f
                            val p1SD = 18.6f
                            val p2SD = 20.4f
                            val p3SD = 22.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.6f..107.0f -> {
                            val m3SD = 13.5f
                            val m2SD = 14.6f
                            val m1SD = 15.9f
                            val median = 17.3f
                            val p1SD = 18.8f
                            val p2SD = 20.6f
                            val p3SD = 22.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.1f..107.5f -> {
                            val m3SD = 13.6f
                            val m2SD = 14.7f
                            val m1SD = 16.0f
                            val median = 17.4f
                            val p1SD = 19.0f
                            val p2SD = 20.8f
                            val p3SD = 22.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.6f..108.0f -> {
                            val m3SD = 13.7f
                            val m2SD = 14.9f
                            val m1SD = 16.2f
                            val median = 17.6f
                            val p1SD = 19.2f
                            val p2SD = 21.0f
                            val p3SD = 23.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.1f..108.5f -> {
                            val m3SD = 13.8f
                            val m2SD = 15.0f
                            val m1SD = 16.3f
                            val median = 17.8f
                            val p1SD = 19.4f
                            val p2SD = 21.2f
                            val p3SD = 23.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.6f..109.0f -> {
                            val m3SD = 14.0f
                            val m2SD = 15.1f
                            val m1SD = 16.5f
                            val median = 17.9f
                            val p1SD = 19.6f
                            val p2SD = 21.4f
                            val p3SD = 23.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.1f..109.5f -> {
                            val m3SD = 14.1f
                            val m2SD = 15.3f
                            val m1SD = 16.6f
                            val median = 18.1f
                            val p1SD = 19.8f
                            val p2SD = 21.7f
                            val p3SD = 23.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.6f..110.0f -> {
                            val m3SD = 14.2f
                            val m2SD = 15.4f
                            val m1SD = 16.8f
                            val median = 18.3f
                            val p1SD = 20.0f
                            val p2SD = 21.9f
                            val p3SD = 24.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        else -> {
                            "Tidak Dapat Dihitung"
                        }
                    }
                }

                in 25..60 -> {
                    when (height) {
                        in 0f..65.0f -> {
                            val m3SD = 5.9f
                            val m2SD = 6.3f
                            val m1SD = 6.9f
                            val median = 7.4f
                            val p1SD = 8.1f
                            val p2SD = 8.8f
                            val p3SD = 9.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.1f..65.5f -> {
                            val m3SD = 6.0f
                            val m2SD = 6.4f
                            val m1SD = 7.0f
                            val median = 7.6f
                            val p1SD = 8.2f
                            val p2SD = 8.9f
                            val p3SD = 9.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.6f..66.0f -> {
                            val m3SD = 6.1f
                            val m2SD = 6.5f
                            val m1SD = 7.1f
                            val median = 7.7f
                            val p1SD = 8.3f
                            val p2SD = 9.1f
                            val p3SD = 9.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.1f..66.5f -> {
                            val m3SD = 6.1f
                            val m2SD = 6.6f
                            val m1SD = 7.2f
                            val median = 7.8f
                            val p1SD = 8.5f
                            val p2SD = 9.2f
                            val p3SD = 10.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.6f..67.0f -> {
                            val m3SD = 6.2f
                            val m2SD = 6.7f
                            val m1SD = 7.3f
                            val median = 7.9f
                            val p1SD = 8.6f
                            val p2SD = 9.4f
                            val p3SD = 10.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.1f..67.5f -> {
                            val m3SD = 6.3f
                            val m2SD = 6.8f
                            val m1SD = 7.4f
                            val median = 8.0f
                            val p1SD = 8.7f
                            val p2SD = 9.5f
                            val p3SD = 10.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.6f..68.0f -> {
                            val m3SD = 6.4f
                            val m2SD = 6.9f
                            val m1SD = 7.5f
                            val median = 8.1f
                            val p1SD = 8.8f
                            val p2SD = 9.6f
                            val p3SD = 10.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.1f..68.5f -> {
                            val m3SD = 6.5f
                            val m2SD = 7.0f
                            val m1SD = 7.6f
                            val median = 8.2f
                            val p1SD = 9.0f
                            val p2SD = 9.8f
                            val p3SD = 10.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.6f..69.0f -> {
                            val m3SD = 6.6f
                            val m2SD = 7.1f
                            val m1SD = 7.7f
                            val median = 8.4f
                            val p1SD = 9.1f
                            val p2SD = 9.9f
                            val p3SD = 10.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.1f..69.5f -> {
                            val m3SD = 6.7f
                            val m2SD = 7.2f
                            val m1SD = 7.8f
                            val median = 8.5f
                            val p1SD = 9.2f
                            val p2SD = 10.0f
                            val p3SD = 11.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.6f..70.0f -> {
                            val m3SD = 6.8f
                            val m2SD = 7.3f
                            val m1SD = 7.9f
                            val median = 8.6f
                            val p1SD = 9.3f
                            val p2SD = 10.2f
                            val p3SD = 11.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.1f..70.5f -> {
                            val m3SD = 6.9f
                            val m2SD = 7.4f
                            val m1SD = 8.0f
                            val median = 8.7f
                            val p1SD = 9.5f
                            val p2SD = 10.3f
                            val p3SD = 11.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.6f..71.0f -> {
                            val m3SD = 6.9f
                            val m2SD = 7.5f
                            val m1SD = 8.1f
                            val median = 8.8f
                            val p1SD = 9.6f
                            val p2SD = 10.4f
                            val p3SD = 11.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.1f..71.5f -> {
                            val m3SD = 7.0f
                            val m2SD = 7.6f
                            val m1SD = 8.2f
                            val median = 8.9f
                            val p1SD = 9.7f
                            val p2SD = 10.6f
                            val p3SD = 11.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.6f..72.0f -> {
                            val m3SD = 7.1f
                            val m2SD = 7.7f
                            val m1SD = 8.3f
                            val median = 9.0f
                            val p1SD = 9.8f
                            val p2SD = 10.7f
                            val p3SD = 11.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.1f..72.5f -> {
                            val m3SD = 7.2f
                            val m2SD = 7.8f
                            val m1SD = 8.4f
                            val median = 9.1f
                            val p1SD = 9.9f
                            val p2SD = 10.8f
                            val p3SD = 11.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.6f..73.0f -> {
                            val m3SD = 7.3f
                            val m2SD = 7.9f
                            val m1SD = 8.5f
                            val median = 9.2f
                            val p1SD = 10.0f
                            val p2SD = 11.0f
                            val p3SD = 12.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.1f..73.5f -> {
                            val m3SD = 7.4f
                            val m2SD = 7.9f
                            val m1SD = 8.6f
                            val median = 9.3f
                            val p1SD = 10.2f
                            val p2SD = 11.1f
                            val p3SD = 12.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.6f..74.0f -> {
                            val m3SD = 7.4f
                            val m2SD = 8.0f
                            val m1SD = 8.7f
                            val median = 9.4f
                            val p1SD = 10.3f
                            val p2SD = 11.2f
                            val p3SD = 12.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.1f..74.5f -> {
                            val m3SD = 7.5f
                            val m2SD = 8.1f
                            val m1SD = 8.8f
                            val median = 9.5f
                            val p1SD = 10.4f
                            val p2SD = 11.3f
                            val p3SD = 12.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.6f..75.0f -> {
                            val m3SD = 7.6f
                            val m2SD = 8.2f
                            val m1SD = 8.9f
                            val median = 9.6f
                            val p1SD = 10.5f
                            val p2SD = 11.4f
                            val p3SD = 12.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.1f..75.5f -> {
                            val m3SD = 7.7f
                            val m2SD = 8.3f
                            val m1SD = 9.0f
                            val median = 9.7f
                            val p1SD = 10.6f
                            val p2SD = 11.6f
                            val p3SD = 12.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.6f..76.0f -> {
                            val m3SD = 7.8f
                            val m2SD = 8.4f
                            val m1SD = 9.1f
                            val median = 9.8f
                            val p1SD = 10.7f
                            val p2SD = 11.7f
                            val p3SD = 12.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.1f..76.5f -> {
                            val m3SD = 7.8f
                            val m2SD = 8.5f
                            val m1SD = 9.2f
                            val median = 9.9f
                            val p1SD = 10.8f
                            val p2SD = 11.8f
                            val p3SD = 12.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.6f..77.0f -> {
                            val m3SD = 7.9f
                            val m2SD = 8.6f
                            val m1SD = 9.2f
                            val median = 10.0f
                            val p1SD = 10.9f
                            val p2SD = 11.9f
                            val p3SD = 13.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.1f..77.5f -> {
                            val m3SD = 8.0f
                            val m2SD = 8.6f
                            val m1SD = 9.3f
                            val median = 10.1f
                            val p1SD = 11.0f
                            val p2SD = 12.0f
                            val p3SD = 13.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.6f..78.0f -> {
                            val m3SD = 8.0f
                            val m2SD = 8.7f
                            val m1SD = 9.4f
                            val median = 10.2f
                            val p1SD = 11.1f
                            val p2SD = 12.1f
                            val p3SD = 13.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.1f..78.5f -> {
                            val m3SD = 8.1f
                            val m2SD = 8.8f
                            val m1SD = 9.5f
                            val median = 10.3f
                            val p1SD = 11.2f
                            val p2SD = 12.2f
                            val p3SD = 13.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.6f..79.0f -> {
                            val m3SD = 8.2f
                            val m2SD = 8.8f
                            val m1SD = 9.6f
                            val median = 10.4f
                            val p1SD = 11.3f
                            val p2SD = 12.3f
                            val p3SD = 13.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.1f..79.5f -> {
                            val m3SD = 8.3f
                            val m2SD = 8.9f
                            val m1SD = 9.7f
                            val median = 10.5f
                            val p1SD = 11.4f
                            val p2SD = 12.4f
                            val p3SD = 13.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.6f..80.0f -> {
                            val m3SD = 8.3f
                            val m2SD = 9.0f
                            val m1SD = 9.7f
                            val median = 10.6f
                            val p1SD = 11.5f
                            val p2SD = 12.6f
                            val p3SD = 13.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.1f..80.5f -> {
                            val m3SD = 8.4f
                            val m2SD = 9.1f
                            val m1SD = 9.8f
                            val median = 10.7f
                            val p1SD = 11.6f
                            val p2SD = 12.7f
                            val p3SD = 13.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.6f..81.0f -> {
                            val m3SD = 8.5f
                            val m2SD = 9.2f
                            val m1SD = 9.9f
                            val median = 10.8f
                            val p1SD = 11.7f
                            val p2SD = 12.8f
                            val p3SD = 14.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.1f..81.5f -> {
                            val m3SD = 8.6f
                            val m2SD = 9.3f
                            val m1SD = 10.0f
                            val median = 10.9f
                            val p1SD = 11.8f
                            val p2SD = 12.9f
                            val p3SD = 14.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.6f..82.0f -> {
                            val m3SD = 8.7f
                            val m2SD = 9.3f
                            val m1SD = 10.1f
                            val median = 11.0f
                            val p1SD = 11.9f
                            val p2SD = 13.0f
                            val p3SD = 14.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.1f..82.5f -> {
                            val m3SD = 8.7f
                            val m2SD = 9.4f
                            val m1SD = 10.2f
                            val median = 11.1f
                            val p1SD = 12.1f
                            val p2SD = 13.1f
                            val p3SD = 14.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.6f..83.0f -> {
                            val m3SD = 8.8f
                            val m2SD = 9.5f
                            val m1SD = 10.3f
                            val median = 11.2f
                            val p1SD = 12.2f
                            val p2SD = 13.3f
                            val p3SD = 14.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.1f..83.5f -> {
                            val m3SD = 8.9f
                            val m2SD = 9.6f
                            val m1SD = 10.4f
                            val median = 11.3f
                            val p1SD = 12.3f
                            val p2SD = 13.4f
                            val p3SD = 14.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.6f..84.0f -> {
                            val m3SD = 9.0f
                            val m2SD = 9.7f
                            val m1SD = 10.5f
                            val median = 11.4f
                            val p1SD = 12.4f
                            val p2SD = 13.5f
                            val p3SD = 14.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.1f..84.5f -> {
                            val m3SD = 9.1f
                            val m2SD = 9.9f
                            val m1SD = 10.7f
                            val median = 11.5f
                            val p1SD = 12.5f
                            val p2SD = 13.7f
                            val p3SD = 14.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.6f..85.0f -> {
                            val m3SD = 9.2f
                            val m2SD = 10.0f
                            val m1SD = 10.8f
                            val median = 11.7f
                            val p1SD = 12.7f
                            val p2SD = 13.8f
                            val p3SD = 15.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.1f..85.5f -> {
                            val m3SD = 9.3f
                            val m2SD = 10.1f
                            val m1SD = 10.9f
                            val median = 11.8f
                            val p1SD = 12.8f
                            val p2SD = 13.9f
                            val p3SD = 15.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.6f..86.0f -> {
                            val m3SD = 9.4f
                            val m2SD = 10.2f
                            val m1SD = 11.0f
                            val median = 11.9f
                            val p1SD = 12.9f
                            val p2SD = 14.1f
                            val p3SD = 15.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.1f..86.5f -> {
                            val m3SD = 9.5f
                            val m2SD = 10.3f
                            val m1SD = 11.1f
                            val median = 12.0f
                            val p1SD = 13.1f
                            val p2SD = 14.2f
                            val p3SD = 15.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.6f..87.0f -> {
                            val m3SD = 9.6f
                            val m2SD = 10.4f
                            val m1SD = 11.2f
                            val median = 12.2f
                            val p1SD = 13.2f
                            val p2SD = 14.4f
                            val p3SD = 15.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.1f..87.5f -> {
                            val m3SD = 9.7f
                            val m2SD = 10.5f
                            val m1SD = 11.3f
                            val median = 12.3f
                            val p1SD = 13.3f
                            val p2SD = 14.5f
                            val p3SD = 15.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.6f..88.0f -> {
                            val m3SD = 9.8f
                            val m2SD = 10.6f
                            val m1SD = 11.5f
                            val median = 12.4f
                            val p1SD = 13.5f
                            val p2SD = 14.7f
                            val p3SD = 16.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.1f..88.5f -> {
                            val m3SD = 9.9f
                            val m2SD = 10.7f
                            val m1SD = 11.6f
                            val median = 12.5f
                            val p1SD = 13.6f
                            val p2SD = 14.8f
                            val p3SD = 16.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.6f..89.0f -> {
                            val m3SD = 10.0f
                            val m2SD = 10.8f
                            val m1SD = 11.7f
                            val median = 12.6f
                            val p1SD = 13.7f
                            val p2SD = 14.9f
                            val p3SD = 16.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.1f..89.5f -> {
                            val m3SD = 10.1f
                            val m2SD = 10.9f
                            val m1SD = 11.8f
                            val median = 12.8f
                            val p1SD = 13.9f
                            val p2SD = 15.1f
                            val p3SD = 16.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.6f..90.0f -> {
                            val m3SD = 10.2f
                            val m2SD = 11.0f
                            val m1SD = 11.9f
                            val median = 12.9f
                            val p1SD = 14.0f
                            val p2SD = 15.2f
                            val p3SD = 16.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.1f..90.5f -> {
                            val m3SD = 10.3f
                            val m2SD = 11.1f
                            val m1SD = 12.0f
                            val median = 13.0f
                            val p1SD = 14.1f
                            val p2SD = 15.3f
                            val p3SD = 16.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.6f..91.0f -> {
                            val m3SD = 10.4f
                            val m2SD = 11.2f
                            val m1SD = 12.1f
                            val median = 13.1f
                            val p1SD = 14.2f
                            val p2SD = 15.5f
                            val p3SD = 16.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.1f..91.5f -> {
                            val m3SD = 10.5f
                            val m2SD = 11.3f
                            val m1SD = 12.2f
                            val median = 13.2f
                            val p1SD = 14.4f
                            val p2SD = 15.6f
                            val p3SD = 17.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.6f..92.0f -> {
                            val m3SD = 10.6f
                            val m2SD = 11.4f
                            val m1SD = 12.3f
                            val median = 13.4f
                            val p1SD = 14.5f
                            val p2SD = 15.8f
                            val p3SD = 17.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.1f..92.5f -> {
                            val m3SD = 10.7f
                            val m2SD = 11.5f
                            val m1SD = 12.4f
                            val median = 13.5f
                            val p1SD = 14.6f
                            val p2SD = 15.9f
                            val p3SD = 17.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.6f..93.0f -> {
                            val m3SD = 10.8f
                            val m2SD = 11.6f
                            val m1SD = 12.6f
                            val median = 13.6f
                            val p1SD = 14.7f
                            val p2SD = 16.0f
                            val p3SD = 17.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.1f..93.5f -> {
                            val m3SD = 10.9f
                            val m2SD = 11.7f
                            val m1SD = 12.7f
                            val median = 13.7f
                            val p1SD = 14.9f
                            val p2SD = 16.2f
                            val p3SD = 17.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.6f..94.0f -> {
                            val m3SD = 11.0f
                            val m2SD = 11.8f
                            val m1SD = 12.8f
                            val median = 13.8f
                            val p1SD = 15.0f
                            val p2SD = 16.3f
                            val p3SD = 17.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.1f..94.5f -> {
                            val m3SD = 11.1f
                            val m2SD = 11.9f
                            val m1SD = 12.9f
                            val median = 13.9f
                            val p1SD = 15.1f
                            val p2SD = 16.5f
                            val p3SD = 17.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.6f..95.0f -> {
                            val m3SD = 11.2f
                            val m2SD = 12.0f
                            val m1SD = 13.0f
                            val median = 14.1f
                            val p1SD = 15.3f
                            val p2SD = 16.6f
                            val p3SD = 18.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.1f..95.5f -> {
                            val m3SD = 11.3f
                            val m2SD = 12.1f
                            val m1SD = 13.1f
                            val median = 14.2f
                            val p1SD = 15.4f
                            val p2SD = 16.7f
                            val p3SD = 18.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.6f..96.0f -> {
                            val m3SD = 11.3f
                            val m2SD = 12.2f
                            val m1SD = 13.2f
                            val median = 14.3f
                            val p1SD = 15.5f
                            val p2SD = 16.9f
                            val p3SD = 18.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.1f..96.5f -> {
                            val m3SD = 11.4f
                            val m2SD = 12.3f
                            val m1SD = 13.3f
                            val median = 14.4f
                            val p1SD = 15.7f
                            val p2SD = 17.0f
                            val p3SD = 18.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.6f..97.0f -> {
                            val m3SD = 11.5f
                            val m2SD = 12.4f
                            val m1SD = 13.4f
                            val median = 14.6f
                            val p1SD = 15.8f
                            val p2SD = 17.2f
                            val p3SD = 18.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.1f..97.5f -> {
                            val m3SD = 11.6f
                            val m2SD = 12.5f
                            val m1SD = 13.6f
                            val median = 14.7f
                            val p1SD = 15.9f
                            val p2SD = 17.3f
                            val p3SD = 18.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.6f..98.0f -> {
                            val m3SD = 11.7f
                            val m2SD = 12.6f
                            val m1SD = 13.7f
                            val median = 14.8f
                            val p1SD = 16.1f
                            val p2SD = 17.5f
                            val p3SD = 19.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.1f..98.5f -> {
                            val m3SD = 11.8f
                            val m2SD = 12.8f
                            val m1SD = 13.8f
                            val median = 14.9f
                            val p1SD = 16.2f
                            val p2SD = 17.7f
                            val p3SD = 19.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.6f..99.0f -> {
                            val m3SD = 11.9f
                            val m2SD = 12.9f
                            val m1SD = 13.9f
                            val median = 15.1f
                            val p1SD = 16.4f
                            val p2SD = 17.9f
                            val p3SD = 19.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.1f..99.5f -> {
                            val m3SD = 12.0f
                            val m2SD = 13.0f
                            val m1SD = 14.0f
                            val median = 15.2f
                            val p1SD = 16.5f
                            val p2SD = 18.0f
                            val p3SD = 19.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.6f..100.0f -> {
                            val m3SD = 12.1f
                            val m2SD = 13.1f
                            val m1SD = 14.2f
                            val median = 15.4f
                            val p1SD = 16.7f
                            val p2SD = 18.2f
                            val p3SD = 19.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.1f..100.5f -> {
                            val m3SD = 12.2f
                            val m2SD = 13.2f
                            val m1SD = 14.3f
                            val median = 15.5f
                            val p1SD = 16.9f
                            val p2SD = 18.4f
                            val p3SD = 20.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.6f..101.0f -> {
                            val m3SD = 12.3f
                            val m2SD = 13.3f
                            val m1SD = 14.4f
                            val median = 15.6f
                            val p1SD = 17.0f
                            val p2SD = 18.5f
                            val p3SD = 20.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.1f..101.5f -> {
                            val m3SD = 12.4f
                            val m2SD = 13.4f
                            val m1SD = 14.5f
                            val median = 15.8f
                            val p1SD = 17.2f
                            val p2SD = 18.7f
                            val p3SD = 20.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.6f..102.0f -> {
                            val m3SD = 12.5f
                            val m2SD = 13.6f
                            val m1SD = 14.7f
                            val median = 15.9f
                            val p1SD = 17.3f
                            val p2SD = 18.9f
                            val p3SD = 20.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.1f..102.5f -> {
                            val m3SD = 12.6f
                            val m2SD = 13.7f
                            val m1SD = 14.8f
                            val median = 16.1f
                            val p1SD = 17.5f
                            val p2SD = 19.1f
                            val p3SD = 20.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.6f..103.0f -> {
                            val m3SD = 12.8f
                            val m2SD = 13.8f
                            val m1SD = 14.9f
                            val median = 16.2f
                            val p1SD = 17.7f
                            val p2SD = 19.3f
                            val p3SD = 21.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.1f..103.5f -> {
                            val m3SD = 12.9f
                            val m2SD = 13.9f
                            val m1SD = 15.1f
                            val median = 16.4f
                            val p1SD = 17.8f
                            val p2SD = 19.5f
                            val p3SD = 21.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.6f..104.0f -> {
                            val m3SD = 13.0f
                            val m2SD = 14.0f
                            val m1SD = 15.2f
                            val median = 16.5f
                            val p1SD = 18.0f
                            val p2SD = 19.7f
                            val p3SD = 21.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.1f..104.5f -> {
                            val m3SD = 13.1f
                            val m2SD = 14.2f
                            val m1SD = 15.4f
                            val median = 16.7f
                            val p1SD = 18.2f
                            val p2SD = 19.9f
                            val p3SD = 21.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.6f..105.0f -> {
                            val m3SD = 13.2f
                            val m2SD = 14.3f
                            val m1SD = 15.5f
                            val median = 16.8f
                            val p1SD = 18.4f
                            val p2SD = 20.1f
                            val p3SD = 22.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.1f..105.5f -> {
                            val m3SD = 13.3f
                            val m2SD = 14.4f
                            val m1SD = 15.6f
                            val median = 17.0f
                            val p1SD = 18.5f
                            val p2SD = 20.3f
                            val p3SD = 22.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.6f..106.0f -> {
                            val m3SD = 13.4f
                            val m2SD = 14.5f
                            val m1SD = 15.8f
                            val median = 17.2f
                            val p1SD = 18.7f
                            val p2SD = 20.5f
                            val p3SD = 22.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.1f..106.5f -> {
                            val m3SD = 13.5f
                            val m2SD = 14.7f
                            val m1SD = 15.9f
                            val median = 17.3f
                            val p1SD = 18.9f
                            val p2SD = 20.7f
                            val p3SD = 22.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.6f..107.0f -> {
                            val m3SD = 13.7f
                            val m2SD = 14.8f
                            val m1SD = 16.1f
                            val median = 17.5f
                            val p1SD = 19.1f
                            val p2SD = 20.9f
                            val p3SD = 22.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.1f..107.5f -> {
                            val m3SD = 13.8f
                            val m2SD = 14.9f
                            val m1SD = 16.2f
                            val median = 17.7f
                            val p1SD = 19.3f
                            val p2SD = 21.1f
                            val p3SD = 23.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.6f..108.0f -> {
                            val m3SD = 13.9f
                            val m2SD = 15.1f
                            val m1SD = 16.4f
                            val median = 17.8f
                            val p1SD = 19.5f
                            val p2SD = 21.3f
                            val p3SD = 23.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.1f..108.5f -> {
                            val m3SD = 14.0f
                            val m2SD = 15.2f
                            val m1SD = 16.5f
                            val median = 18.0f
                            val p1SD = 19.7f
                            val p2SD = 21.5f
                            val p3SD = 23.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.6f..109.0f -> {
                            val m3SD = 14.1f
                            val m2SD = 15.3f
                            val m1SD = 16.7f
                            val median = 18.2f
                            val p1SD = 19.8f
                            val p2SD = 21.8f
                            val p3SD = 23.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.1f..109.5f -> {
                            val m3SD = 14.3f
                            val m2SD = 15.5f
                            val m1SD = 16.8f
                            val median = 18.3f
                            val p1SD = 20.0f
                            val p2SD = 22.0f
                            val p3SD = 24.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.6f..110.0f -> {
                            val m3SD = 14.4f
                            val m2SD = 15.6f
                            val m1SD = 17.0f
                            val median = 18.5f
                            val p1SD = 20.2f
                            val p2SD = 22.2f
                            val p3SD = 24.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 110.1f..110.5f -> {
                            val m3SD = 14.5f
                            val m2SD = 15.8f
                            val m1SD = 17.1f
                            val median = 18.7f
                            val p1SD = 20.4f
                            val p2SD = 22.4f
                            val p3SD = 24.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 110.6f..111.0f -> {
                            val m3SD = 14.6f
                            val m2SD = 15.9f
                            val m1SD = 17.3f
                            val median = 18.9f
                            val p1SD = 20.7f
                            val p2SD = 22.7f
                            val p3SD = 25.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 111.1f..111.5f -> {
                            val m3SD = 14.8f
                            val m2SD = 16.0f
                            val m1SD = 17.5f
                            val median = 19.1f
                            val p1SD = 20.9f
                            val p2SD = 22.9f
                            val p3SD = 25.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 111.6f..112.0f -> {
                            val m3SD = 14.9f
                            val m2SD = 16.2f
                            val m1SD = 17.6f
                            val median = 19.2f
                            val p1SD = 21.1f
                            val p2SD = 23.1f
                            val p3SD = 25.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 112.1f..112.5f -> {
                            val m3SD = 15.0f
                            val m2SD = 16.3f
                            val m1SD = 17.8f
                            val median = 19.4f
                            val p1SD = 21.3f
                            val p2SD = 23.4f
                            val p3SD = 25.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 112.6f..113.0f -> {
                            val m3SD = 15.2f
                            val m2SD = 16.5f
                            val m1SD = 18.0f
                            val median = 19.6f
                            val p1SD = 21.5f
                            val p2SD = 23.6f
                            val p3SD = 26.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 113.1f..113.5f -> {
                            val m3SD = 15.3f
                            val m2SD = 16.6f
                            val m1SD = 18.1f
                            val median = 19.8f
                            val p1SD = 21.7f
                            val p2SD = 23.9f
                            val p3SD = 26.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 113.6f..114.0f -> {
                            val m3SD = 15.4f
                            val m2SD = 16.8f
                            val m1SD = 18.3f
                            val median = 20.0f
                            val p1SD = 21.9f
                            val p2SD = 24.1f
                            val p3SD = 26.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 114.1f..114.5f -> {
                            val m3SD = 15.6f
                            val m2SD = 16.9f
                            val m1SD = 18.5f
                            val median = 20.2f
                            val p1SD = 22.1f
                            val p2SD = 24.4f
                            val p3SD = 26.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 114.6f..115.0f -> {
                            val m3SD = 15.7f
                            val m2SD = 17.1f
                            val m1SD = 18.6f
                            val median = 20.4f
                            val p1SD = 22.4f
                            val p2SD = 24.6f
                            val p3SD = 27.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 115.1f..115.5f -> {
                            val m3SD = 15.8f
                            val m2SD = 17.2f
                            val m1SD = 18.8f
                            val median = 20.6f
                            val p1SD = 22.6f
                            val p2SD = 24.9f
                            val p3SD = 27.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 115.6f..116.0f -> {
                            val m3SD = 16.0f
                            val m2SD = 17.4f
                            val m1SD = 19.0f
                            val median = 20.8f
                            val p1SD = 22.8f
                            val p2SD = 25.1f
                            val p3SD = 27.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 116.1f..116.5f -> {
                            val m3SD = 16.1f
                            val m2SD = 17.5f
                            val m1SD = 19.2f
                            val median = 21.0f
                            val p1SD = 23.0f
                            val p2SD = 25.4f
                            val p3SD = 28.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 116.6f..117.0f -> {
                            val m3SD = 16.2f
                            val m2SD = 17.7f
                            val m1SD = 19.3f
                            val median = 21.2f
                            val p1SD = 23.3f
                            val p2SD = 25.6f
                            val p3SD = 28.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 117.1f..117.5f -> {
                            val m3SD = 16.4f
                            val m2SD = 17.9f
                            val m1SD = 19.5f
                            val median = 21.4f
                            val p1SD = 23.5f
                            val p2SD = 25.9f
                            val p3SD = 28.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 117.6f..118.0f -> {
                            val m3SD = 16.5f
                            val m2SD = 18.0f
                            val m1SD = 19.7f
                            val median = 21.6f
                            val p1SD = 23.7f
                            val p2SD = 26.1f
                            val p3SD = 28.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 118.1f..118.5f -> {
                            val m3SD = 16.7f
                            val m2SD = 18.2f
                            val m1SD = 19.9f
                            val median = 21.8f
                            val p1SD = 23.9f
                            val p2SD = 26.4f
                            val p3SD = 29.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 118.6f..119.0f -> {
                            val m3SD = 16.8f
                            val m2SD = 18.3f
                            val m1SD = 20.0f
                            val median = 22.0f
                            val p1SD = 24.1f
                            val p2SD = 26.6f
                            val p3SD = 29.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 119.1f..119.5f -> {
                            val m3SD = 16.9f
                            val m2SD = 18.5f
                            val m1SD = 20.2f
                            val median = 22.2f
                            val p1SD = 24.4f
                            val p2SD = 26.9f
                            val p3SD = 29.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 119.6f..120.0f -> {
                            val m3SD = 17.1f
                            val m2SD = 18.6f
                            val m1SD = 20.4f
                            val median = 22.4f
                            val p1SD = 24.6f
                            val p2SD = 27.2f
                            val p3SD = 30.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        else -> {
                            "Tidak Dapat Dihitung"
                        }
                    }
                }

                else -> {
                    "Tidak Terdefinisi"
                }
            }
        }

        "Perempuan" -> {
            when (totalMonths(birthDate)) {
                in 0..24 -> {
                    when (height) {
                        in 0f..45.0f -> {
                            val m3SD = 1.9f
                            val m2SD = 2.1f
                            val m1SD = 2.3f
                            val median = 2.5f
                            val p1SD = 2.7f
                            val p2SD = 3.0f
                            val p3SD = 3.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 45.1f..45.5f -> {
                            val m3SD = 2.0f
                            val m2SD = 2.1f
                            val m1SD = 2.3f
                            val median = 2.5f
                            val p1SD = 2.8f
                            val p2SD = 3.1f
                            val p3SD = 3.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 45.6f..46.0f -> {
                            val m3SD = 2.0f
                            val m2SD = 2.2f
                            val m1SD = 2.4f
                            val median = 2.6f
                            val p1SD = 2.9f
                            val p2SD = 3.2f
                            val p3SD = 3.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 46.1f..46.5f -> {
                            val m3SD = 2.1f
                            val m2SD = 2.3f
                            val m1SD = 2.5f
                            val median = 2.7f
                            val p1SD = 3.0f
                            val p2SD = 3.3f
                            val p3SD = 3.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 46.6f..47.0f -> {
                            val m3SD = 2.2f
                            val m2SD = 2.4f
                            val m1SD = 2.6f
                            val median = 2.8f
                            val p1SD = 3.1f
                            val p2SD = 3.4f
                            val p3SD = 3.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 47.1f..47.5f -> {
                            val m3SD = 2.2f
                            val m2SD = 2.4f
                            val m1SD = 2.6f
                            val median = 2.9f
                            val p1SD = 3.2f
                            val p2SD = 3.5f
                            val p3SD = 3.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 47.6f..48.0f -> {
                            val m3SD = 2.3f
                            val m2SD = 2.5f
                            val m1SD = 2.7f
                            val median = 3.0f
                            val p1SD = 3.3f
                            val p2SD = 3.6f
                            val p3SD = 4.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 48.1f..48.5f -> {
                            val m3SD = 2.4f
                            val m2SD = 2.6f
                            val m1SD = 2.8f
                            val median = 3.1f
                            val p1SD = 3.4f
                            val p2SD = 3.7f
                            val p3SD = 4.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 48.6f..49.0f -> {
                            val m3SD = 2.4f
                            val m2SD = 2.6f
                            val m1SD = 2.9f
                            val median = 3.2f
                            val p1SD = 3.5f
                            val p2SD = 3.8f
                            val p3SD = 4.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 49.1f..49.5f -> {
                            val m3SD = 2.5f
                            val m2SD = 2.7f
                            val m1SD = 3.0f
                            val median = 3.3f
                            val p1SD = 3.6f
                            val p2SD = 3.9f
                            val p3SD = 4.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 49.6f..50.0f -> {
                            val m3SD = 2.6f
                            val m2SD = 2.8f
                            val m1SD = 3.1f
                            val median = 3.4f
                            val p1SD = 3.7f
                            val p2SD = 4.0f
                            val p3SD = 4.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 50.1f..50.5f -> {
                            val m3SD = 2.7f
                            val m2SD = 2.9f
                            val m1SD = 3.2f
                            val median = 3.5f
                            val p1SD = 3.8f
                            val p2SD = 4.2f
                            val p3SD = 4.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 50.6f..51.0f -> {
                            val m3SD = 2.8f
                            val m2SD = 3.0f
                            val m1SD = 3.3f
                            val median = 3.6f
                            val p1SD = 3.9f
                            val p2SD = 4.3f
                            val p3SD = 4.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 51.1f..51.5f -> {
                            val m3SD = 2.8f
                            val m2SD = 3.1f
                            val m1SD = 3.4f
                            val median = 3.7f
                            val p1SD = 4.0f
                            val p2SD = 4.4f
                            val p3SD = 4.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 51.6f..52.0f -> {
                            val m3SD = 2.9f
                            val m2SD = 3.2f
                            val m1SD = 3.5f
                            val median = 3.8f
                            val p1SD = 4.2f
                            val p2SD = 4.6f
                            val p3SD = 5.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 52.1f..52.5f -> {
                            val m3SD = 3.0f
                            val m2SD = 3.3f
                            val m1SD = 3.6f
                            val median = 3.9f
                            val p1SD = 4.3f
                            val p2SD = 4.7f
                            val p3SD = 5.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 52.6f..53.0f -> {
                            val m3SD = 3.1f
                            val m2SD = 3.4f
                            val m1SD = 3.7f
                            val median = 4.0f
                            val p1SD = 4.4f
                            val p2SD = 4.9f
                            val p3SD = 5.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 53.1f..53.5f -> {
                            val m3SD = 3.2f
                            val m2SD = 3.5f
                            val m1SD = 3.8f
                            val median = 4.2f
                            val p1SD = 4.6f
                            val p2SD = 5.0f
                            val p3SD = 5.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 53.6f..54.0f -> {
                            val m3SD = 3.3f
                            val m2SD = 3.6f
                            val m1SD = 3.9f
                            val median = 4.3f
                            val p1SD = 4.7f
                            val p2SD = 5.2f
                            val p3SD = 5.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 54.1f..54.5f -> {
                            val m3SD = 3.4f
                            val m2SD = 3.7f
                            val m1SD = 4.0f
                            val median = 4.4f
                            val p1SD = 4.8f
                            val p2SD = 5.3f
                            val p3SD = 5.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 54.6f..55.0f -> {
                            val m3SD = 3.5f
                            val m2SD = 3.8f
                            val m1SD = 4.2f
                            val median = 4.5f
                            val p1SD = 5.0f
                            val p2SD = 5.5f
                            val p3SD = 6.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 55.1f..55.5f -> {
                            val m3SD = 3.6f
                            val m2SD = 3.9f
                            val m1SD = 4.3f
                            val median = 4.7f
                            val p1SD = 5.1f
                            val p2SD = 5.7f
                            val p3SD = 6.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 55.6f..56.0f -> {
                            val m3SD = 3.7f
                            val m2SD = 4.0f
                            val m1SD = 4.4f
                            val median = 4.8f
                            val p1SD = 5.3f
                            val p2SD = 5.8f
                            val p3SD = 6.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 56.1f..56.5f -> {
                            val m3SD = 3.8f
                            val m2SD = 4.1f
                            val m1SD = 4.5f
                            val median = 5.0f
                            val p1SD = 5.4f
                            val p2SD = 6.0f
                            val p3SD = 6.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 56.6f..57.0f -> {
                            val m3SD = 3.9f
                            val m2SD = 4.3f
                            val m1SD = 4.6f
                            val median = 5.1f
                            val p1SD = 5.6f
                            val p2SD = 6.1f
                            val p3SD = 6.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 57.1f..57.5f -> {
                            val m3SD = 4.0f
                            val m2SD = 4.4f
                            val m1SD = 4.8f
                            val median = 5.2f
                            val p1SD = 5.7f
                            val p2SD = 6.3f
                            val p3SD = 7.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 57.6f..58.0f -> {
                            val m3SD = 4.1f
                            val m2SD = 4.5f
                            val m1SD = 4.9f
                            val median = 5.4f
                            val p1SD = 5.9f
                            val p2SD = 6.5f
                            val p3SD = 7.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 58.1f..58.5f -> {
                            val m3SD = 4.2f
                            val m2SD = 4.6f
                            val m1SD = 5.0f
                            val median = 5.5f
                            val p1SD = 6.0f
                            val p2SD = 6.6f
                            val p3SD = 7.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 58.6f..59.0f -> {
                            val m3SD = 4.3f
                            val m2SD = 4.7f
                            val m1SD = 5.1f
                            val median = 5.6f
                            val p1SD = 6.2f
                            val p2SD = 6.8f
                            val p3SD = 7.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 59.1f..59.5f -> {
                            val m3SD = 4.4f
                            val m2SD = 4.8f
                            val m1SD = 5.3f
                            val median = 5.7f
                            val p1SD = 6.3f
                            val p2SD = 6.9f
                            val p3SD = 7.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 59.6f..60.0f -> {
                            val m3SD = 4.5f
                            val m2SD = 4.9f
                            val m1SD = 5.4f
                            val median = 5.9f
                            val p1SD = 6.4f
                            val p2SD = 7.1f
                            val p3SD = 7.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 60.1f..60.5f -> {
                            val m3SD = 4.6f
                            val m2SD = 5.0f
                            val m1SD = 5.5f
                            val median = 6.0f
                            val p1SD = 6.6f
                            val p2SD = 7.3f
                            val p3SD = 8.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 60.6f..61.0f -> {
                            val m3SD = 4.7f
                            val m2SD = 5.1f
                            val m1SD = 5.6f
                            val median = 6.1f
                            val p1SD = 6.7f
                            val p2SD = 7.4f
                            val p3SD = 8.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 61.1f..61.5f -> {
                            val m3SD = 4.8f
                            val m2SD = 5.2f
                            val m1SD = 5.7f
                            val median = 6.3f
                            val p1SD = 6.9f
                            val p2SD = 7.6f
                            val p3SD = 8.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 61.6f..62.0f -> {
                            val m3SD = 4.9f
                            val m2SD = 5.3f
                            val m1SD = 5.8f
                            val median = 6.4f
                            val p1SD = 7.0f
                            val p2SD = 7.7f
                            val p3SD = 8.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 62.1f..62.5f -> {
                            val m3SD = 5.0f
                            val m2SD = 5.4f
                            val m1SD = 5.9f
                            val median = 6.5f
                            val p1SD = 7.1f
                            val p2SD = 7.8f
                            val p3SD = 8.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 62.6f..63.0f -> {
                            val m3SD = 5.1f
                            val m2SD = 5.5f
                            val m1SD = 6.0f
                            val median = 6.6f
                            val p1SD = 7.3f
                            val p2SD = 8.0f
                            val p3SD = 8.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 63.1f..63.5f -> {
                            val m3SD = 5.2f
                            val m2SD = 5.6f
                            val m1SD = 6.2f
                            val median = 6.7f
                            val p1SD = 7.4f
                            val p2SD = 8.1f
                            val p3SD = 9.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 63.6f..64.0f -> {
                            val m3SD = 5.3f
                            val m2SD = 5.7f
                            val m1SD = 6.3f
                            val median = 6.9f
                            val p1SD = 7.5f
                            val p2SD = 8.3f
                            val p3SD = 9.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 64.1f..64.5f -> {
                            val m3SD = 5.4f
                            val m2SD = 5.8f
                            val m1SD = 6.4f
                            val median = 7.0f
                            val p1SD = 7.6f
                            val p2SD = 8.4f
                            val p3SD = 9.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 64.6f..65.0f -> {
                            val m3SD = 5.5f
                            val m2SD = 5.9f
                            val m1SD = 6.5f
                            val median = 7.1f
                            val p1SD = 7.8f
                            val p2SD = 8.6f
                            val p3SD = 9.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.1f..65.5f -> {
                            val m3SD = 5.5f
                            val m2SD = 6.0f
                            val m1SD = 6.6f
                            val median = 7.2f
                            val p1SD = 7.9f
                            val p2SD = 8.7f
                            val p3SD = 9.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.6f..66.0f -> {
                            val m3SD = 5.6f
                            val m2SD = 6.1f
                            val m1SD = 6.7f
                            val median = 7.3f
                            val p1SD = 8.0f
                            val p2SD = 8.8f
                            val p3SD = 9.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.1f..66.5f -> {
                            val m3SD = 5.7f
                            val m2SD = 6.2f
                            val m1SD = 6.8f
                            val median = 7.4f
                            val p1SD = 8.1f
                            val p2SD = 9.0f
                            val p3SD = 9.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.6f..67.0f -> {
                            val m3SD = 5.8f
                            val m2SD = 6.3f
                            val m1SD = 6.9f
                            val median = 7.5f
                            val p1SD = 8.3f
                            val p2SD = 9.1f
                            val p3SD = 10.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.1f..67.5f -> {
                            val m3SD = 5.9f
                            val m2SD = 6.4f
                            val m1SD = 7.0f
                            val median = 7.6f
                            val p1SD = 8.4f
                            val p2SD = 9.2f
                            val p3SD = 10.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.6f..68.0f -> {
                            val m3SD = 6.0f
                            val m2SD = 6.5f
                            val m1SD = 7.1f
                            val median = 7.7f
                            val p1SD = 8.5f
                            val p2SD = 9.4f
                            val p3SD = 10.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.1f..68.5f -> {
                            val m3SD = 6.1f
                            val m2SD = 6.6f
                            val m1SD = 7.2f
                            val median = 7.9f
                            val p1SD = 8.6f
                            val p2SD = 9.5f
                            val p3SD = 10.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.6f..69.0f -> {
                            val m3SD = 6.1f
                            val m2SD = 6.7f
                            val m1SD = 7.3f
                            val median = 8.0f
                            val p1SD = 8.7f
                            val p2SD = 9.6f
                            val p3SD = 10.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.1f..69.5f -> {
                            val m3SD = 6.2f
                            val m2SD = 6.8f
                            val m1SD = 7.4f
                            val median = 8.1f
                            val p1SD = 8.8f
                            val p2SD = 9.7f
                            val p3SD = 10.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.6f..70.0f -> {
                            val m3SD = 6.3f
                            val m2SD = 6.9f
                            val m1SD = 7.5f
                            val median = 8.2f
                            val p1SD = 9.0f
                            val p2SD = 9.9f
                            val p3SD = 10.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.1f..70.5f -> {
                            val m3SD = 6.4f
                            val m2SD = 6.9f
                            val m1SD = 7.6f
                            val median = 8.3f
                            val p1SD = 9.1f
                            val p2SD = 10.0f
                            val p3SD = 11.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.6f..71.0f -> {
                            val m3SD = 6.5f
                            val m2SD = 7.0f
                            val m1SD = 7.7f
                            val median = 8.4f
                            val p1SD = 9.2f
                            val p2SD = 10.1f
                            val p3SD = 11.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.1f..71.5f -> {
                            val m3SD = 6.5f
                            val m2SD = 7.1f
                            val m1SD = 7.7f
                            val median = 8.5f
                            val p1SD = 9.3f
                            val p2SD = 10.2f
                            val p3SD = 11.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.6f..72.0f -> {
                            val m3SD = 6.6f
                            val m2SD = 7.2f
                            val m1SD = 7.8f
                            val median = 8.6f
                            val p1SD = 9.4f
                            val p2SD = 10.3f
                            val p3SD = 11.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.1f..72.5f -> {
                            val m3SD = 6.7f
                            val m2SD = 7.3f
                            val m1SD = 7.9f
                            val median = 8.7f
                            val p1SD = 9.5f
                            val p2SD = 10.5f
                            val p3SD = 11.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.6f..73.0f -> {
                            val m3SD = 6.8f
                            val m2SD = 7.4f
                            val m1SD = 8.0f
                            val median = 8.8f
                            val p1SD = 9.6f
                            val p2SD = 10.6f
                            val p3SD = 11.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.1f..73.5f -> {
                            val m3SD = 6.9f
                            val m2SD = 7.4f
                            val m1SD = 8.1f
                            val median = 8.9f
                            val p1SD = 9.7f
                            val p2SD = 10.7f
                            val p3SD = 11.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.6f..74.0f -> {
                            val m3SD = 6.9f
                            val m2SD = 7.5f
                            val m1SD = 8.2f
                            val median = 9.0f
                            val p1SD = 9.8f
                            val p2SD = 10.8f
                            val p3SD = 11.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.1f..74.5f -> {
                            val m3SD = 7.0f
                            val m2SD = 7.6f
                            val m1SD = 8.3f
                            val median = 9.1f
                            val p1SD = 9.9f
                            val p2SD = 10.9f
                            val p3SD = 12.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.6f..75.0f -> {
                            val m3SD = 7.1f
                            val m2SD = 7.7f
                            val m1SD = 8.4f
                            val median = 9.1f
                            val p1SD = 10.0f
                            val p2SD = 11.0f
                            val p3SD = 12.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.1f..75.5f -> {
                            val m3SD = 7.1f
                            val m2SD = 7.8f
                            val m1SD = 8.5f
                            val median = 9.2f
                            val p1SD = 10.1f
                            val p2SD = 11.1f
                            val p3SD = 12.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.6f..76.0f -> {
                            val m3SD = 7.2f
                            val m2SD = 7.8f
                            val m1SD = 8.5f
                            val median = 9.3f
                            val p1SD = 10.2f
                            val p2SD = 11.2f
                            val p3SD = 12.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.1f..76.5f -> {
                            val m3SD = 7.3f
                            val m2SD = 7.9f
                            val m1SD = 8.6f
                            val median = 9.4f
                            val p1SD = 10.3f
                            val p2SD = 11.4f
                            val p3SD = 12.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.6f..77.0f -> {
                            val m3SD = 7.4f
                            val m2SD = 8.0f
                            val m1SD = 8.7f
                            val median = 9.5f
                            val p1SD = 10.4f
                            val p2SD = 11.5f
                            val p3SD = 12.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.1f..77.5f -> {
                            val m3SD = 7.4f
                            val m2SD = 8.1f
                            val m1SD = 8.8f
                            val median = 9.6f
                            val p1SD = 10.5f
                            val p2SD = 11.6f
                            val p3SD = 12.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.6f..78.0f -> {
                            val m3SD = 7.5f
                            val m2SD = 8.2f
                            val m1SD = 8.9f
                            val median = 9.7f
                            val p1SD = 10.6f
                            val p2SD = 11.7f
                            val p3SD = 12.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.1f..78.5f -> {
                            val m3SD = 7.6f
                            val m2SD = 8.2f
                            val m1SD = 9.0f
                            val median = 9.8f
                            val p1SD = 10.7f
                            val p2SD = 11.8f
                            val p3SD = 13.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.6f..79.0f -> {
                            val m3SD = 7.7f
                            val m2SD = 8.3f
                            val m1SD = 9.1f
                            val median = 9.9f
                            val p1SD = 10.8f
                            val p2SD = 11.9f
                            val p3SD = 13.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.1f..79.5f -> {
                            val m3SD = 7.7f
                            val m2SD = 8.4f
                            val m1SD = 9.1f
                            val median = 10.0f
                            val p1SD = 10.9f
                            val p2SD = 12.0f
                            val p3SD = 13.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.6f..80.0f -> {
                            val m3SD = 7.8f
                            val m2SD = 8.5f
                            val m1SD = 9.2f
                            val median = 10.1f
                            val p1SD = 11.0f
                            val p2SD = 12.1f
                            val p3SD = 13.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.1f..80.5f -> {
                            val m3SD = 7.9f
                            val m2SD = 8.6f
                            val m1SD = 9.3f
                            val median = 10.2f
                            val p1SD = 11.2f
                            val p2SD = 12.3f
                            val p3SD = 13.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.6f..81.0f -> {
                            val m3SD = 8.0f
                            val m2SD = 8.7f
                            val m1SD = 9.4f
                            val median = 10.3f
                            val p1SD = 11.3f
                            val p2SD = 12.4f
                            val p3SD = 13.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.1f..81.5f -> {
                            val m3SD = 8.1f
                            val m2SD = 8.8f
                            val m1SD = 9.5f
                            val median = 10.4f
                            val p1SD = 11.4f
                            val p2SD = 12.5f
                            val p3SD = 13.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.6f..82.0f -> {
                            val m3SD = 8.1f
                            val m2SD = 8.8f
                            val m1SD = 9.6f
                            val median = 10.5f
                            val p1SD = 11.5f
                            val p2SD = 12.6f
                            val p3SD = 13.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.1f..82.5f -> {
                            val m3SD = 8.2f
                            val m2SD = 8.9f
                            val m1SD = 9.7f
                            val median = 10.6f
                            val p1SD = 11.6f
                            val p2SD = 12.8f
                            val p3SD = 14.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.6f..83.0f -> {
                            val m3SD = 8.3f
                            val m2SD = 9.0f
                            val m1SD = 9.8f
                            val median = 10.7f
                            val p1SD = 11.8f
                            val p2SD = 12.9f
                            val p3SD = 14.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.1f..83.5f -> {
                            val m3SD = 8.4f
                            val m2SD = 9.1f
                            val m1SD = 9.9f
                            val median = 10.9f
                            val p1SD = 11.9f
                            val p2SD = 13.1f
                            val p3SD = 14.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.6f..84.0f -> {
                            val m3SD = 8.5f
                            val m2SD = 9.2f
                            val m1SD = 10.1f
                            val median = 11.0f
                            val p1SD = 12.0f
                            val p2SD = 13.2f
                            val p3SD = 14.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.1f..84.5f -> {
                            val m3SD = 8.6f
                            val m2SD = 9.3f
                            val m1SD = 10.2f
                            val median = 11.1f
                            val p1SD = 12.1f
                            val p2SD = 13.3f
                            val p3SD = 14.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.6f..85.0f -> {
                            val m3SD = 8.7f
                            val m2SD = 9.4f
                            val m1SD = 10.3f
                            val median = 11.2f
                            val p1SD = 12.3f
                            val p2SD = 13.5f
                            val p3SD = 14.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.1f..85.5f -> {
                            val m3SD = 8.8f
                            val m2SD = 9.5f
                            val m1SD = 10.4f
                            val median = 11.3f
                            val p1SD = 12.4f
                            val p2SD = 13.6f
                            val p3SD = 15.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.6f..86.0f -> {
                            val m3SD = 8.9f
                            val m2SD = 9.7f
                            val m1SD = 10.5f
                            val median = 11.5f
                            val p1SD = 12.6f
                            val p2SD = 13.8f
                            val p3SD = 15.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.1f..86.5f -> {
                            val m3SD = 9.0f
                            val m2SD = 9.8f
                            val m1SD = 10.6f
                            val median = 11.6f
                            val p1SD = 12.7f
                            val p2SD = 13.9f
                            val p3SD = 15.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.6f..87.0f -> {
                            val m3SD = 9.1f
                            val m2SD = 9.9f
                            val m1SD = 10.7f
                            val median = 11.7f
                            val p1SD = 12.8f
                            val p2SD = 14.1f
                            val p3SD = 15.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.1f..87.5f -> {
                            val m3SD = 9.2f
                            val m2SD = 10.0f
                            val m1SD = 10.9f
                            val median = 11.8f
                            val p1SD = 13.0f
                            val p2SD = 14.2f
                            val p3SD = 15.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.6f..88.0f -> {
                            val m3SD = 9.3f
                            val m2SD = 10.1f
                            val m1SD = 11.0f
                            val median = 12.0f
                            val p1SD = 13.1f
                            val p2SD = 14.4f
                            val p3SD = 15.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.1f..88.5f -> {
                            val m3SD = 9.4f
                            val m2SD = 10.2f
                            val m1SD = 11.1f
                            val median = 12.1f
                            val p1SD = 13.2f
                            val p2SD = 14.5f
                            val p3SD = 16.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.6f..89.0f -> {
                            val m3SD = 9.5f
                            val m2SD = 10.3f
                            val m1SD = 11.2f
                            val median = 12.2f
                            val p1SD = 13.4f
                            val p2SD = 14.7f
                            val p3SD = 16.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.1f..89.5f -> {
                            val m3SD = 9.6f
                            val m2SD = 10.4f
                            val m1SD = 11.3f
                            val median = 12.3f
                            val p1SD = 13.5f
                            val p2SD = 14.8f
                            val p3SD = 16.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.6f..90.0f -> {
                            val m3SD = 9.7f
                            val m2SD = 10.5f
                            val m1SD = 11.4f
                            val median = 12.5f
                            val p1SD = 13.7f
                            val p2SD = 15.0f
                            val p3SD = 16.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.1f..90.5f -> {
                            val m3SD = 9.8f
                            val m2SD = 10.6f
                            val m1SD = 11.5f
                            val median = 12.6f
                            val p1SD = 13.8f
                            val p2SD = 15.1f
                            val p3SD = 16.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.6f..91.0f -> {
                            val m3SD = 9.9f
                            val m2SD = 10.7f
                            val m1SD = 11.7f
                            val median = 12.7f
                            val p1SD = 13.9f
                            val p2SD = 15.3f
                            val p3SD = 16.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.1f..91.5f -> {
                            val m3SD = 10.0f
                            val m2SD = 10.8f
                            val m1SD = 11.8f
                            val median = 12.8f
                            val p1SD = 14.1f
                            val p2SD = 15.5f
                            val p3SD = 17.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.6f..92.0f -> {
                            val m3SD = 10.1f
                            val m2SD = 10.9f
                            val m1SD = 11.9f
                            val median = 13.0f
                            val p1SD = 14.2f
                            val p2SD = 15.6f
                            val p3SD = 17.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.1f..92.5f -> {
                            val m3SD = 10.1f
                            val m2SD = 11.0f
                            val m1SD = 12.0f
                            val median = 13.1f
                            val p1SD = 14.3f
                            val p2SD = 15.8f
                            val p3SD = 17.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.6f..93.0f -> {
                            val m3SD = 10.2f
                            val m2SD = 11.1f
                            val m1SD = 12.1f
                            val median = 13.2f
                            val p1SD = 14.5f
                            val p2SD = 15.9f
                            val p3SD = 17.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.1f..93.5f -> {
                            val m3SD = 10.3f
                            val m2SD = 11.2f
                            val m1SD = 12.2f
                            val median = 13.3f
                            val p1SD = 14.6f
                            val p2SD = 16.1f
                            val p3SD = 17.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.6f..94.0f -> {
                            val m3SD = 10.4f
                            val m2SD = 11.3f
                            val m1SD = 12.3f
                            val median = 13.5f
                            val p1SD = 14.7f
                            val p2SD = 16.2f
                            val p3SD = 17.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.1f..94.5f -> {
                            val m3SD = 10.5f
                            val m2SD = 11.4f
                            val m1SD = 12.4f
                            val median = 13.6f
                            val p1SD = 14.9f
                            val p2SD = 16.4f
                            val p3SD = 18.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.6f..95.0f -> {
                            val m3SD = 10.6f
                            val m2SD = 11.5f
                            val m1SD = 12.6f
                            val median = 13.7f
                            val p1SD = 15.0f
                            val p2SD = 16.5f
                            val p3SD = 18.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.1f..95.5f -> {
                            val m3SD = 10.7f
                            val m2SD = 11.6f
                            val m1SD = 12.7f
                            val median = 13.8f
                            val p1SD = 15.2f
                            val p2SD = 16.7f
                            val p3SD = 18.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.6f..96.0f -> {
                            val m3SD = 10.8f
                            val m2SD = 11.7f
                            val m1SD = 12.8f
                            val median = 14.0f
                            val p1SD = 15.3f
                            val p2SD = 16.8f
                            val p3SD = 18.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.1f..96.5f -> {
                            val m3SD = 10.9f
                            val m2SD = 11.8f
                            val m1SD = 12.9f
                            val median = 14.1f
                            val p1SD = 15.4f
                            val p2SD = 17.0f
                            val p3SD = 18.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.6f..97.0f -> {
                            val m3SD = 11.0f
                            val m2SD = 12.0f
                            val m1SD = 13.0f
                            val median = 14.2f
                            val p1SD = 15.6f
                            val p2SD = 17.1f
                            val p3SD = 18.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.1f..97.5f -> {
                            val m3SD = 11.1f
                            val m2SD = 12.1f
                            val m1SD = 13.1f
                            val median = 14.4f
                            val p1SD = 15.7f
                            val p2SD = 17.3f
                            val p3SD = 19.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.6f..98.0f -> {
                            val m3SD = 11.2f
                            val m2SD = 12.2f
                            val m1SD = 13.3f
                            val median = 14.5f
                            val p1SD = 15.9f
                            val p2SD = 17.5f
                            val p3SD = 19.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.1f..98.5f -> {
                            val m3SD = 11.3f
                            val m2SD = 12.3f
                            val m1SD = 13.4f
                            val median = 14.6f
                            val p1SD = 16.0f
                            val p2SD = 17.6f
                            val p3SD = 19.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.6f..99.0f -> {
                            val m3SD = 11.4f
                            val m2SD = 12.4f
                            val m1SD = 13.5f
                            val median = 14.8f
                            val p1SD = 16.2f
                            val p2SD = 17.8f
                            val p3SD = 19.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.1f..99.5f -> {
                            val m3SD = 11.5f
                            val m2SD = 12.5f
                            val m1SD = 13.6f
                            val median = 14.9f
                            val p1SD = 16.3f
                            val p2SD = 18.0f
                            val p3SD = 19.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.6f..100.0f -> {
                            val m3SD = 11.6f
                            val m2SD = 12.6f
                            val m1SD = 13.7f
                            val median = 15.0f
                            val p1SD = 16.5f
                            val p2SD = 18.1f
                            val p3SD = 20.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.1f..100.5f -> {
                            val m3SD = 11.7f
                            val m2SD = 12.7f
                            val m1SD = 13.9f
                            val median = 15.2f
                            val p1SD = 16.6f
                            val p2SD = 18.3f
                            val p3SD = 20.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.6f..101.0f -> {
                            val m3SD = 11.8f
                            val m2SD = 12.8f
                            val m1SD = 14.0f
                            val median = 15.3f
                            val p1SD = 16.8f
                            val p2SD = 18.5f
                            val p3SD = 20.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.1f..101.5f -> {
                            val m3SD = 11.9f
                            val m2SD = 13.0f
                            val m1SD = 14.1f
                            val median = 15.5f
                            val p1SD = 17.0f
                            val p2SD = 18.7f
                            val p3SD = 20.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.6f..102.0f -> {
                            val m3SD = 12.0f
                            val m2SD = 13.1f
                            val m1SD = 14.3f
                            val median = 15.6f
                            val p1SD = 17.1f
                            val p2SD = 18.9f
                            val p3SD = 20.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.1f..102.5f -> {
                            val m3SD = 12.1f
                            val m2SD = 13.2f
                            val m1SD = 14.4f
                            val median = 15.8f
                            val p1SD = 17.3f
                            val p2SD = 19.0f
                            val p3SD = 21.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.6f..103.0f -> {
                            val m3SD = 12.2f
                            val m2SD = 13.3f
                            val m1SD = 14.5f
                            val median = 15.9f
                            val p1SD = 17.5f
                            val p2SD = 19.2f
                            val p3SD = 21.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.1f..103.5f -> {
                            val m3SD = 12.4f
                            val m2SD = 13.5f
                            val m1SD = 14.7f
                            val median = 16.1f
                            val p1SD = 17.6f
                            val p2SD = 19.4f
                            val p3SD = 21.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.6f..104.0f -> {
                            val m3SD = 12.5f
                            val m2SD = 13.6f
                            val m1SD = 14.8f
                            val median = 16.2f
                            val p1SD = 17.8f
                            val p2SD = 19.6f
                            val p3SD = 21.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.1f..104.5f -> {
                            val m3SD = 12.6f
                            val m2SD = 13.7f
                            val m1SD = 15.0f
                            val median = 16.4f
                            val p1SD = 18.0f
                            val p2SD = 19.8f
                            val p3SD = 21.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.6f..105.0f -> {
                            val m3SD = 12.7f
                            val m2SD = 13.8f
                            val m1SD = 15.1f
                            val median = 16.5f
                            val p1SD = 18.2f
                            val p2SD = 20.0f
                            val p3SD = 22.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.1f..105.5f -> {
                            val m3SD = 12.8f
                            val m2SD = 14.0f
                            val m1SD = 15.3f
                            val median = 16.7f
                            val p1SD = 18.4f
                            val p2SD = 20.2f
                            val p3SD = 22.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.6f..106.0f -> {
                            val m3SD = 13.0f
                            val m2SD = 14.1f
                            val m1SD = 15.4f
                            val median = 16.9f
                            val p1SD = 18.5f
                            val p2SD = 20.5f
                            val p3SD = 22.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.1f..106.5f -> {
                            val m3SD = 13.1f
                            val m2SD = 14.3f
                            val m1SD = 15.6f
                            val median = 17.1f
                            val p1SD = 18.7f
                            val p2SD = 20.7f
                            val p3SD = 22.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.6f..107.0f -> {
                            val m3SD = 13.2f
                            val m2SD = 14.4f
                            val m1SD = 15.7f
                            val median = 17.2f
                            val p1SD = 18.9f
                            val p2SD = 20.9f
                            val p3SD = 23.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.1f..107.5f -> {
                            val m3SD = 13.3f
                            val m2SD = 14.5f
                            val m1SD = 15.9f
                            val median = 17.4f
                            val p1SD = 19.1f
                            val p2SD = 21.1f
                            val p3SD = 23.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.6f..108.0f -> {
                            val m3SD = 13.5f
                            val m2SD = 14.7f
                            val m1SD = 16.0f
                            val median = 17.6f
                            val p1SD = 19.3f
                            val p2SD = 21.3f
                            val p3SD = 23.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.1f..108.5f -> {
                            val m3SD = 13.6f
                            val m2SD = 14.8f
                            val m1SD = 16.2f
                            val median = 17.8f
                            val p1SD = 19.5f
                            val p2SD = 21.6f
                            val p3SD = 23.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.6f..109.0f -> {
                            val m3SD = 13.7f
                            val m2SD = 15.0f
                            val m1SD = 16.4f
                            val median = 18.0f
                            val p1SD = 19.7f
                            val p2SD = 21.8f
                            val p3SD = 24.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.1f..109.5f -> {
                            val m3SD = 13.9f
                            val m2SD = 15.1f
                            val m1SD = 16.5f
                            val median = 18.1f
                            val p1SD = 20.0f
                            val p2SD = 22.0f
                            val p3SD = 24.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.6f..110.0f -> {
                            val m3SD = 14.0f
                            val m2SD = 15.3f
                            val m1SD = 16.7f
                            val median = 18.3f
                            val p1SD = 20.2f
                            val p2SD = 22.3f
                            val p3SD = 24.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        else -> {
                            "Tidak Diketahui"
                        }
                    }
                }

                in 25..60 -> {
                    when (height) {
                        in 0f..65.0f -> {
                            val m3SD = 1.9f
                            val m2SD = 2.1f
                            val m1SD = 2.3f
                            val median = 2.5f
                            val p1SD = 2.7f
                            val p2SD = 3.0f
                            val p3SD = 3.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.1f..65.5f -> {
                            val m3SD = 5.7f
                            val m2SD = 6.2f
                            val m1SD = 6.7f
                            val median = 7.4f
                            val p1SD = 8.1f
                            val p2SD = 8.9f
                            val p3SD = 9.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 65.6f..66.0f -> {
                            val m3SD = 5.8f
                            val m2SD = 6.3f
                            val m1SD = 6.8f
                            val median = 7.5f
                            val p1SD = 8.2f
                            val p2SD = 9.0f
                            val p3SD = 10.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.1f..66.5f -> {
                            val m3SD = 5.8f
                            val m2SD = 6.4f
                            val m1SD = 6.9f
                            val median = 7.6f
                            val p1SD = 8.3f
                            val p2SD = 9.1f
                            val p3SD = 10.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 66.6f..67.0f -> {
                            val m3SD = 5.9f
                            val m2SD = 6.4f
                            val m1SD = 7.0f
                            val median = 7.7f
                            val p1SD = 8.4f
                            val p2SD = 9.3f
                            val p3SD = 10.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.1f..67.5f -> {
                            val m3SD = 6.0f
                            val m2SD = 6.5f
                            val m1SD = 7.1f
                            val median = 7.8f
                            val p1SD = 8.5f
                            val p2SD = 9.4f
                            val p3SD = 10.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 67.6f..68.0f -> {
                            val m3SD = 6.1f
                            val m2SD = 6.6f
                            val m1SD = 7.2f
                            val median = 7.9f
                            val p1SD = 8.7f
                            val p2SD = 9.5f
                            val p3SD = 10.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.1f..68.5f -> {
                            val m3SD = 6.2f
                            val m2SD = 6.7f
                            val m1SD = 7.3f
                            val median = 8.0f
                            val p1SD = 8.8f
                            val p2SD = 9.7f
                            val p3SD = 10.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 68.6f..69.0f -> {
                            val m3SD = 6.3f
                            val m2SD = 6.8f
                            val m1SD = 7.4f
                            val median = 8.1f
                            val p1SD = 8.9f
                            val p2SD = 9.8f
                            val p3SD = 10.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.1f..69.5f -> {
                            val m3SD = 6.3f
                            val m2SD = 6.9f
                            val m1SD = 7.5f
                            val median = 8.2f
                            val p1SD = 9.0f
                            val p2SD = 9.9f
                            val p3SD = 10.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 69.6f..70.0f -> {
                            val m3SD = 6.4f
                            val m2SD = 7.0f
                            val m1SD = 7.6f
                            val median = 8.3f
                            val p1SD = 9.1f
                            val p2SD = 10.0f
                            val p3SD = 11.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.1f..70.5f -> {
                            val m3SD = 6.5f
                            val m2SD = 7.1f
                            val m1SD = 7.7f
                            val median = 8.4f
                            val p1SD = 9.2f
                            val p2SD = 10.1f
                            val p3SD = 11.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 70.6f..71.0f -> {
                            val m3SD = 6.6f
                            val m2SD = 7.1f
                            val m1SD = 7.8f
                            val median = 8.5f
                            val p1SD = 9.3f
                            val p2SD = 10.3f
                            val p3SD = 11.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.1f..71.5f -> {
                            val m3SD = 6.7f
                            val m2SD = 7.2f
                            val m1SD = 7.9f
                            val median = 8.6f
                            val p1SD = 9.4f
                            val p2SD = 10.4f
                            val p3SD = 11.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 71.6f..72.0f -> {
                            val m3SD = 6.7f
                            val m2SD = 7.3f
                            val m1SD = 8.0f
                            val median = 8.7f
                            val p1SD = 9.5f
                            val p2SD = 10.5f
                            val p3SD = 11.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.1f..72.5f -> {
                            val m3SD = 6.8f
                            val m2SD = 7.4f
                            val m1SD = 8.1f
                            val median = 8.8f
                            val p1SD = 9.7f
                            val p2SD = 10.6f
                            val p3SD = 11.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 72.6f..73.0f -> {
                            val m3SD = 6.9f
                            val m2SD = 7.5f
                            val m1SD = 8.1f
                            val median = 8.9f
                            val p1SD = 9.8f
                            val p2SD = 10.7f
                            val p3SD = 11.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.1f..73.5f -> {
                            val m3SD = 7.0f
                            val m2SD = 7.6f
                            val m1SD = 8.2f
                            val median = 9.0f
                            val p1SD = 9.9f
                            val p2SD = 10.8f
                            val p3SD = 12.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 73.6f..64.0f -> {
                            val m3SD = 7.0f
                            val m2SD = 7.6f
                            val m1SD = 8.3f
                            val median = 9.1f
                            val p1SD = 10.0f
                            val p2SD = 11.0f
                            val p3SD = 12.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.1f..74.5f -> {
                            val m3SD = 7.1f
                            val m2SD = 7.7f
                            val m1SD = 8.4f
                            val median = 9.2f
                            val p1SD = 10.1f
                            val p2SD = 11.1f
                            val p3SD = 12.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 74.6f..75.0f -> {
                            val m3SD = 7.2f
                            val m2SD = 7.8f
                            val m1SD = 8.5f
                            val median = 9.3f
                            val p1SD = 10.2f
                            val p2SD = 11.2f
                            val p3SD = 12.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.1f..75.5f -> {
                            val m3SD = 7.2f
                            val m2SD = 7.9f
                            val m1SD = 8.6f
                            val median = 9.4f
                            val p1SD = 10.3f
                            val p2SD = 11.3f
                            val p3SD = 12.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 75.6f..76.0f -> {
                            val m3SD = 7.3f
                            val m2SD = 8.0f
                            val m1SD = 8.7f
                            val median = 9.5f
                            val p1SD = 10.4f
                            val p2SD = 11.4f
                            val p3SD = 12.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.1f..76.5f -> {
                            val m3SD = 7.4f
                            val m2SD = 8.0f
                            val m1SD = 8.7f
                            val median = 9.6f
                            val p1SD = 10.5f
                            val p2SD = 11.5f
                            val p3SD = 12.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 76.6f..77.0f -> {
                            val m3SD = 7.5f
                            val m2SD = 8.1f
                            val m1SD = 8.8f
                            val median = 9.6f
                            val p1SD = 10.6f
                            val p2SD = 11.6f
                            val p3SD = 12.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.1f..77.5f -> {
                            val m3SD = 7.5f
                            val m2SD = 8.2f
                            val m1SD = 8.9f
                            val median = 9.7f
                            val p1SD = 10.7f
                            val p2SD = 11.7f
                            val p3SD = 12.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 77.6f..78.0f -> {
                            val m3SD = 7.6f
                            val m2SD = 8.3f
                            val m1SD = 9.0f
                            val median = 9.8f
                            val p1SD = 10.8f
                            val p2SD = 11.8f
                            val p3SD = 13.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.1f..78.5f -> {
                            val m3SD = 7.7f
                            val m2SD = 8.4f
                            val m1SD = 9.1f
                            val median = 9.9f
                            val p1SD = 10.9f
                            val p2SD = 12.0f
                            val p3SD = 13.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 78.6f..79.0f -> {
                            val m3SD = 7.8f
                            val m2SD = 8.4f
                            val m1SD = 9.2f
                            val median = 10.0f
                            val p1SD = 11.0f
                            val p2SD = 12.1f
                            val p3SD = 13.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.1f..79.5f -> {
                            val m3SD = 7.8f
                            val m2SD = 8.5f
                            val m1SD = 9.3f
                            val median = 10.1f
                            val p1SD = 11.1f
                            val p2SD = 12.2f
                            val p3SD = 13.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 79.6f..80.0f -> {
                            val m3SD = 7.9f
                            val m2SD = 8.6f
                            val m1SD = 9.4f
                            val median = 10.2f
                            val p1SD = 11.2f
                            val p2SD = 12.3f
                            val p3SD = 13.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.1f..80.5f -> {
                            val m3SD = 8.0f
                            val m2SD = 8.7f
                            val m1SD = 9.5f
                            val median = 10.3f
                            val p1SD = 11.3f
                            val p2SD = 12.4f
                            val p3SD = 13.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 80.6f..81.0f -> {
                            val m3SD = 8.1f
                            val m2SD = 8.8f
                            val m1SD = 9.6f
                            val median = 10.4f
                            val p1SD = 11.4f
                            val p2SD = 12.6f
                            val p3SD = 13.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.1f..81.5f -> {
                            val m3SD = 8.2f
                            val m2SD = 8.9f
                            val m1SD = 9.7f
                            val median = 10.6f
                            val p1SD = 11.6f
                            val p2SD = 12.7f
                            val p3SD = 14.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 81.6f..82.0f -> {
                            val m3SD = 8.3f
                            val m2SD = 9.0f
                            val m1SD = 9.8f
                            val median = 10.7f
                            val p1SD = 11.7f
                            val p2SD = 12.8f
                            val p3SD = 14.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.1f..82.5f -> {
                            val m3SD = 8.4f
                            val m2SD = 9.1f
                            val m1SD = 9.9f
                            val median = 10.8f
                            val p1SD = 11.8f
                            val p2SD = 13.0f
                            val p3SD = 14.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 82.6f..83.0f -> {
                            val m3SD = 8.5f
                            val m2SD = 9.2f
                            val m1SD = 10.0f
                            val median = 10.9f
                            val p1SD = 11.9f
                            val p2SD = 13.1f
                            val p3SD = 14.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.1f..83.5f -> {
                            val m3SD = 8.5f
                            val m2SD = 9.3f
                            val m1SD = 10.1f
                            val median = 11.0f
                            val p1SD = 12.1f
                            val p2SD = 13.3f
                            val p3SD = 14.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 83.6f..84.0f -> {
                            val m3SD = 8.6f
                            val m2SD = 9.4f
                            val m1SD = 10.2f
                            val median = 11.1f
                            val p1SD = 12.2f
                            val p2SD = 13.4f
                            val p3SD = 14.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.1f..84.5f -> {
                            val m3SD = 8.7f
                            val m2SD = 9.5f
                            val m1SD = 10.3f
                            val median = 11.3f
                            val p1SD = 12.3f
                            val p2SD = 13.5f
                            val p3SD = 14.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 84.6f..85.0f -> {
                            val m3SD = 8.8f
                            val m2SD = 9.6f
                            val m1SD = 10.4f
                            val median = 11.4f
                            val p1SD = 12.5f
                            val p2SD = 13.7f
                            val p3SD = 15.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.1f..85.5f -> {
                            val m3SD = 8.9f
                            val m2SD = 9.7f
                            val m1SD = 10.6f
                            val median = 11.5f
                            val p1SD = 12.6f
                            val p2SD = 13.8f
                            val p3SD = 15.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 85.6f..86.0f -> {
                            val m3SD = 9.0f
                            val m2SD = 9.8f
                            val m1SD = 10.7f
                            val median = 11.6f
                            val p1SD = 12.7f
                            val p2SD = 14.0f
                            val p3SD = 15.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.1f..86.5f -> {
                            val m3SD = 9.1f
                            val m2SD = 9.9f
                            val m1SD = 10.8f
                            val median = 11.8f
                            val p1SD = 12.9f
                            val p2SD = 14.2f
                            val p3SD = 15.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 86.6f..87.0f -> {
                            val m3SD = 9.2f
                            val m2SD = 10.0f
                            val m1SD = 10.9f
                            val median = 11.9f
                            val p1SD = 13.0f
                            val p2SD = 14.3f
                            val p3SD = 15.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.1f..87.5f -> {
                            val m3SD = 9.3f
                            val m2SD = 10.1f
                            val m1SD = 11.0f
                            val median = 12.0f
                            val p1SD = 13.2f
                            val p2SD = 14.5f
                            val p3SD = 15.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 87.6f..88.0f -> {
                            val m3SD = 9.4f
                            val m2SD = 10.2f
                            val m1SD = 11.1f
                            val median = 12.1f
                            val p1SD = 13.3f
                            val p2SD = 14.6f
                            val p3SD = 16.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.1f..88.5f -> {
                            val m3SD = 9.5f
                            val m2SD = 10.3f
                            val m1SD = 11.2f
                            val median = 12.3f
                            val p1SD = 13.4f
                            val p2SD = 14.8f
                            val p3SD = 16.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 88.6f..89.0f -> {
                            val m3SD = 9.6f
                            val m2SD = 10.4f
                            val m1SD = 11.4f
                            val median = 12.4f
                            val p1SD = 13.6f
                            val p2SD = 14.9f
                            val p3SD = 16.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.1f..89.5f -> {
                            val m3SD = 9.7f
                            val m2SD = 10.5f
                            val m1SD = 11.5f
                            val median = 12.5f
                            val p1SD = 13.7f
                            val p2SD = 15.1f
                            val p3SD = 16.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 89.6f..90.0f -> {
                            val m3SD = 9.8f
                            val m2SD = 10.6f
                            val m1SD = 11.6f
                            val median = 12.6f
                            val p1SD = 13.8f
                            val p2SD = 15.2f
                            val p3SD = 16.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.1f..90.5f -> {
                            val m3SD = 9.9f
                            val m2SD = 10.7f
                            val m1SD = 11.7f
                            val median = 12.8f
                            val p1SD = 14.06f
                            val p2SD = 15.4f
                            val p3SD = 16.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 90.6f..91.0f -> {
                            val m3SD = 10.0f
                            val m2SD = 10.9f
                            val m1SD = 11.8f
                            val median = 12.9f
                            val p1SD = 14.1f
                            val p2SD = 15.5f
                            val p3SD = 17.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.1f..91.5f -> {
                            val m3SD = 10.1f
                            val m2SD = 11.0f
                            val m1SD = 11.9f
                            val median = 13.0f
                            val p1SD = 14.3f
                            val p2SD = 15.7f
                            val p3SD = 17.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 91.6f..92.0f -> {
                            val m3SD = 10.2f
                            val m2SD = 11.1f
                            val m1SD = 12.0f
                            val median = 13.1f
                            val p1SD = 14.4f
                            val p2SD = 15.8f
                            val p3SD = 17.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.1f..92.5f -> {
                            val m3SD = 10.3f
                            val m2SD = 11.2f
                            val m1SD = 12.1f
                            val median = 13.3f
                            val p1SD = 14.5f
                            val p2SD = 16.0f
                            val p3SD = 17.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 92.6f..93.0f -> {
                            val m3SD = 10.4f
                            val m2SD = 11.3f
                            val m1SD = 12.3f
                            val median = 13.4f
                            val p1SD = 14.7f
                            val p2SD = 16.1f
                            val p3SD = 17.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.1f..93.5f -> {
                            val m3SD = 10.5f
                            val m2SD = 11.4f
                            val m1SD = 12.4f
                            val median = 13.5f
                            val p1SD = 14.8f
                            val p2SD = 16.3f
                            val p3SD = 17.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 93.6f..94.0f -> {
                            val m3SD = 10.6f
                            val m2SD = 11.5f
                            val m1SD = 12.5f
                            val median = 13.6f
                            val p1SD = 14.9f
                            val p2SD = 16.4f
                            val p3SD = 18.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.1f..94.5f -> {
                            val m3SD = 10.7f
                            val m2SD = 11.6f
                            val m1SD = 12.6f
                            val median = 13.8f
                            val p1SD = 15.1f
                            val p2SD = 16.6f
                            val p3SD = 18.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 94.6f..95.0f -> {
                            val m3SD = 10.8f
                            val m2SD = 11.7f
                            val m1SD = 12.7f
                            val median = 13.9f
                            val p1SD = 15.2f
                            val p2SD = 16.7f
                            val p3SD = 18.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.1f..95.5f -> {
                            val m3SD = 10.8f
                            val m2SD = 11.8f
                            val m1SD = 12.8f
                            val median = 14.0f
                            val p1SD = 15.4f
                            val p2SD = 16.9f
                            val p3SD = 18.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 95.6f..96.0f -> {
                            val m3SD = 10.9f
                            val m2SD = 11.9f
                            val m1SD = 12.9f
                            val median = 14.1f
                            val p1SD = 15.5f
                            val p2SD = 17.0f
                            val p3SD = 18.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.1f..96.5f -> {
                            val m3SD = 11.0f
                            val m2SD = 12.0f
                            val m1SD = 13.1f
                            val median = 14.3f
                            val p1SD = 15.6f
                            val p2SD = 17.2f
                            val p3SD = 19.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 96.6f..97.0f -> {
                            val m3SD = 11.1f
                            val m2SD = 12.1f
                            val m1SD = 13.2f
                            val median = 14.4f
                            val p1SD = 15.8f
                            val p2SD = 17.4f
                            val p3SD = 19.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.1f..97.5f -> {
                            val m3SD = 11.2f
                            val m2SD = 12.2f
                            val m1SD = 13.3f
                            val median = 14.5f
                            val p1SD = 15.9f
                            val p2SD = 17.5f
                            val p3SD = 19.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 97.6f..98.0f -> {
                            val m3SD = 11.3f
                            val m2SD = 12.3f
                            val m1SD = 13.4f
                            val median = 14.7f
                            val p1SD = 16.1f
                            val p2SD = 17.7f
                            val p3SD = 19.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.1f..98.5f -> {
                            val m3SD = 11.4f
                            val m2SD = 12.4f
                            val m1SD = 13.5f
                            val median = 14.8f
                            val p1SD = 16.2f
                            val p2SD = 17.9f
                            val p3SD = 19.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 98.6f..99.0f -> {
                            val m3SD = 11.5f
                            val m2SD = 12.5f
                            val m1SD = 13.7f
                            val median = 14.9f
                            val p1SD = 16.4f
                            val p2SD = 18.0f
                            val p3SD = 19.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.1f..99.5f -> {
                            val m3SD = 11.6f
                            val m2SD = 12.7f
                            val m1SD = 13.8f
                            val median = 15.1f
                            val p1SD = 16.5f
                            val p2SD = 18.2f
                            val p3SD = 20.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 99.5f..100.0f -> {
                            val m3SD = 11.7f
                            val m2SD = 12.8f
                            val m1SD = 13.9f
                            val median = 15.2f
                            val p1SD = 16.7f
                            val p2SD = 18.4f
                            val p3SD = 20.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.1f..100.5f -> {
                            val m3SD = 11.9f
                            val m2SD = 12.9f
                            val m1SD = 14.1f
                            val median = 15.4f
                            val p1SD = 16.9f
                            val p2SD = 18.6f
                            val p3SD = 20.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 100.6f..101.0f -> {
                            val m3SD = 12.0f
                            val m2SD = 13.0f
                            val m1SD = 14.2f
                            val median = 15.5f
                            val p1SD = 17.0f
                            val p2SD = 18.7f
                            val p3SD = 20.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.1f..101.5f -> {
                            val m3SD = 12.1f
                            val m2SD = 13.1f
                            val m1SD = 14.3f
                            val median = 15.7f
                            val p1SD = 17.2f
                            val p2SD = 18.9f
                            val p3SD = 20.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 101.6f..102.0f -> {
                            val m3SD = 12.2f
                            val m2SD = 13.3f
                            val m1SD = 14.5f
                            val median = 15.8f
                            val p1SD = 17.4f
                            val p2SD = 19.1f
                            val p3SD = 21.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.1f..102.5f -> {
                            val m3SD = 12.3f
                            val m2SD = 13.4f
                            val m1SD = 14.6f
                            val median = 16.0f
                            val p1SD = 17.5f
                            val p2SD = 19.3f
                            val p3SD = 21.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 102.6f..103.0f -> {
                            val m3SD = 12.4f
                            val m2SD = 13.5f
                            val m1SD = 14.7f
                            val median = 16.1f
                            val p1SD = 17.7f
                            val p2SD = 19.5f
                            val p3SD = 21.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.1f..103.5f -> {
                            val m3SD = 12.5f
                            val m2SD = 13.6f
                            val m1SD = 14.9f
                            val median = 16.3f
                            val p1SD = 17.9f
                            val p2SD = 19.7f
                            val p3SD = 21.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 103.6f..104.0f -> {
                            val m3SD = 12.6f
                            val m2SD = 13.8f
                            val m1SD = 15.0f
                            val median = 16.4f
                            val p1SD = 18.1f
                            val p2SD = 19.9f
                            val p3SD = 22.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.1f..104.5f -> {
                            val m3SD = 12.8f
                            val m2SD = 13.9f
                            val m1SD = 15.2f
                            val median = 16.6f
                            val p1SD = 18.2f
                            val p2SD = 20.1f
                            val p3SD = 22.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 104.6f..105.0f -> {
                            val m3SD = 12.9f
                            val m2SD = 14.0f
                            val m1SD = 15.3f
                            val median = 16.8f
                            val p1SD = 18.4f
                            val p2SD = 20.3f
                            val p3SD = 22.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.1f..105.5f -> {
                            val m3SD = 13.0f
                            val m2SD = 14.2f
                            val m1SD = 15.5f
                            val median = 16.9f
                            val p1SD = 18.6f
                            val p2SD = 20.5f
                            val p3SD = 22.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 105.6f..106.0f -> {
                            val m3SD = 13.1f
                            val m2SD = 14.3f
                            val m1SD = 15.6f
                            val median = 17.1f
                            val p1SD = 18.8f
                            val p2SD = 20.8f
                            val p3SD = 23.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.1f..106.5f -> {
                            val m3SD = 13.3f
                            val m2SD = 14.5f
                            val m1SD = 15.8f
                            val median = 17.3f
                            val p1SD = 19.0f
                            val p2SD = 21.0f
                            val p3SD = 23.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 106.6f..107.0f -> {
                            val m3SD = 13.4f
                            val m2SD = 14.6f
                            val m1SD = 15.9f
                            val median = 17.5f
                            val p1SD = 19.2f
                            val p2SD = 21.2f
                            val p3SD = 23.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.1f..107.5f -> {
                            val m3SD = 13.5f
                            val m2SD = 14.7f
                            val m1SD = 16.1f
                            val median = 17.7f
                            val p1SD = 19.4f
                            val p2SD = 21.4f
                            val p3SD = 23.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 107.6f..108.0f -> {
                            val m3SD = 13.7f
                            val m2SD = 14.9f
                            val m1SD = 16.3f
                            val median = 17.8f
                            val p1SD = 19.6f
                            val p2SD = 21.7f
                            val p3SD = 24.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.1f..108.5f -> {
                            val m3SD = 13.8f
                            val m2SD = 15.0f
                            val m1SD = 16.4f
                            val median = 18.0f
                            val p1SD = 19.8f
                            val p2SD = 21.9f
                            val p3SD = 24.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 108.6f..109.0f -> {
                            val m3SD = 13.9f
                            val m2SD = 15.2f
                            val m1SD = 16.6f
                            val median = 18.2f
                            val p1SD = 20.0f
                            val p2SD = 22.1f
                            val p3SD = 24.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.1f..109.5f -> {
                            val m3SD = 14.1f
                            val m2SD = 15.4f
                            val m1SD = 16.8f
                            val median = 18.4f
                            val p1SD = 20.3f
                            val p2SD = 22.4f
                            val p3SD = 24.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 109.6f..110.0f -> {
                            val m3SD = 14.2f
                            val m2SD = 15.5f
                            val m1SD = 17.0f
                            val median = 18.6f
                            val p1SD = 20.5f
                            val p2SD = 22.6f
                            val p3SD = 25.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 110.1f..110.5f -> {
                            val m3SD = 14.4f
                            val m2SD = 15.7f
                            val m1SD = 17.1f
                            val median = 18.8f
                            val p1SD = 20.7f
                            val p2SD = 22.9f
                            val p3SD = 25.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 110.6f..111.0f -> {
                            val m3SD = 14.5f
                            val m2SD = 15.8f
                            val m1SD = 17.3f
                            val median = 19.0f
                            val p1SD = 20.9f
                            val p2SD = 23.1f
                            val p3SD = 25.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 111.1f..111.5f -> {
                            val m3SD = 14.7f
                            val m2SD = 16.0f
                            val m1SD = 17.5f
                            val median = 19.2f
                            val p1SD = 21.2f
                            val p2SD = 23.4f
                            val p3SD = 26.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 111.6f..112.0f -> {
                            val m3SD = 14.8f
                            val m2SD = 16.2f
                            val m1SD = 17.7f
                            val median = 19.4f
                            val p1SD = 21.4f
                            val p2SD = 23.6f
                            val p3SD = 26.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 112.1f..112.5f -> {
                            val m3SD = 15.0f
                            val m2SD = 16.3f
                            val m1SD = 17.9f
                            val median = 19.6f
                            val p1SD = 21.6f
                            val p2SD = 23.9f
                            val p3SD = 26.5f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 112.6f..113.0f -> {
                            val m3SD = 15.1f
                            val m2SD = 16.5f
                            val m1SD = 18.0f
                            val median = 19.8f
                            val p1SD = 21.8f
                            val p2SD = 24.2f
                            val p3SD = 26.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 113.1f..113.5f -> {
                            val m3SD = 15.3f
                            val m2SD = 16.7f
                            val m1SD = 18.2f
                            val median = 20.0f
                            val p1SD = 22.1f
                            val p2SD = 24.4f
                            val p3SD = 27.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 113.6f..114.0f -> {
                            val m3SD = 15.4f
                            val m2SD = 16.8f
                            val m1SD = 18.4f
                            val median = 20.2f
                            val p1SD = 22.3f
                            val p2SD = 24.7f
                            val p3SD = 27.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 114.1f..114.5f -> {
                            val m3SD = 15.6f
                            val m2SD = 17.0f
                            val m1SD = 18.6f
                            val median = 20.5f
                            val p1SD = 22.6f
                            val p2SD = 25.0f
                            val p3SD = 27.8f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 114.6f..115.0f -> {
                            val m3SD = 15.7f
                            val m2SD = 17.2f
                            val m1SD = 18.8f
                            val median = 20.7f
                            val p1SD = 22.8f
                            val p2SD = 25.2f
                            val p3SD = 28.1f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 115.1f..115.5f -> {
                            val m3SD = 15.9f
                            val m2SD = 17.3f
                            val m1SD = 19.0f
                            val median = 20.9f
                            val p1SD = 23.0f
                            val p2SD = 25.5f
                            val p3SD = 28.4f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 115.6f..116.0f -> {
                            val m3SD = 16.0f
                            val m2SD = 17.5f
                            val m1SD = 19.2f
                            val median = 21.1f
                            val p1SD = 23.3f
                            val p2SD = 25.8f
                            val p3SD = 28.7f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 116.1f..116.5f -> {
                            val m3SD = 16.2f
                            val m2SD = 17.7f
                            val m1SD = 19.4f
                            val median = 21.3f
                            val p1SD = 23.5f
                            val p2SD = 26.1f
                            val p3SD = 29.0f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 116.6f..117.0f -> {
                            val m3SD = 16.3f
                            val m2SD = 17.8f
                            val m1SD = 19.6f
                            val median = 21.5f
                            val p1SD = 23.8f
                            val p2SD = 26.3f
                            val p3SD = 29.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 117.1f..117.5f -> {
                            val m3SD = 16.5f
                            val m2SD = 18.0f
                            val m1SD = 19.8f
                            val median = 21.7f
                            val p1SD = 24.0f
                            val p2SD = 26.6f
                            val p3SD = 29.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 117.6f..118.0f -> {
                            val m3SD = 16.6f
                            val m2SD = 18.2f
                            val m1SD = 19.9f
                            val median = 22.0f
                            val p1SD = 24.2f
                            val p2SD = 26.9f
                            val p3SD = 29.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 118.1f..118.5f -> {
                            val m3SD = 16.8f
                            val m2SD = 18.4f
                            val m1SD = 20.1f
                            val median = 22.2f
                            val p1SD = 24.5f
                            val p2SD = 27.2f
                            val p3SD = 30.3f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 118.6f..119.0f -> {
                            val m3SD = 16.9f
                            val m2SD = 18.5f
                            val m1SD = 20.3f
                            val median = 22.4f
                            val p1SD = 24.7f
                            val p2SD = 27.4f
                            val p3SD = 30.6f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 119.1f..119.5f -> {
                            val m3SD = 17.1f
                            val m2SD = 18.7f
                            val m1SD = 20.5f
                            val median = 22.6f
                            val p1SD = 25.0f
                            val p2SD = 27.7f
                            val p3SD = 30.9f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
                            }
                        }

                        in 119.6f..120.0f -> {
                            val m3SD = 17.3f
                            val m2SD = 18.9f
                            val m1SD = 20.7f
                            val median = 22.8f
                            val p1SD = 25.2f
                            val p2SD = 28.0f
                            val p3SD = 31.2f

                            when {
                                value < m3SD -> "Gizi Buruk"
                                value in m3SD..<m2SD -> "Gizi Kurang"
                                value in m2SD..p1SD -> "Normal"
                                value in (p1SD + 0.01f)..p2SD -> "Berisiko Gizi Lebih"
                                value in (p2SD + 0.01f)..p3SD -> "Gizi Lebih"
                                value > p3SD -> "Obesitas"
                                else -> "Tidak Terdefinisi"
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

        else -> {
            "Tidak Diketahui"
        }
    }
}