package me.partypronl.piggy.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import me.partypronl.piggy.R
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun formatDate(
    date: Instant,
    todayText: String = stringResource(R.string.date_input_today),
    yesterdayText: String = stringResource(R.string.date_input_yesterday),
): String {
    return remember(date) {
        val zone = TimeZone.currentSystemDefault()
        val today = Clock.System.todayIn(zone)

        when (val localDate = date.toLocalDateTime(zone).date) {
            today -> todayText
            today.minus(1, DateTimeUnit.DAY) -> yesterdayText
            else -> {
                val javaLocalDate = java.time.LocalDate.of(
                    localDate.year,
                    localDate.monthNumber,
                    localDate.dayOfMonth
                )

                javaLocalDate.format(
                    DateTimeFormatter.ofPattern("d MMM yyyy", Locale.getDefault())
                )
            }
        }
    }
}

@Composable
fun formatAmount(amount: Int): String {
    val format = stringResource(R.string.track_new_amount_amount_value_format)

    return remember(amount) {
        val euros = amount / 100
        val cents = amount % 100
        format.format(euros, cents.toString().padStart(2, '0'))
    }
}

fun formatPercentage(percentage: Float): String {
    return String.format("%.1f%%", percentage * 100)
}
