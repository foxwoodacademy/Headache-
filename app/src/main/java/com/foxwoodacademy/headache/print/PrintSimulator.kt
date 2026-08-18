package com.foxwoodacademy.headache.print

import android.content.Context
import java.io.File
import java.io.FileOutputStream

object PrintSimulator {
    fun simulatePrint(context: Context, title: String, content: String): File {
        val file = File(context.filesDir, "print_preview.txt")
        FileOutputStream(file).use { it.write(("--- $title ---\n" + content).toByteArray(Charsets.UTF_8)) }
        return file
    }
}
