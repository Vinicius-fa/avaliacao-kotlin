package com.example.myapplication.util

import java.util.Locale

object TimeFormatter {

    fun formatMinutesSeconds(totalMillis: Long): String {
        val totalSeconds = totalMillis / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60
        return String.format(Locale.getDefault(), "%dmin %02ds", minutes, seconds)
    }

    fun formatTaktTimeSeconds(taktMillis: Long): String {
        val seconds = taktMillis / 1000.0
        return String.format(Locale.getDefault(), "%.2f s", seconds)
    }
}
