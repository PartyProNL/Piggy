package me.partypronl.piggy.domain.util

import kotlinx.datetime.Clock
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn

fun Month.getNextMonth(): Month =
    Month.entries[(this.ordinal + 1) % Month.entries.size]

fun Month.getPreviousMonth(): Month =
    Month.entries[(this.ordinal + Month.entries.size - 1) % Month.entries.size]

fun Month.isCurrentMonth(): Boolean =
    this == Clock.System.todayIn(TimeZone.currentSystemDefault()).month

fun Month.getAmountOfDays(): Int = when (this) {
    Month.JANUARY, Month.MARCH, Month.MAY, Month.JULY, Month.AUGUST, Month.OCTOBER, Month.DECEMBER -> 31
    Month.APRIL, Month.JUNE, Month.SEPTEMBER, Month.NOVEMBER -> 30
    Month.FEBRUARY -> 28
}

fun Month.getDaysPassed(): Int = if (this.isCurrentMonth()) {
    Clock.System.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
        .dayOfMonth
} else {
    this.getAmountOfDays()
}
