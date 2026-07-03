package com.chintu.stopwatch_app.utils

object TimeFormatter {

    fun formatTime(milliseconds: Long): String {

        val minutes = (milliseconds / 60000)
        val seconds = (milliseconds % 60000) / 1000
        val millis = milliseconds % 1000

        return String.format(
            "%02d : %02d : %03d",
            minutes,
            seconds,
            millis
        )
    }
}