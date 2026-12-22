package io.github.museakheeyyy.muse.shared.utils

import io.github.museakheeyyy.muse.shared.db.historyYearMonthPattern
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

fun formatHistoryMonth(
    playedAt: Long,
    locale: Locale = Locale.getDefault(),
): String =
    DateTimeFormatter
        .ofPattern(historyYearMonthPattern(locale), locale)
        .format(Instant.ofEpochMilli(playedAt).atZone(ZoneId.systemDefault()))
