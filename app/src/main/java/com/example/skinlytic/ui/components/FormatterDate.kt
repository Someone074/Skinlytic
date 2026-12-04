package com.example.skinlytic.ui.components

import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val esLocale = Locale("es", "ES")

fun formatDateDotMonthYear(millis: Long): String {
    val formatter = SimpleDateFormat("dd MMM yyyy", esLocale).apply {
        timeZone = TimeZone.getDefault()
    }
    val cleanText = formatter.format(Date(millis)).replace(".", "").trim()
    val parts = cleanText.split(Regex("\\s+"))
    return if (parts.size >= 3) {
        val day = parts[0].padStart(2, '0')
        val month = parts[1].uppercase(esLocale)
        val year = parts[2]
        "$day.$month.$year"
    } else {
        cleanText.uppercase(esLocale)
    }
}

fun parseDateDotMonthYearToMillis(input: String): Long? {
    val cleaned = input.trim().uppercase(esLocale)
    val parts = cleaned.split(".")
    if (parts.size != 3) return null

    val normalized = "${parts[0].padStart(2, '0')} ${parts[1].lowercase(esLocale)} ${parts[2]}"
    val parser = SimpleDateFormat("dd MMM yyyy", esLocale).apply {
        isLenient = false
        timeZone = TimeZone.getDefault()
    }
    val pos = ParsePosition(0)
    val parsedDate = parser.parse(normalized, pos)
    if (parsedDate == null || pos.index != normalized.length) return null

    return Calendar.getInstance().apply {
        time = parsedDate
        set(Calendar.HOUR_OF_DAY, 12)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
}