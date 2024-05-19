package com.susaidsekuad.skidotrack.functions

import android.os.Build
import androidx.annotation.RequiresApi


@RequiresApi(Build.VERSION_CODES.O)
fun calculateTPU(height: Float, birthDate: String): Float {
    return when (totalMonths(birthDate)) {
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
            val median = 87.8f
            if (height < median) {
                (height - median) / (height - 84.8f)
            } else {
                (height - median) / (height - 90.9f)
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

        else -> {
            0f
        }
    }
}