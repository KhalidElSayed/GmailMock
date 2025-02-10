package com.kelsayed.coreui.functional

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

fun String.getInitials(): String {
    return split(" ")
        .mapNotNull { it.firstOrNull()?.uppercase() }
        .joinToString("")
}

fun String.toFormattedDate(): String {
    val input =  SimpleDateFormat("yyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
    input.timeZone = TimeZone.getTimeZone("UTC")

    val output =  SimpleDateFormat("MMM dd", Locale.getDefault())

    return try {
        input.parse(this)?.let { output.format(it) }.orEmpty()
    } catch (e: Exception) {
        ""
    }
}