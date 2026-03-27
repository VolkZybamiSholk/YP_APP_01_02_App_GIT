package ru.vanukov.myfirstapp.util

import com.google.firebase.crashlytics.buildtools.reloc.org.apache.http.client.utils.DateUtils.formatDate
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {
    private val format = SimpleDateFormat("d MMM в HH:mm", Locale("ru"))

    fun formatDate(date: com.google.type.Date): String {
        return format.format(date)
    }

    fun currentDateTime(): String {
        return formatDate(Date())
    }
}
