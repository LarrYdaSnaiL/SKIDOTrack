package com.skidotrack.skidotrack.functions

import android.content.Context
import java.io.BufferedReader
import java.io.InputStreamReader

fun readCsvAndSetColumns(context: Context, docId: Int): List<FormulaTester> {
    val data = mutableListOf<FormulaTester>()
    val inputStream = context.resources.openRawResource(docId)
    val reader = BufferedReader(InputStreamReader(inputStream))
    reader.readLine()

    var line: String? = reader.readLine()
    while (line != null) {
        val columns = line.split(";")
        if (columns.size > 9) { // Ensure there are enough columns
            val col0 = columns[0]
            val col7 = columns[7]
            val col8 = columns[8]
            val col9 = columns[9]
            data.add(FormulaTester(col0, col7, col8, col9))
        }
        line = reader.readLine()
    }
    return data
}
