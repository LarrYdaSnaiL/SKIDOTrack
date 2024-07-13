package com.skidotrack.skidotrack.functions

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.O)
fun calculateBPT(
    weight: Float,
    height: Float,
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
                in 0..24 -> {
                    when (height) {
                        in 0f..45.0f -> {
                            val median = 2.4f
                            if (weight < median) {
                                (weight - median) / (median - 2.2f)
                            } else {
                                (weight - median) / (2.7f - median)
                            }
                        }

                        in 45.1f..45.5f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (median - 2.3f)
                            } else {
                                (weight - median) / (2.8f - median)
                            }
                        }

                        in 45.6f..46.0f -> {
                            val median = 2.6f
                            if (weight < median) {
                                (weight - median) / (median - 2.4f)
                            } else {
                                (weight - median) / (2.9f - median)
                            }
                        }

                        in 46.0f..46.5f -> {
                            val median = 2.7f
                            if (weight < median) {
                                (weight - median) / (median - 2.5f)
                            } else {
                                (weight - median) / (3.0f - median)
                            }
                        }

                        in 46.6f..47.0f -> {
                            val median = 2.8f
                            if (weight < median) {
                                (weight - median) / (median - 2.5f)
                            } else {
                                (weight - median) / (3.0f - median)
                            }
                        }

                        in 47.1f..47.5f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (median - 2.6f)
                            } else {
                                (weight - median) / (3.1f - median)
                            }
                        }

                        in 47.6f..48.0f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (median - 2.7f)
                            } else {
                                (weight - median) / (3.2f - median)
                            }
                        }

                        in 48.1f..48.5f -> {
                            val median = 3.0f
                            if (weight < median) {
                                (weight - median) / (median - 2.8f)
                            } else {
                                (weight - median) / (3.3f - median)
                            }
                        }

                        in 48.6f..49.0f -> {
                            val median = 3.1f
                            if (weight < median) {
                                (weight - median) / (median - 2.9f)
                            } else {
                                (weight - median) / (3.4f - median)
                            }
                        }

                        in 49.1f..49.5f -> {
                            val median = 3.2f
                            if (weight < median) {
                                (weight - median) / (median - 3.0f)
                            } else {
                                (weight - median) / (3.5f - median)
                            }
                        }

                        in 49.6f..50.0f -> {
                            val median = 3.3f
                            if (weight < median) {
                                (weight - median) / (median - 3.0f)
                            } else {
                                (weight - median) / (3.6f - median)
                            }
                        }

                        in 50.1f..50.5f -> {
                            val median = 3.4f
                            if (weight < median) {
                                (weight - median) / (median - 3.1f)
                            } else {
                                (weight - median) / (3.8f - median)
                            }
                        }

                        in 50.6f..51.0f -> {
                            val median = 3.5f
                            if (weight < median) {
                                (weight - median) / (median - 3.2f)
                            } else {
                                (weight - median) / (3.9f - median)
                            }
                        }

                        in 51.1f..51.5f -> {
                            val median = 3.6f
                            if (weight < median) {
                                (weight - median) / (median - 3.3f)
                            } else {
                                (weight - median) / (4.0f - median)
                            }
                        }

                        in 51.6f..52.0f -> {
                            val median = 3.8f
                            if (weight < median) {
                                (weight - median) / (median - 3.5f)
                            } else {
                                (weight - median) / (4.1f - median)
                            }
                        }

                        in 52.1f..52.5f -> {
                            val median = 3.9f
                            if (weight < median) {
                                (weight - median) / (median - 3.6f)
                            } else {
                                (weight - median) / (4.2f - median)
                            }
                        }

                        in 52.6f..53.0f -> {
                            val median = 4.0f
                            if (weight < median) {
                                (weight - median) / (median - 3.7f)
                            } else {
                                (weight - median) / (4.4f - median)
                            }
                        }

                        in 53.1f..53.5f -> {
                            val median = 4.1f
                            if (weight < median) {
                                (weight - median) / (median - 3.8f)
                            } else {
                                (weight - median) / (4.5f - median)
                            }
                        }

                        in 53.6f..54.0f -> {
                            val median = 4.3f
                            if (weight < median) {
                                (weight - median) / (median - 3.9f)
                            } else {
                                (weight - median) / (4.7f - median)
                            }
                        }

                        in 54.1f..54.5f -> {
                            val median = 4.4f
                            if (weight < median) {
                                (weight - median) / (median - 4.0f)
                            } else {
                                (weight - median) / (4.8f - median)
                            }
                        }

                        in 53.6f..55.0f -> {
                            val median = 4.5f
                            if (weight < median) {
                                (weight - median) / (median - 4.2f)
                            } else {
                                (weight - median) / (5.0f - median)
                            }
                        }

                        in 55.1f..55.5f -> {
                            val median = 4.7f
                            if (weight < median) {
                                (weight - median) / (median - 4.3f)
                            } else {
                                (weight - median) / (5.1f - median)
                            }
                        }

                        in 55.6f..56.0f -> {
                            val median = 4.8f
                            if (weight < median) {
                                (weight - median) / (median - 4.4f)
                            } else {
                                (weight - median) / (5.3f - median)
                            }
                        }

                        in 56.1f..56.5f -> {
                            val median = 5.0f
                            if (weight < median) {
                                (weight - median) / (median - 4.6f)
                            } else {
                                (weight - median) / (5.4f - median)
                            }
                        }

                        in 56.6f..57.0f -> {
                            val median = 5.1f
                            if (weight < median) {
                                (weight - median) / (median - 4.7f)
                            } else {
                                (weight - median) / (5.6f - median)
                            }
                        }

                        in 57.1f..57.5f -> {
                            val median = 5.3f
                            if (weight < median) {
                                (weight - median) / (median - 4.9f)
                            } else {
                                (weight - median) / (5.7f - median)
                            }
                        }

                        in 57.6f..58.0f -> {
                            val median = 5.4f
                            if (weight < median) {
                                (weight - median) / (median - 5.0f)
                            } else {
                                (weight - median) / (5.9f - median)
                            }
                        }

                        in 58.1f..58.5f -> {
                            val median = 5.6f
                            if (weight < median) {
                                (weight - median) / (median - 5.1f)
                            } else {
                                (weight - median) / (6.1f - median)
                            }
                        }

                        in 58.6f..59.0f -> {
                            val median = 5.7f
                            if (weight < median) {
                                (weight - median) / (median - 5.3f)
                            } else {
                                (weight - median) / (6.2f - median)
                            }
                        }

                        in 59.1f..59.5f -> {
                            val median = 5.9f
                            if (weight < median) {
                                (weight - median) / (median - 5.4f)
                            } else {
                                (weight - median) / (6.4f - median)
                            }
                        }

                        in 59.6f..60.0f -> {
                            val median = 6.0f
                            if (weight < median) {
                                (weight - median) / (median - 5.5f)
                            } else {
                                (weight - median) / (6.5f - median)
                            }
                        }

                        in 60.1f..60.5f -> {
                            val median = 6.1f
                            if (weight < median) {
                                (weight - median) / (median - 5.6f)
                            } else {
                                (weight - median) / (6.7f - median)
                            }
                        }

                        in 60.6f..61.0f -> {
                            val median = 6.3f
                            if (weight < median) {
                                (weight - median) / (median - 5.8f)
                            } else {
                                (weight - median) / (median - 6.8f)
                            }
                        }

                        in 61.1f..61.5f -> {
                            val median = 6.4f
                            if (weight < median) {
                                (weight - median) / (median - 5.9f)
                            } else {
                                (weight - median) / (7.0f - median)
                            }
                        }

                        in 61.6f..62.0f -> {
                            val median = 6.5f
                            if (weight < median) {
                                (weight - median) / (median - 6.0f)
                            } else {
                                (weight - median) / (7.1f - median)
                            }
                        }

                        in 62.1f..62.5f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (median - 6.1f)
                            } else {
                                (weight - median) / (median - 7.2f)
                            }
                        }

                        in 62.6f..63.0f -> {
                            val median = 6.8f
                            if (weight < median) {
                                (weight - median) / (median - 6.2f)
                            } else {
                                (weight - median) / (7.4f - median)
                            }
                        }

                        in 63.1f..63.5f -> {
                            val median = 6.9f
                            if (weight < median) {
                                (weight - median) / (median - 6.4f)
                            } else {
                                (weight - median) / (7.5f - median)
                            }
                        }

                        in 63.6f..64.0f -> {
                            val median = 7.1f
                            if (weight < median) {
                                (weight - median) / (median - 6.6f)
                            } else {
                                (weight - median) / (7.8f - median)
                            }
                        }

                        in 64.1f..64.5f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (median - 6.7f)
                            } else {
                                (weight - median) / (8.9f - median)
                            }
                        }

                        in 64.6f..65.0f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (median - 6.7f)
                            } else {
                                (weight - median) / (7.9f - median)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (median - 6.8f)
                            } else {
                                (weight - median) / (8.0f - median)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (median - 6.9f)
                            } else {
                                (weight - median) / (8.2f - median)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (median - 7.0f)
                            } else {
                                (weight - median) / (8.3f - median)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (median - 7.1f)
                            } else {
                                (weight - median) / (8.4f - median)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (median - 7.2f)
                            } else {
                                (weight - median) / (8.5f - median)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (median - 7.3f)
                            } else {
                                (weight - median) / (8.7f - median)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (median - 7.3f)
                            } else {
                                (weight - median) / (8.7f - median)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (median - 7.6f)
                            } else {
                                (weight - median) / (8.9f - median)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (median - 7.7f)
                            } else {
                                (weight - median) / (9.0f - median)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (median - 7.8f)
                            } else {
                                (weight - median) / (9.2f - median)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (median - 7.9f)
                            } else {
                                (weight - median) / (9.3f - median)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (median - 8.0f)
                            } else {
                                (weight - median) / (9.4f - median)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (median - 8.1f)
                            } else {
                                (weight - median) / (9.5f - median)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (median - 8.2f)
                            } else {
                                (weight - median) / (9.6f - median)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (median - 8.3f)
                            } else {
                                (weight - median) / (9.8f - median)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (median - 8.4f)
                            } else {
                                (weight - median) / (9.9f - median)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (median - 8.5f)
                            } else {
                                (weight - median) / (weight - 10.0f)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (median - 8.6f)
                            } else {
                                (weight - median) / (10.1f - median)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (median - 8.7f)
                            } else {
                                (weight - median) / (10.2f - median)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (median - 8.8f)
                            } else {
                                (weight - median) / (10.3f - median)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (median - 8.8f)
                            } else {
                                (weight - median) / (10.4f - median)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (median - 8.9f)
                            } else {
                                (weight - median) / (10.6f - median)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (median - 9.0f)
                            } else {
                                (weight - median) / (10.7f - median)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (median - 9.1f)
                            } else {
                                (weight - median) / (10.8f - median)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (median - 9.2f)
                            } else {
                                (weight - median) / (10.9f - median)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (median - 9.3f)
                            } else {
                                (weight - median) / (11.0f - median)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (median - 9.4f)
                            } else {
                                (weight - median) / (11.1f - median)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (median - 9.5f)
                            } else {
                                (weight - median) / (11.2f - median)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (median - 9.5f)
                            } else {
                                (weight - median) / (11.3f - median)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (median - 9.6f)
                            } else {
                                (weight - median) / (11.4f - median)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (median - 9.7f)
                            } else {
                                (weight - median) / (11.5f - median)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (median - 9.8f)
                            } else {
                                (weight - median) / (11.6f - median)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (median - 9.9f)
                            } else {
                                (weight - median) / (11.7f - median)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (median - 10.0f)
                            } else {
                                (weight - median) / (11.8f - median)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (median - 10.1f)
                            } else {
                                (weight - median) / (11.9f - median)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (median - 10.2f)
                            } else {
                                (weight - median) / (12.0f - median)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (median - 10.3f)
                            } else {
                                (weight - median) / (12.1f - median)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (median - 10.4f)
                            } else {
                                (weight - median) / (12.2f - median)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (median - 10.5f)
                            } else {
                                (weight - median) / (12.4f - median)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (median - 10.6f)
                            } else {
                                (weight - median) / (12.5f - median)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (median - 10.7f)
                            } else {
                                (weight - median) / (12.6f - median)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (median - 10.8f)
                            } else {
                                (weight - median) / (12.8f - median)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (median - 11.0f)
                            } else {
                                (weight - median) / (12.9f - median)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (median - 11.1f)
                            } else {
                                (weight - median) / (13.0f - median)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (median - 11.2f)
                            } else {
                                (weight - median) / (13.2f - median)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (median - 11.3f)
                            } else {
                                (weight - median) / (13.3f - median)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (median - 11.4f)
                            } else {
                                (weight - median) / (13.4f - median)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (median - 11.5f)
                            } else {
                                (weight - median) / (13.5f - median)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (median - 11.6f)
                            } else {
                                (weight - median) / (13.7f - median)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.7f
                            if (weight < median) {
                                (weight - median) / (median - 11.8f)
                            } else {
                                (weight - median) / (13.8f - median)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (median - 11.9f)
                            } else {
                                (weight - median) / (13.9f - median)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (median - 12.0f)
                            } else {
                                (weight - median) / (14.1f - median)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (median - 12.1f)
                            } else {
                                (weight - median) / (14.2f - median)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (median - 12.2f)
                            } else {
                                (weight - median) / (14.3f - median)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (median - 12.3f)
                            } else {
                                (weight - median) / (14.4f - median)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (median - 12.4f)
                            } else {
                                (weight - median) / (14.6f - median)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (median - 12.5f)
                            } else {
                                (weight - median) / (14.7f - median)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (median - 12.6f)
                            } else {
                                (weight - median) / (14.8f - median)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (median - 12.7f)
                            } else {
                                (weight - median) / (14.9f - median)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (median - 12.8f)
                            } else {
                                (weight - median) / (15.1f - median)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (median - 12.9f)
                            } else {
                                (weight - median) / (15.2f - median)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (median - 13.1f)
                            } else {
                                (weight - median) / (15.3f - median)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (median - 13.2f)
                            } else {
                                (weight - median) / (15.5f - median)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (median - 13.3f)
                            } else {
                                (weight - median) / (15.6f - median)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (median - 13.4f)
                            } else {
                                (weight - median) / (15.7f - median)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (median - 13.5f)
                            } else {
                                (weight - median) / (15.9f - median)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (median - 13.6f)
                            } else {
                                (weight - median) / (16.0f - median)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (median - 13.7f)
                            } else {
                                (weight - median) / (16.2f - median)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 15.0f
                            if (weight < median) {
                                (weight - median) / (median - 13.9f)
                            } else {
                                (weight - median) / (16.3f - median)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (median - 14.0f)
                            } else {
                                (weight - median) / (16.5f - median)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.3f
                            if (weight < median) {
                                (weight - median) / (median - 14.1f)
                            } else {
                                (weight - median) / (16.6f - median)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (median - 14.2f)
                            } else {
                                (weight - median) / (16.8f - median)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (median - 14.4f)
                            } else {
                                (weight - median) / (16.9f - median)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.7f
                            if (weight < median) {
                                (weight - median) / (median - 14.5f)
                            } else {
                                (weight - median) / (17.1f - median)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (median - 14.6f)
                            } else {
                                (weight - median) / (17.3f - median)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 16.0f
                            if (weight < median) {
                                (weight - median) / (median - 14.8f)
                            } else {
                                (weight - median) / (17.4f - median)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (median - 14.9f)
                            } else {
                                (weight - median) / (17.6f - median)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.3f
                            if (weight < median) {
                                (weight - median) / (median - 15.0f)
                            } else {
                                (weight - median) / (17.8f - median)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (median - 15.2f)
                            } else {
                                (weight - median) / (17.9f - median)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.6f
                            if (weight < median) {
                                (weight - median) / (median - 15.3f)
                            } else {
                                (weight - median) / (18.1f - median)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (median - 15.4f)
                            } else {
                                (weight - median) / (18.3f - median)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (median - 15.6f)
                            } else {
                                (weight - median) / (18.5f - median)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (median - 15.7f)
                            } else {
                                (weight - median) / (18.6f - median)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (median - 15.9f)
                            } else {
                                (weight - median) / (18.8f - median)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.4f
                            if (weight < median) {
                                (weight - median) / (median - 16.0f)
                            } else {
                                (weight - median) / (19.0f - median)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.6f
                            if (weight < median) {
                                (weight - median) / (median - 16.2f)
                            } else {
                                (weight - median) / (19.2f - median)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (median - 16.3f)
                            } else {
                                (weight - median) / (19.4f - median)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 17.9f
                            if (weight < median) {
                                (weight - median) / (median - 16.5f)
                            } else {
                                (weight - median) / (19.6f - median)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.1f
                            if (weight < median) {
                                (weight - median) / (median - 16.6f)
                            } else {
                                (weight - median) / (19.8f - median)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (median - 16.8f)
                            } else {
                                (weight - median) / (20.0f - median)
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
                                (weight - median) / (median - 6.9f)
                            } else {
                                (weight - median) / (8.1f - median)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (median - 7.0f)
                            } else {
                                (weight - median) / (8.2f - median)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (median - 7.1f)
                            } else {
                                (weight - median) / (8.3f - median)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.8f
                            if (weight < median) {
                                (weight - median) / (median - 7.2f)
                            } else {
                                (weight - median) / (8.5f - median)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (median - 7.3f)
                            } else {
                                (weight - median) / (8.6f - median)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (median - 7.4f)
                            } else {
                                (weight - median) / (8.7f - median)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (median - 7.5f)
                            } else {
                                (weight - median) / (8.8f - median)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (median - 7.6f)
                            } else {
                                (weight - median) / (9.0f - median)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (median - 7.7f)
                            } else {
                                (weight - median) / (9.1f - median)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (median - 7.8f)
                            } else {
                                (weight - median) / (9.2f - median)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (median - 7.9f)
                            } else {
                                (weight - median) / (9.3f - median)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (median - 8.0f)
                            } else {
                                (weight - median) / (9.5f - median)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (median - 8.1f)
                            } else {
                                (weight - median) / (9.6f - median)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (median - 8.2f)
                            } else {
                                (weight - median) / (9.7f - median)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (median - 8.3f)
                            } else {
                                (weight - median) / (9.8f - median)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (median - 8.4f)
                            } else {
                                (weight - median) / (9.9f - median)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (median - 8.5f)
                            } else {
                                (weight - median) / (10.0f - median)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (median - 8.6f)
                            } else {
                                (weight - median) / (10.2f - median)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (median - 8.7f)
                            } else {
                                (weight - median) / (10.3f - median)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (median - 8.8f)
                            } else {
                                (weight - median) / (10.4f - median)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (median - 8.9f)
                            } else {
                                (weight - median) / (10.5f - median)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (median - 9.0f)
                            } else {
                                (weight - median) / (10.6f - median)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (median - 9.1f)
                            } else {
                                (weight - median) / (10.7f - median)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (median - 9.2f)
                            } else {
                                (weight - median) / (10.8f - median)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (median - 9.2f)
                            } else {
                                (weight - median) / (10.9f - median)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (median - 9.3f)
                            } else {
                                (weight - median) / (11.0f - median)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (median - 9.4f)
                            } else {
                                (weight - median) / (11.1f - median)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (median - 9.5f)
                            } else {
                                (weight - median) / (11.2f - median)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (median - 9.6f)
                            } else {
                                (weight - median) / (11.3f - median)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (median - 9.7f)
                            } else {
                                (weight - median) / (11.4f - median)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (median - 9.7f)
                            } else {
                                (weight - median) / (11.5f - median)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (median - 9.8f)
                            } else {
                                (weight - median) / (11.6f - median)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (median - 9.9f)
                            } else {
                                (weight - median) / (11.7f - median)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (median - 10.0f)
                            } else {
                                (weight - median) / (11.8f - median)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (median - 10.1f)
                            } else {
                                (weight - median) / (11.9f - median)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (median - 10.2f)
                            } else {
                                (weight - median) / (12.1f - median)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (median - 10.3f)
                            } else {
                                (weight - median) / (12.2f - median)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (median - 10.4f)
                            } else {
                                (weight - median) / (12.3f - median)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (median - 10.5f)
                            } else {
                                (weight - median) / (12.4f - median)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (median - 10.7f)
                            } else {
                                (weight - median) / (12.5f - median)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (median - 10.8f)
                            } else {
                                (weight - median) / (12.7f - median)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (median - 10.9f)
                            } else {
                                (weight - median) / (12.8f - median)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (median - 11.0f)
                            } else {
                                (weight - median) / (12.9f - median)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (median - 11.1f)
                            } else {
                                (weight - median) / (13.1f - median)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (median - 11.2f)
                            } else {
                                (weight - median) / (13.2f - median)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (median - 11.3f)
                            } else {
                                (weight - median) / (13.3f - median)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (median - 11.5f)
                            } else {
                                (weight - median) / (13.5f - median)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (median - 11.6f)
                            } else {
                                (weight - median) / (13.6f - median)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (median - 11.7f)
                            } else {
                                (weight - median) / (13.7f - median)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (median - 11.8f)
                            } else {
                                (weight - median) / (13.9f - median)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (median - 11.9f)
                            } else {
                                (weight - median) / (14.0f - median)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (median - 12.0f)
                            } else {
                                (weight - median) / (14.1f - median)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (median - 12.1f)
                            } else {
                                (weight - median) / (14.2f - median)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (median - 12.2f)
                            } else {
                                (weight - median) / (14.4f - median)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (median - 12.3f)
                            } else {
                                (weight - median) / (14.5f - median)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (median - 12.4f)
                            } else {
                                (weight - median) / (14.6f - median)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (median - 12.6f)
                            } else {
                                (weight - median) / (14.7f - median)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (median - 12.7f)
                            } else {
                                (weight - median) / (14.9f - median)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (median - 12.8f)
                            } else {
                                (weight - median) / (15.0f - median)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (median - 12.9f)
                            } else {
                                (weight - median) / (15.1f - median)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (median - 13.0f)
                            } else {
                                (weight - median) / (15.3f - median)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 14.2f
                            if (weight < median) {
                                (weight - median) / (median - 13.1f)
                            } else {
                                (weight - median) / (15.4f - median)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (median - 13.2f)
                            } else {
                                (weight - median) / (15.5f - median)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (median - 13.3f)
                            } else {
                                (weight - median) / (15.7f - median)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (median - 13.4f)
                            } else {
                                (weight - median) / (15.8f - median)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.7f
                            if (weight < median) {
                                (weight - median) / (median - 13.6f)
                            } else {
                                (weight - median) / (15.9f - median)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (median - 13.7f)
                            } else {
                                (weight - median) / (16.1f - median)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (median - 13.8f)
                            } else {
                                (weight - median) / (16.2f - median)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 15.1f
                            if (weight < median) {
                                (weight - median) / (median - 13.9f)
                            } else {
                                (weight - median) / (16.4f - median)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (median - 14.0f)
                            } else {
                                (weight - median) / (16.5f - median)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (median - 14.2f)
                            } else {
                                (weight - median) / (16.7f - median)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (median - 14.3f)
                            } else {
                                (weight - median) / (16.9f - median)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (median - 14.4f)
                            } else {
                                (weight - median) / (17.0f - median)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (median - 14.5f)
                            } else {
                                (weight - median) / (17.2f - median)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (median - 14.7f)
                            } else {
                                (weight - median) / (17.3f - median)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (median - 14.8f)
                            } else {
                                (weight - median) / (17.5f - median)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (median - 14.9f)
                            } else {
                                (weight - median) / (17.7f - median)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (median - 15.1f)
                            } else {
                                (weight - median) / (17.8f - median)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (median - 15.2f)
                            } else {
                                (weight - median) / (18.0f - median)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.7f
                            if (weight < median) {
                                (weight - median) / (median - 15.4f)
                            } else {
                                (weight - median) / (18.2f - median)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (median - 15.5f)
                            } else {
                                (weight - median) / (18.4f - median)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 17.0f
                            if (weight < median) {
                                (weight - median) / (median - 15.6f)
                            } else {
                                (weight - median) / (18.5f - median)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 17.2f
                            if (weight < median) {
                                (weight - median) / (median - 15.8f)
                            } else {
                                (weight - median) / (18.7f - median)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (median - 15.9f)
                            } else {
                                (weight - median) / (18.9f - median)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.5f
                            if (weight < median) {
                                (weight - median) / (median - 16.1f)
                            } else {
                                (weight - median) / (19.1f - median)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.7f
                            if (weight < median) {
                                (weight - median) / (median - 16.2f)
                            } else {
                                (weight - median) / (19.3f - median)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (median - 16.4f)
                            } else {
                                (weight - median) / (19.5f - median)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (median - 16.5f)
                            } else {
                                (weight - median) / (19.7f - median)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 18.2f
                            if (weight < median) {
                                (weight - median) / (median - 16.7f)
                            } else {
                                (weight - median) / (19.8f - median)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (median - 16.8f)
                            } else {
                                (weight - median) / (20.0f - median)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.5f
                            if (weight < median) {
                                (weight - median) / (median - 17.0f)
                            } else {
                                (weight - median) / (20.2f - median)
                            }
                        }

                        in 110.1f..110.5f -> {
                            val median = 18.7f
                            if (weight < median) {
                                (weight - median) / (median - 17.1f)
                            } else {
                                (weight - median) / (20.4f - median)
                            }
                        }

                        in 110.6f..111.0f -> {
                            val median = 18.9f
                            if (weight < median) {
                                (weight - median) / (median - 17.3f)
                            } else {
                                (weight - median) / (20.7f - median)
                            }
                        }

                        in 111.1f..111.5f -> {
                            val median = 19.1f
                            if (weight < median) {
                                (weight - median) / (median - 17.5f)
                            } else {
                                (weight - median) / (20.9f - median)
                            }
                        }

                        in 111.6f..112.0f -> {
                            val median = 19.2f
                            if (weight < median) {
                                (weight - median) / (median - 17.6f)
                            } else {
                                (weight - median) / (21.1f - median)
                            }
                        }

                        in 112.1f..112.5f -> {
                            val median = 19.4f
                            if (weight < median) {
                                (weight - median) / (median - 17.8f)
                            } else {
                                (weight - median) / (21.3f - median)
                            }
                        }

                        in 112.6f..113.0f -> {
                            val median = 19.6f
                            if (weight < median) {
                                (weight - median) / (median - 18.0f)
                            } else {
                                (weight - median) / (21.5f - median)
                            }
                        }

                        in 113.1f..113.5f -> {
                            val median = 19.8f
                            if (weight < median) {
                                (weight - median) / (median - 18.1f)
                            } else {
                                (weight - median) / (21.7f - median)
                            }
                        }

                        in 113.6f..114.0f -> {
                            val median = 20.0f
                            if (weight < median) {
                                (weight - median) / (median - 18.3f)
                            } else {
                                (weight - median) / (21.9f - median)
                            }
                        }

                        in 114.1f..114.5f -> {
                            val median = 20.2f
                            if (weight < median) {
                                (weight - median) / (median - 18.5f)
                            } else {
                                (weight - median) / (22.1f - median)
                            }
                        }

                        in 114.6f..115.0f -> {
                            val median = 20.4f
                            if (weight < median) {
                                (weight - median) / (median - 18.6f)
                            } else {
                                (weight - median) / (22.4f - median)
                            }
                        }

                        in 115.1f..115.5f -> {
                            val median = 20.6f
                            if (weight < median) {
                                (weight - median) / (median - 18.8f)
                            } else {
                                (weight - median) / (22.6f - median)
                            }
                        }

                        in 115.6f..116.0f -> {
                            val median = 20.8f
                            if (weight < median) {
                                (weight - median) / (median - 19.0f)
                            } else {
                                (weight - median) / (22.8f - median)
                            }
                        }

                        in 116.1f..116.5f -> {
                            val median = 21.0f
                            if (weight < median) {
                                (weight - median) / (median - 19.2f)
                            } else {
                                (weight - median) / (23.0f - median)
                            }
                        }

                        in 116.6f..117.0f -> {
                            val median = 21.2f
                            if (weight < median) {
                                (weight - median) / (median - 19.3f)
                            } else {
                                (weight - median) / (23.3f - median)
                            }
                        }

                        in 117.1f..117.5f -> {
                            val median = 21.4f
                            if (weight < median) {
                                (weight - median) / (median - 19.5f)
                            } else {
                                (weight - median) / (23.5f - median)
                            }
                        }

                        in 117.6f..118.0f -> {
                            val median = 21.6f
                            if (weight < median) {
                                (weight - median) / (median - 19.7f)
                            } else {
                                (weight - median) / (23.7f - median)
                            }
                        }

                        in 118.1f..118.5f -> {
                            val median = 21.8f
                            if (weight < median) {
                                (weight - median) / (median - 19.9f)
                            } else {
                                (weight - median) / (23.9f - median)
                            }
                        }

                        in 118.6f..119.0f -> {
                            val median = 22.0f
                            if (weight < median) {
                                (weight - median) / (median - 20.0f)
                            } else {
                                (weight - median) / (24.1f - median)
                            }
                        }

                        in 119.1f..119.5f -> {
                            val median = 22.2f
                            if (weight < median) {
                                (weight - median) / (median - 20.2f)
                            } else {
                                (weight - median) / (24.4f - median)
                            }
                        }

                        in 119.6f..120.0f -> {
                            val median = 22.4f
                            if (weight < median) {
                                (weight - median) / (median - 20.4f)
                            } else {
                                (weight - median) / (24.6f - median)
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
            when (insertedMonths) {
                in 0..24 -> {
                    when (height) {
                        in 0f..45f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (median - 2.3f)
                            } else {
                                (weight - median) / (2.7f - median)
                            }
                        }

                        in 45.1f..45.5f -> {
                            val median = 2.5f
                            if (weight < median) {
                                (weight - median) / (median - 2.3f)
                            } else {
                                (weight - median) / (2.8f - median)
                            }
                        }

                        in 45.6f..46.0f -> {
                            val median = 2.6f
                            if (weight < median) {
                                (weight - median) / (median - 2.4f)
                            } else {
                                (weight - median) / (2.9f - median)
                            }
                        }

                        in 46.1f..46.5f -> {
                            val median = 2.7f
                            if (weight < median) {
                                (weight - median) / (median - 2.5f)
                            } else {
                                (weight - median) / (3.0f - median)
                            }
                        }

                        in 46.6f..47.0f -> {
                            val median = 2.8f
                            if (weight < median) {
                                (weight - median) / (median - 2.6f)
                            } else {
                                (weight - median) / (3.1f - median)
                            }
                        }

                        in 47.1f..47.5f -> {
                            val median = 2.9f
                            if (weight < median) {
                                (weight - median) / (median - 2.6f)
                            } else {
                                (weight - median) / (3.2f - median)
                            }
                        }

                        in 47.6f..48.0f -> {
                            val median = 3.0f
                            if (weight < median) {
                                (weight - median) / (median - 2.7f)
                            } else {
                                (weight - median) / (3.3f - median)
                            }
                        }

                        in 48.1f..48.5f -> {
                            val median = 3.1f
                            if (weight < median) {
                                (weight - median) / (median - 2.8f)
                            } else {
                                (weight - median) / (3.4f - median)
                            }
                        }

                        in 48.6f..49.0f -> {
                            val median = 3.2f
                            if (weight < median) {
                                (weight - median) / (median - 2.9f)
                            } else {
                                (weight - median) / (3.5f - median)
                            }
                        }

                        in 49.1f..49.5f -> {
                            val median = 3.3f
                            if (weight < median) {
                                (weight - median) / (median - 3.0f)
                            } else {
                                (weight - median) / (3.6f - median)
                            }
                        }

                        in 49.6f..50.0f -> {
                            val median = 3.4f
                            if (weight < median) {
                                (weight - median) / (median - 3.1f)
                            } else {
                                (weight - median) / (3.7f - median)
                            }
                        }

                        in 50.1f..50.5f -> {
                            val median = 3.5f
                            if (weight < median) {
                                (weight - median) / (median - 3.2f)
                            } else {
                                (weight - median) / (3.8f - median)
                            }
                        }

                        in 50.6f..51.0f -> {
                            val median = 3.6f
                            if (weight < median) {
                                (weight - median) / (median - 3.3f)
                            } else {
                                (weight - median) / (3.9f - median)
                            }
                        }

                        in 51.1f..51.5f -> {
                            val median = 3.7f
                            if (weight < median) {
                                (weight - median) / (median - 3.4f)
                            } else {
                                (weight - median) / (4.0f - median)
                            }
                        }

                        in 51.6f..52.0f -> {
                            val median = 3.8f
                            if (weight < median) {
                                (weight - median) / (median - 3.5f)
                            } else {
                                (weight - median) / (4.2f - median)
                            }
                        }

                        in 52.1f..52.5f -> {
                            val median = 3.9f
                            if (weight < median) {
                                (weight - median) / (median - 3.6f)
                            } else {
                                (weight - median) / (4.3f - median)
                            }
                        }

                        in 52.6f..53.0f -> {
                            val median = 4.0f
                            if (weight < median) {
                                (weight - median) / (median - 3.7f)
                            } else {
                                (weight - median) / (4.4f - median)
                            }
                        }

                        in 53.1f..53.5f -> {
                            val median = 4.2f
                            if (weight < median) {
                                (weight - median) / (median - 3.8f)
                            } else {
                                (weight - median) / (4.6f - median)
                            }
                        }

                        in 53.6f..54.0f -> {
                            val median = 4.3f
                            if (weight < median) {
                                (weight - median) / (median - 3.9f)
                            } else {
                                (weight - median) / (4.7f - median)
                            }
                        }

                        in 54.1f..54.5f -> {
                            val median = 4.4f
                            if (weight < median) {
                                (weight - median) / (median - 4.0f)
                            } else {
                                (weight - median) / (4.8f - median)
                            }
                        }

                        in 54.6f..55.0f -> {
                            val median = 4.5f
                            if (weight < median) {
                                (weight - median) / (median - 4.2f)
                            } else {
                                (weight - median) / (5.0f - median)
                            }
                        }

                        in 55.1f..55.5f -> {
                            val median = 4.7f
                            if (weight < median) {
                                (weight - median) / (median - 4.3f)
                            } else {
                                (weight - median) / (5.1f - median)
                            }
                        }

                        in 55.6f..56.0f -> {
                            val median = 4.8f
                            if (weight < median) {
                                (weight - median) / (median - 4.4f)
                            } else {
                                (weight - median) / (5.3f - median)
                            }
                        }

                        in 56.1f..56.5f -> {
                            val median = 5.0f
                            if (weight < median) {
                                (weight - median) / (median - 4.5f)
                            } else {
                                (weight - median) / (5.4f - median)
                            }
                        }

                        in 56.6f..57.0f -> {
                            val median = 5.1f
                            if (weight < median) {
                                (weight - median) / (median - 4.6f)
                            } else {
                                (weight - median) / (5.6f - median)
                            }
                        }

                        in 57.1f..57.5f -> {
                            val median = 5.2f
                            if (weight < median) {
                                (weight - median) / (median - 4.8f)
                            } else {
                                (weight - median) / (5.7f - median)
                            }
                        }

                        in 57.6f..58.0f -> {
                            val median = 5.4f
                            if (weight < median) {
                                (weight - median) / (median - 4.9f)
                            } else {
                                (weight - median) / (5.9f - median)
                            }
                        }

                        in 58.1f..58.5f -> {
                            val median = 5.5f
                            if (weight < median) {
                                (weight - median) / (median - 5.0f)
                            } else {
                                (weight - median) / (6.0f - median)
                            }
                        }

                        in 58.6f..59.0f -> {
                            val median = 5.6f
                            if (weight < median) {
                                (weight - median) / (median - 5.1f)
                            } else {
                                (weight - median) / (6.2f - median)
                            }
                        }

                        in 59.1f..59.5f -> {
                            val median = 5.7f
                            if (weight < median) {
                                (weight - median) / (median - 5.3f)
                            } else {
                                (weight - median) / (6.3f - median)
                            }
                        }

                        in 59.6f..60.0f -> {
                            val median = 5.9f
                            if (weight < median) {
                                (weight - median) / (median - 5.4f)
                            } else {
                                (weight - median) / (6.4f - median)
                            }
                        }

                        in 60.1f..60.5f -> {
                            val median = 6.0f
                            if (weight < median) {
                                (weight - median) / (median - 5.5f)
                            } else {
                                (weight - median) / (6.6f - median)
                            }
                        }

                        in 60.6f..61.0f -> {
                            val median = 6.1f
                            if (weight < median) {
                                (weight - median) / (median - 5.6f)
                            } else {
                                (weight - median) / (6.7f - median)
                            }
                        }

                        in 61.1f..61.5f -> {
                            val median = 6.3f
                            if (weight < median) {
                                (weight - median) / (median - 5.7f)
                            } else {
                                (weight - median) / (6.9f - median)
                            }
                        }

                        in 61.6f..62.0f -> {
                            val median = 6.4f
                            if (weight < median) {
                                (weight - median) / (median - 5.8f)
                            } else {
                                (weight - median) / (7.0f - median)
                            }
                        }

                        in 62.1f..62.5f -> {
                            val median = 6.5f
                            if (weight < median) {
                                (weight - median) / (median - 5.9f)
                            } else {
                                (weight - median) / (7.1f - median)
                            }
                        }

                        in 62.6f..63.0f -> {
                            val median = 6.6f
                            if (weight < median) {
                                (weight - median) / (median - 6.0f)
                            } else {
                                (weight - median) / (7.3f - median)
                            }
                        }

                        in 63.1f..63.5f -> {
                            val median = 6.7f
                            if (weight < median) {
                                (weight - median) / (median - 6.2f)
                            } else {
                                (weight - median) / (7.4f - median)
                            }
                        }

                        in 63.6f..64.0f -> {
                            val median = 6.9f
                            if (weight < median) {
                                (weight - median) / (median - 6.3f)
                            } else {
                                (weight - median) / (7.5f - median)
                            }
                        }

                        in 64.1f..64.5f -> {
                            val median = 7.0f
                            if (weight < median) {
                                (weight - median) / (median - 6.4f)
                            } else {
                                (weight - median) / (7.6f - median)
                            }
                        }

                        in 64.6f..65.0f -> {
                            val median = 7.1f
                            if (weight < median) {
                                (weight - median) / (median - 6.5f)
                            } else {
                                (weight - median) / (7.8f - median)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.2f
                            if (weight < median) {
                                (weight - median) / (median - 6.6f)
                            } else {
                                (weight - median) / (7.9f - median)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.3f
                            if (weight < median) {
                                (weight - median) / (median - 6.7f)
                            } else {
                                (weight - median) / (8.0f - median)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (median - 6.8f)
                            } else {
                                (weight - median) / (8.1f - median)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (median - 6.9f)
                            } else {
                                (weight - median) / (8.3f - median)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (median - 7.0f)
                            } else {
                                (weight - median) / (8.4f - median)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (median - 7.1f)
                            } else {
                                (weight - median) / (8.5f - median)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (median - 7.2f)
                            } else {
                                (weight - median) / (8.6f - median)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (median - 7.3f)
                            } else {
                                (weight - median) / (8.7f - median)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (median - 7.4f)
                            } else {
                                (weight - median) / (8.8f - median)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (median - 7.5f)
                            } else {
                                (weight - median) / (9.0f - median)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (median - 7.6f)
                            } else {
                                (weight - median) / (9.1f - median)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (median - 7.7f)
                            } else {
                                (weight - median) / (9.2f - median)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (median - 7.7f)
                            } else {
                                (weight - median) / (9.3f - median)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (median - 7.8f)
                            } else {
                                (weight - median) / (9.4f - median)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (median - 7.9f)
                            } else {
                                (weight - median) / (9.5f - median)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (median - 8.0f)
                            } else {
                                (weight - median) / (9.6f - median)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (median - 8.1f)
                            } else {
                                (weight - median) / (9.7f - median)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (median - 8.2f)
                            } else {
                                (weight - median) / (9.8f - median)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (median - 8.3f)
                            } else {
                                (weight - median) / (9.9f - median)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (median - 8.4f)
                            } else {
                                (weight - median) / (10.0f - median)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (median - 8.5f)
                            } else {
                                (weight - median) / (10.1f - median)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (median - 8.5f)
                            } else {
                                (weight - median) / (10.2f - median)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (median - 8.6f)
                            } else {
                                (weight - median) / (10.3f - median)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (median - 8.7f)
                            } else {
                                (weight - median) / (10.4f - median)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (median - 8.8f)
                            } else {
                                (weight - median) / (10.5f - median)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (median - 8.9f)
                            } else {
                                (weight - median) / (10.6f - median)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (median - 9.0f)
                            } else {
                                (weight - median) / (10.7f - median)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (median - 9.1f)
                            } else {
                                (weight - median) / (10.8f - median)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (median - 9.1f)
                            } else {
                                (weight - median) / (10.9f - median)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (median - 9.2f)
                            } else {
                                (weight - median) / (11.0f - median)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (median - 9.3f)
                            } else {
                                (weight - median) / (11.2f - median)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (median - 9.4f)
                            } else {
                                (weight - median) / (11.3f - median)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (median - 9.5f)
                            } else {
                                (weight - median) / (11.4f - median)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 10.5f
                            if (weight < median) {
                                (weight - median) / (median - 9.6f)
                            } else {
                                (weight - median) / (11.5f - median)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (median - 9.7f)
                            } else {
                                (weight - median) / (11.6f - median)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (median - 9.8f)
                            } else {
                                (weight - median) / (11.8f - median)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (median - 9.9f)
                            } else {
                                (weight - median) / (11.9f - median)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (median - 10.1f)
                            } else {
                                (weight - median) / (12.0f - median)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (median - 10.2f)
                            } else {
                                (weight - median) / (12.1f - median)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.2f
                            if (weight < median) {
                                (weight - median) / (median - 10.3f)
                            } else {
                                (weight - median) / (12.3f - median)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (median - 10.4f)
                            } else {
                                (weight - median) / (12.4f - median)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (median - 10.5f)
                            } else {
                                (weight - median) / (12.6f - median)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (median - 10.6f)
                            } else {
                                (weight - median) / (12.7f - median)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 11.7f
                            if (weight < median) {
                                (weight - median) / (median - 10.7f)
                            } else {
                                (weight - median) / (12.8f - median)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (median - 10.9f)
                            } else {
                                (weight - median) / (13.0f - median)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (median - 11.0f)
                            } else {
                                (weight - median) / (13.1f - median)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (median - 11.1f)
                            } else {
                                (weight - median) / (13.2f - median)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.2f
                            if (weight < median) {
                                (weight - median) / (median - 11.2f)
                            } else {
                                (weight - median) / (13.4f - median)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (median - 11.3f)
                            } else {
                                (weight - median) / (13.5f - median)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (median - 11.4f)
                            } else {
                                (weight - median) / (13.7f - median)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (median - 11.5f)
                            } else {
                                (weight - median) / (13.8f - median)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 12.7f
                            if (weight < median) {
                                (weight - median) / (median - 11.7f)
                            } else {
                                (weight - median) / (13.9f - median)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (median - 11.8f)
                            } else {
                                (weight - median) / (14.1f - median)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (median - 11.9f)
                            } else {
                                (weight - median) / (14.2f - median)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (median - 12.0f)
                            } else {
                                (weight - median) / (14.3f - median)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.2f
                            if (weight < median) {
                                (weight - median) / (median - 12.1f)
                            } else {
                                (weight - median) / (14.5f - median)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (median - 12.2f)
                            } else {
                                (weight - median) / (14.6f - median)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (median - 12.3f)
                            } else {
                                (weight - median) / (14.7f - median)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (median - 12.4f)
                            } else {
                                (weight - median) / (14.9f - median)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 13.7f
                            if (weight < median) {
                                (weight - median) / (median - 12.6f)
                            } else {
                                (weight - median) / (15.0f - median)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (median - 12.7f)
                            } else {
                                (weight - median) / (15.2f - median)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (median - 12.8f)
                            } else {
                                (weight - median) / (15.3f - median)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (median - 12.9f)
                            } else {
                                (weight - median) / (15.4f - median)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.2f
                            if (weight < median) {
                                (weight - median) / (median - 13.0f)
                            } else {
                                (weight - median) / (15.6f - median)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (median - 13.1f)
                            } else {
                                (weight - median) / (15.7f - median)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (median - 13.2f)
                            } else {
                                (weight - median) / (15.9f - median)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.6f
                            if (weight < median) {
                                (weight - median) / (median - 13.4f)
                            } else {
                                (weight - median) / (16.0f - median)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (median - 13.5f)
                            } else {
                                (weight - median) / (16.2f - median)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (median - 13.6f)
                            } else {
                                (weight - median) / (16.3f - median)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.0f
                            if (weight < median) {
                                (weight - median) / (median - 13.7f)
                            } else {
                                (weight - median) / (16.5f - median)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (median - 13.9f)
                            } else {
                                (weight - median) / (16.6f - median)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.3f
                            if (weight < median) {
                                (weight - median) / (median - 14.0f)
                            } else {
                                (weight - median) / (16.8f - median)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (median - 14.1f)
                            } else {
                                (weight - median) / (16.9f - median)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.6f
                            if (weight < median) {
                                (weight - median) / (median - 14.3f)
                            } else {
                                (weight - median) / (17.1f - median)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (median - 14.4f)
                            } else {
                                (weight - median) / (17.3f - median)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 15.9f
                            if (weight < median) {
                                (weight - median) / (median - 14.5f)
                            } else {
                                (weight - median) / (17.5f - median)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (median - 14.7f)
                            } else {
                                (weight - median) / (17.6f - median)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.2f
                            if (weight < median) {
                                (weight - median) / (median - 14.8f)
                            } else {
                                (weight - median) / (17.8f - median)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (median - 15.0f)
                            } else {
                                (weight - median) / (18.0f - median)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.5f
                            if (weight < median) {
                                (weight - median) / (median - 15.1f)
                            } else {
                                (weight - median) / (18.2f - median)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 16.7f
                            if (weight < median) {
                                (weight - median) / (median - 15.3f)
                            } else {
                                (weight - median) / (18.4f - median)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (median - 15.4f)
                            } else {
                                (weight - median) / (18.5f - median)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (median - 15.6f)
                            } else {
                                (weight - median) / (18.7f - median)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.2f
                            if (weight < median) {
                                (weight - median) / (median - 15.7f)
                            } else {
                                (weight - median) / (18.9f - median)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.4f
                            if (weight < median) {
                                (weight - median) / (median - 15.9f)
                            } else {
                                (weight - median) / (19.1f - median)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.6f
                            if (weight < median) {
                                (weight - median) / (median - 16.0f)
                            } else {
                                (weight - median) / (19.3f - median)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (median - 16.2f)
                            } else {
                                (weight - median) / (19.5f - median)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (median - 16.4f)
                            } else {
                                (weight - median) / (19.7f - median)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.1f
                            if (weight < median) {
                                (weight - median) / (median - 16.5f)
                            } else {
                                (weight - median) / (20.0f - median)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.3f
                            if (weight < median) {
                                (weight - median) / (median - 16.7f)
                            } else {
                                (weight - median) / (20.2f - median)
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
                                (weight - median) / (median - 6.6f)
                            } else {
                                (weight - median) / (7.9f - median)
                            }
                        }

                        in 65.1f..65.5f -> {
                            val median = 7.4f
                            if (weight < median) {
                                (weight - median) / (median - 6.7f)
                            } else {
                                (weight - median) / (8.1f - median)
                            }
                        }

                        in 65.6f..66.0f -> {
                            val median = 7.5f
                            if (weight < median) {
                                (weight - median) / (median - 6.8f)
                            } else {
                                (weight - median) / (8.2f - median)
                            }
                        }

                        in 66.1f..66.5f -> {
                            val median = 7.6f
                            if (weight < median) {
                                (weight - median) / (median - 6.9f)
                            } else {
                                (weight - median) / (8.3f - median)
                            }
                        }

                        in 66.6f..67.0f -> {
                            val median = 7.7f
                            if (weight < median) {
                                (weight - median) / (median - 7.0f)
                            } else {
                                (weight - median) / (8.4f - median)
                            }
                        }

                        in 67.1f..67.5f -> {
                            val median = 7.8f
                            if (weight < median) {
                                (weight - median) / (median - 7.1f)
                            } else {
                                (weight - median) / (8.5f - median)
                            }
                        }

                        in 67.6f..68.0f -> {
                            val median = 7.9f
                            if (weight < median) {
                                (weight - median) / (median - 7.2f)
                            } else {
                                (weight - median) / (8.7f - median)
                            }
                        }

                        in 68.1f..68.5f -> {
                            val median = 8.0f
                            if (weight < median) {
                                (weight - median) / (median - 7.3f)
                            } else {
                                (weight - median) / (8.8f - median)
                            }
                        }

                        in 68.6f..69.0f -> {
                            val median = 8.1f
                            if (weight < median) {
                                (weight - median) / (median - 7.4f)
                            } else {
                                (weight - median) / (8.9f - median)
                            }
                        }

                        in 69.1f..69.5f -> {
                            val median = 8.2f
                            if (weight < median) {
                                (weight - median) / (median - 7.5f)
                            } else {
                                (weight - median) / (9.0f - median)
                            }
                        }

                        in 69.6f..70.0f -> {
                            val median = 8.3f
                            if (weight < median) {
                                (weight - median) / (median - 7.6f)
                            } else {
                                (weight - median) / (9.1f - median)
                            }
                        }

                        in 70.1f..70.5f -> {
                            val median = 8.4f
                            if (weight < median) {
                                (weight - median) / (median - 7.7f)
                            } else {
                                (weight - median) / (9.2f - median)
                            }
                        }

                        in 70.6f..71.0f -> {
                            val median = 8.5f
                            if (weight < median) {
                                (weight - median) / (median - 7.8f)
                            } else {
                                (weight - median) / (9.3f - median)
                            }
                        }

                        in 71.1f..71.5f -> {
                            val median = 8.6f
                            if (weight < median) {
                                (weight - median) / (median - 7.9f)
                            } else {
                                (weight - median) / (9.4f - median)
                            }
                        }

                        in 71.6f..72.0f -> {
                            val median = 8.7f
                            if (weight < median) {
                                (weight - median) / (median - 8.0f)
                            } else {
                                (weight - median) / (9.5f - median)
                            }
                        }

                        in 72.1f..72.5f -> {
                            val median = 8.8f
                            if (weight < median) {
                                (weight - median) / (median - 8.1f)
                            } else {
                                (weight - median) / (9.7f - median)
                            }
                        }

                        in 72.6f..73.0f -> {
                            val median = 8.9f
                            if (weight < median) {
                                (weight - median) / (median - 8.1f)
                            } else {
                                (weight - median) / (9.8f - median)
                            }
                        }

                        in 73.1f..73.5f -> {
                            val median = 9.0f
                            if (weight < median) {
                                (weight - median) / (median - 8.2f)
                            } else {
                                (weight - median) / (9.9f - median)
                            }
                        }

                        in 73.6f..74.0f -> {
                            val median = 9.1f
                            if (weight < median) {
                                (weight - median) / (median - 8.3f)
                            } else {
                                (weight - median) / (10.0f - median)
                            }
                        }

                        in 74.1f..74.5f -> {
                            val median = 9.2f
                            if (weight < median) {
                                (weight - median) / (median - 8.4f)
                            } else {
                                (weight - median) / (10.1f - median)
                            }
                        }

                        in 74.6f..75.0f -> {
                            val median = 9.3f
                            if (weight < median) {
                                (weight - median) / (median - 8.5f)
                            } else {
                                (weight - median) / (10.2f - median)
                            }
                        }

                        in 75.1f..75.5f -> {
                            val median = 9.4f
                            if (weight < median) {
                                (weight - median) / (median - 8.6f)
                            } else {
                                (weight - median) / (10.3f - median)
                            }
                        }

                        in 75.6f..76.0f -> {
                            val median = 9.5f
                            if (weight < median) {
                                (weight - median) / (median - 8.7f)
                            } else {
                                (weight - median) / (10.4f - median)
                            }
                        }

                        in 76.1f..76.5f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (median - 8.7f)
                            } else {
                                (weight - median) / (10.5f - median)
                            }
                        }

                        in 76.6f..77.0f -> {
                            val median = 9.6f
                            if (weight < median) {
                                (weight - median) / (median - 8.8f)
                            } else {
                                (weight - median) / (10.6f - median)
                            }
                        }

                        in 77.1f..77.5f -> {
                            val median = 9.7f
                            if (weight < median) {
                                (weight - median) / (median - 8.9f)
                            } else {
                                (weight - median) / (10.7f - median)
                            }
                        }

                        in 77.6f..78.0f -> {
                            val median = 9.8f
                            if (weight < median) {
                                (weight - median) / (median - 9.0f)
                            } else {
                                (weight - median) / (10.8f - median)
                            }
                        }

                        in 78.1f..78.5f -> {
                            val median = 9.9f
                            if (weight < median) {
                                (weight - median) / (median - 9.1f)
                            } else {
                                (weight - median) / (10.9f - median)
                            }
                        }

                        in 78.6f..79.0f -> {
                            val median = 10.0f
                            if (weight < median) {
                                (weight - median) / (median - 9.2f)
                            } else {
                                (weight - median) / (11.0f - median)
                            }
                        }

                        in 79.1f..79.5f -> {
                            val median = 10.1f
                            if (weight < median) {
                                (weight - median) / (median - 9.3f)
                            } else {
                                (weight - median) / (11.1f - median)
                            }
                        }

                        in 79.6f..80.0f -> {
                            val median = 10.2f
                            if (weight < median) {
                                (weight - median) / (median - 9.4f)
                            } else {
                                (weight - median) / (11.2f - median)
                            }
                        }

                        in 80.1f..80.5f -> {
                            val median = 10.3f
                            if (weight < median) {
                                (weight - median) / (median - 9.5f)
                            } else {
                                (weight - median) / (11.3f - median)
                            }
                        }

                        in 80.6f..81.0f -> {
                            val median = 10.4f
                            if (weight < median) {
                                (weight - median) / (median - 9.6f)
                            } else {
                                (weight - median) / (11.4f - median)
                            }
                        }

                        in 81.1f..81.5f -> {
                            val median = 10.6f
                            if (weight < median) {
                                (weight - median) / (median - 9.7f)
                            } else {
                                (weight - median) / (11.6f - median)
                            }
                        }

                        in 81.6f..82.0f -> {
                            val median = 10.7f
                            if (weight < median) {
                                (weight - median) / (median - 9.8f)
                            } else {
                                (weight - median) / (11.7f - median)
                            }
                        }

                        in 82.1f..82.5f -> {
                            val median = 10.8f
                            if (weight < median) {
                                (weight - median) / (median - 9.9f)
                            } else {
                                (weight - median) / (11.8f - median)
                            }
                        }

                        in 82.6f..83.0f -> {
                            val median = 10.9f
                            if (weight < median) {
                                (weight - median) / (median - 10.0f)
                            } else {
                                (weight - median) / (11.9f - median)
                            }
                        }

                        in 83.1f..83.5f -> {
                            val median = 11.0f
                            if (weight < median) {
                                (weight - median) / (median - 10.1f)
                            } else {
                                (weight - median) / (12.1f - median)
                            }
                        }

                        in 83.6f..84.0f -> {
                            val median = 11.1f
                            if (weight < median) {
                                (weight - median) / (median - 10.2f)
                            } else {
                                (weight - median) / (12.2f - median)
                            }
                        }

                        in 84.1f..84.5f -> {
                            val median = 11.3f
                            if (weight < median) {
                                (weight - median) / (median - 10.3f)
                            } else {
                                (weight - median) / (12.3f - median)
                            }
                        }

                        in 84.6f..85.0f -> {
                            val median = 11.4f
                            if (weight < median) {
                                (weight - median) / (median - 10.4f)
                            } else {
                                (weight - median) / (12.5f - median)
                            }
                        }

                        in 85.1f..85.5f -> {
                            val median = 11.5f
                            if (weight < median) {
                                (weight - median) / (median - 10.6f)
                            } else {
                                (weight - median) / (12.6f - median)
                            }
                        }

                        in 85.6f..86.0f -> {
                            val median = 11.6f
                            if (weight < median) {
                                (weight - median) / (median - 10.7f)
                            } else {
                                (weight - median) / (12.7f - median)
                            }
                        }

                        in 86.1f..86.5f -> {
                            val median = 11.8f
                            if (weight < median) {
                                (weight - median) / (median - 10.8f)
                            } else {
                                (weight - median) / (12.9f - median)
                            }
                        }

                        in 86.6f..87.0f -> {
                            val median = 11.9f
                            if (weight < median) {
                                (weight - median) / (median - 10.9f)
                            } else {
                                (weight - median) / (13.0f - median)
                            }
                        }

                        in 87.1f..87.5f -> {
                            val median = 12.0f
                            if (weight < median) {
                                (weight - median) / (median - 11.0f)
                            } else {
                                (weight - median) / (13.2f - median)
                            }
                        }

                        in 87.6f..88.0f -> {
                            val median = 12.1f
                            if (weight < median) {
                                (weight - median) / (median - 11.1f)
                            } else {
                                (weight - median) / (13.3f - median)
                            }
                        }

                        in 88.1f..88.5f -> {
                            val median = 12.3f
                            if (weight < median) {
                                (weight - median) / (median - 11.2f)
                            } else {
                                (weight - median) / (13.4f - median)
                            }
                        }

                        in 88.6f..89.0f -> {
                            val median = 12.4f
                            if (weight < median) {
                                (weight - median) / (median - 11.4f)
                            } else {
                                (weight - median) / (13.6f - median)
                            }
                        }

                        in 89.1f..89.5f -> {
                            val median = 12.5f
                            if (weight < median) {
                                (weight - median) / (median - 11.5f)
                            } else {
                                (weight - median) / (13.7f - median)
                            }
                        }

                        in 89.6f..90.0f -> {
                            val median = 12.6f
                            if (weight < median) {
                                (weight - median) / (median - 11.6f)
                            } else {
                                (weight - median) / (13.8f - median)
                            }
                        }

                        in 90.1f..90.5f -> {
                            val median = 12.8f
                            if (weight < median) {
                                (weight - median) / (median - 11.7f)
                            } else {
                                (weight - median) / (14.0f - median)
                            }
                        }

                        in 90.6f..91.0f -> {
                            val median = 12.9f
                            if (weight < median) {
                                (weight - median) / (median - 11.8f)
                            } else {
                                (weight - median) / (14.1f - median)
                            }
                        }

                        in 91.1f..91.5f -> {
                            val median = 13.0f
                            if (weight < median) {
                                (weight - median) / (median - 11.9f)
                            } else {
                                (weight - median) / (14.3f - median)
                            }
                        }

                        in 91.6f..92.0f -> {
                            val median = 13.1f
                            if (weight < median) {
                                (weight - median) / (median - 12.0f)
                            } else {
                                (weight - median) / (14.4f - median)
                            }
                        }

                        in 92.1f..92.5f -> {
                            val median = 13.3f
                            if (weight < median) {
                                (weight - median) / (median - 12.1f)
                            } else {
                                (weight - median) / (14.5f - median)
                            }
                        }

                        in 92.6f..93.0f -> {
                            val median = 13.4f
                            if (weight < median) {
                                (weight - median) / (median - 12.3f)
                            } else {
                                (weight - median) / (14.7f - median)
                            }
                        }

                        in 93.1f..93.5f -> {
                            val median = 13.5f
                            if (weight < median) {
                                (weight - median) / (median - 12.4f)
                            } else {
                                (weight - median) / (14.8f - median)
                            }
                        }

                        in 93.6f..94.0f -> {
                            val median = 13.6f
                            if (weight < median) {
                                (weight - median) / (median - 12.5f)
                            } else {
                                (weight - median) / (14.9f - median)
                            }
                        }

                        in 94.1f..94.5f -> {
                            val median = 13.8f
                            if (weight < median) {
                                (weight - median) / (median - 12.6f)
                            } else {
                                (weight - median) / (15.1f - median)
                            }
                        }

                        in 94.6f..95.0f -> {
                            val median = 13.9f
                            if (weight < median) {
                                (weight - median) / (median - 12.7f)
                            } else {
                                (weight - median) / (15.2f - median)
                            }
                        }

                        in 95.1f..95.5f -> {
                            val median = 14.0f
                            if (weight < median) {
                                (weight - median) / (median - 12.8f)
                            } else {
                                (weight - median) / (15.4f - median)
                            }
                        }

                        in 95.6f..96.0f -> {
                            val median = 14.1f
                            if (weight < median) {
                                (weight - median) / (median - 12.9f)
                            } else {
                                (weight - median) / (15.5f - median)
                            }
                        }

                        in 96.1f..96.5f -> {
                            val median = 14.3f
                            if (weight < median) {
                                (weight - median) / (median - 13.1f)
                            } else {
                                (weight - median) / (15.6f - median)
                            }
                        }

                        in 96.6f..97.0f -> {
                            val median = 14.4f
                            if (weight < median) {
                                (weight - median) / (median - 13.2f)
                            } else {
                                (weight - median) / (15.8f - median)
                            }
                        }

                        in 97.1f..97.5f -> {
                            val median = 14.5f
                            if (weight < median) {
                                (weight - median) / (median - 13.3f)
                            } else {
                                (weight - median) / (15.9f - median)
                            }
                        }

                        in 97.6f..98.0f -> {
                            val median = 14.7f
                            if (weight < median) {
                                (weight - median) / (median - 13.4f)
                            } else {
                                (weight - median) / (16.1f - median)
                            }
                        }

                        in 98.1f..98.5f -> {
                            val median = 14.8f
                            if (weight < median) {
                                (weight - median) / (median - 13.5f)
                            } else {
                                (weight - median) / (16.2f - median)
                            }
                        }

                        in 98.6f..99.0f -> {
                            val median = 14.9f
                            if (weight < median) {
                                (weight - median) / (median - 13.7f)
                            } else {
                                (weight - median) / (16.4f - median)
                            }
                        }

                        in 99.1f..99.5f -> {
                            val median = 15.1f
                            if (weight < median) {
                                (weight - median) / (median - 13.8f)
                            } else {
                                (weight - median) / (16.5f - median)
                            }
                        }

                        in 99.6f..100.0f -> {
                            val median = 15.2f
                            if (weight < median) {
                                (weight - median) / (median - 13.9f)
                            } else {
                                (weight - median) / (16.7f - median)
                            }
                        }

                        in 100.1f..100.5f -> {
                            val median = 15.4f
                            if (weight < median) {
                                (weight - median) / (median - 14.1f)
                            } else {
                                (weight - median) / (16.9f - median)
                            }
                        }

                        in 100.6f..101.0f -> {
                            val median = 15.5f
                            if (weight < median) {
                                (weight - median) / (median - 14.2f)
                            } else {
                                (weight - median) / (17.0f - median)
                            }
                        }

                        in 101.1f..101.5f -> {
                            val median = 15.7f
                            if (weight < median) {
                                (weight - median) / (median - 14.3f)
                            } else {
                                (weight - median) / (17.2f - median)
                            }
                        }

                        in 101.6f..102.0f -> {
                            val median = 15.8f
                            if (weight < median) {
                                (weight - median) / (median - 14.5f)
                            } else {
                                (weight - median) / (17.4f - median)
                            }
                        }

                        in 102.1f..102.5f -> {
                            val median = 16.0f
                            if (weight < median) {
                                (weight - median) / (median - 14.6f)
                            } else {
                                (weight - median) / (17.5f - median)
                            }
                        }

                        in 102.6f..103.0f -> {
                            val median = 16.1f
                            if (weight < median) {
                                (weight - median) / (median - 14.7f)
                            } else {
                                (weight - median) / (17.7f - median)
                            }
                        }

                        in 103.1f..103.5f -> {
                            val median = 16.3f
                            if (weight < median) {
                                (weight - median) / (median - 14.9f)
                            } else {
                                (weight - median) / (17.9f - median)
                            }
                        }

                        in 103.6f..104.0f -> {
                            val median = 16.4f
                            if (weight < median) {
                                (weight - median) / (median - 15.0f)
                            } else {
                                (weight - median) / (18.1f - median)
                            }
                        }

                        in 104.1f..104.5f -> {
                            val median = 16.6f
                            if (weight < median) {
                                (weight - median) / (median - 15.2f)
                            } else {
                                (weight - median) / (18.2f - median)
                            }
                        }

                        in 104.6f..105.0f -> {
                            val median = 16.8f
                            if (weight < median) {
                                (weight - median) / (median - 15.3f)
                            } else {
                                (weight - median) / (18.4f - median)
                            }
                        }

                        in 105.1f..105.5f -> {
                            val median = 16.9f
                            if (weight < median) {
                                (weight - median) / (median - 15.5f)
                            } else {
                                (weight - median) / (18.6f - median)
                            }
                        }

                        in 105.6f..106.0f -> {
                            val median = 17.1f
                            if (weight < median) {
                                (weight - median) / (median - 15.6f)
                            } else {
                                (weight - median) / (18.8f - median)
                            }
                        }

                        in 106.1f..106.5f -> {
                            val median = 17.3f
                            if (weight < median) {
                                (weight - median) / (median - 15.8f)
                            } else {
                                (weight - median) / (19.0f - median)
                            }
                        }

                        in 106.6f..107.0f -> {
                            val median = 17.5f
                            if (weight < median) {
                                (weight - median) / (median - 15.9f)
                            } else {
                                (weight - median) / (19.2f - median)
                            }
                        }

                        in 107.1f..107.5f -> {
                            val median = 17.7f
                            if (weight < median) {
                                (weight - median) / (median - 16.1f)
                            } else {
                                (weight - median) / (19.4f - median)
                            }
                        }

                        in 107.6f..108.0f -> {
                            val median = 17.8f
                            if (weight < median) {
                                (weight - median) / (median - 16.3f)
                            } else {
                                (weight - median) / (19.6f - median)
                            }
                        }

                        in 108.1f..108.5f -> {
                            val median = 18.0f
                            if (weight < median) {
                                (weight - median) / (median - 16.4f)
                            } else {
                                (weight - median) / (19.8f - median)
                            }
                        }

                        in 108.6f..109.0f -> {
                            val median = 18.2f
                            if (weight < median) {
                                (weight - median) / (median - 16.6f)
                            } else {
                                (weight - median) / (20.0f - median)
                            }
                        }

                        in 109.1f..109.5f -> {
                            val median = 18.4f
                            if (weight < median) {
                                (weight - median) / (median - 16.8f)
                            } else {
                                (weight - median) / (20.3f - median)
                            }
                        }

                        in 109.6f..110.0f -> {
                            val median = 18.6f
                            if (weight < median) {
                                (weight - median) / (median - 17.0f)
                            } else {
                                (weight - median) / (20.2f - median)
                            }
                        }

                        in 110.1f..110.5f -> {
                            val median = 18.8f
                            if (weight < median) {
                                (weight - median) / (median - 17.1f)
                            } else {
                                (weight - median) / (20.7f - median)
                            }
                        }

                        in 110.6f..111.0f -> {
                            val median = 19.0f
                            if (weight < median) {
                                (weight - median) / (median - 17.3f)
                            } else {
                                (weight - median) / (20.9f - median)
                            }
                        }

                        in 111.1f..111.5f -> {
                            val median = 19.2f
                            if (weight < median) {
                                (weight - median) / (median - 17.5f)
                            } else {
                                (weight - median) / (21.2f - median)
                            }
                        }

                        in 111.6f..112.0f -> {
                            val median = 19.4f
                            if (weight < median) {
                                (weight - median) / (median - 17.7f)
                            } else {
                                (weight - median) / (21.4f - median)
                            }
                        }

                        in 112.1f..112.5f -> {
                            val median = 19.6f
                            if (weight < median) {
                                (weight - median) / (median - 17.9f)
                            } else {
                                (weight - median) / (21.6f - median)
                            }
                        }

                        in 112.6f..113.0f -> {
                            val median = 19.8f
                            if (weight < median) {
                                (weight - median) / (median - 18.0f)
                            } else {
                                (weight - median) / (21.8f - median)
                            }
                        }

                        in 113.1f..113.5f -> {
                            val median = 20.0f
                            if (weight < median) {
                                (weight - median) / (median - 18.2f)
                            } else {
                                (weight - median) / (22.1f - median)
                            }
                        }

                        in 113.6f..114.0f -> {
                            val median = 20.2f
                            if (weight < median) {
                                (weight - median) / (median - 18.4f)
                            } else {
                                (weight - median) / (22.3f - median)
                            }
                        }

                        in 114.1f..114.5f -> {
                            val median = 20.5f
                            if (weight < median) {
                                (weight - median) / (median - 18.6f)
                            } else {
                                (weight - median) / (22.6f - median)
                            }
                        }

                        in 114.6f..115.0f -> {
                            val median = 20.7f
                            if (weight < median) {
                                (weight - median) / (median - 18.8f)
                            } else {
                                (weight - median) / (22.8f - median)
                            }
                        }

                        in 115.1f..115.5f -> {
                            val median = 20.9f
                            if (weight < median) {
                                (weight - median) / (median - 19.0f)
                            } else {
                                (weight - median) / (23.0f - median)
                            }
                        }

                        in 115.6f..116.0f -> {
                            val median = 21.1f
                            if (weight < median) {
                                (weight - median) / (median - 19.2f)
                            } else {
                                (weight - median) / (23.3f - median)
                            }
                        }

                        in 116.1f..116.5f -> {
                            val median = 21.3f
                            if (weight < median) {
                                (weight - median) / (median - 19.4f)
                            } else {
                                (weight - median) / (23.5f - median)
                            }
                        }

                        in 116.6f..117.0f -> {
                            val median = 21.5f
                            if (weight < median) {
                                (weight - median) / (median - 19.6f)
                            } else {
                                (weight - median) / (23.8f - median)
                            }
                        }

                        in 117.1f..117.5f -> {
                            val median = 21.7f
                            if (weight < median) {
                                (weight - median) / (median - 19.8f)
                            } else {
                                (weight - median) / (24.0f - median)
                            }
                        }

                        in 117.6f..118.0f -> {
                            val median = 22.0f
                            if (weight < median) {
                                (weight - median) / (median - 19.9f)
                            } else {
                                (weight - median) / (24.2f - median)
                            }
                        }

                        in 118.1f..118.5f -> {
                            val median = 22.2f
                            if (weight < median) {
                                (weight - median) / (median - 20.1f)
                            } else {
                                (weight - median) / (24.5f - median)
                            }
                        }

                        in 118.6f..119.0f -> {
                            val median = 22.4f
                            if (weight < median) {
                                (weight - median) / (median - 20.3f)
                            } else {
                                (weight - median) / (24.7f - median)
                            }
                        }

                        in 119.1f..119.5f -> {
                            val median = 22.6f
                            if (weight < median) {
                                (weight - median) / (median - 20.5f)
                            } else {
                                (weight - median) / (25.0f - median)
                            }
                        }

                        in 119.6f..120.0f -> {
                            val median = 22.8f
                            if (weight < median) {
                                (weight - median) / (median - 20.7f)
                            } else {
                                (weight - median) / (25.2f - median)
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

    val rounded = String.format("%.2f", number)

    if(rounded.contains(",")){
        return rounded.replace(",", ".").toFloat()
    }

    return rounded.toFloat()
}

fun getValueBBMT(value: Float): String {
    return when {
        value < -3.0f -> "Gizi Buruk"
        value in -3.0f..<-2.0f -> "Gizi Kurang"
        value in -2.0f..1.0f -> "Normal"
        value in 1.01f..2.0f -> "Berisiko Gizi Lebih"
        value in 2.01f..3.0f -> "Gizi Lebih"
        else -> "Obesitas"
    }
}