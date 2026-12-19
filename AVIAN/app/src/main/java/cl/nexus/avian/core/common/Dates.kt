package cl.nexus.avian.core.common

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val utc = TimeZone.getTimeZone("UTC")

fun formatDate(utcMillis: Long): String =
    SimpleDateFormat("dd-MM-yyyy", Locale("es", "CL")).apply { timeZone = utc }.format(Date(utcMillis))

/** Medianoche UTC del día local actual (formato que usa DatePicker). */
fun todayUtcMillis(): Long {
    val l = Calendar.getInstance()
    val u = Calendar.getInstance(utc)
    u.clear()
    u.set(l.get(Calendar.YEAR), l.get(Calendar.MONTH), l.get(Calendar.DAY_OF_MONTH))
    return u.timeInMillis
}
