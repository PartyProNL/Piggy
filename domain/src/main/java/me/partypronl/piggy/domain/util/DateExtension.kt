package me.partypronl.piggy.domain.util

import kotlinx.datetime.Clock
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

fun Month.getNextMonth(): Month =
    Month.entries[(this.ordinal + 1) % Month.entries.size]

fun Month.getPreviousMonth(): Month =
    Month.entries[(this.ordinal + Month.entries.size - 1) % Month.entries.size]

fun Month.isCurrentMonth(): Boolean =
    this == Clock.System.todayIn(TimeZone.currentSystemDefault()).month
