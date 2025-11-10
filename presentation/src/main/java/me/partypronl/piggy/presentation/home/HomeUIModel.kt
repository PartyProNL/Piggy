package me.partypronl.piggy.presentation.home

import kotlinx.datetime.Clock
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

data class HomeUIModel(
    val selectedMonth: Month = Clock.System.todayIn(TimeZone.currentSystemDefault()).month, // TODO this kind of month doesnt hold a year!
    val summary: HomeSummaryUIModel? = null,
)

data class HomeSummaryUIModel(
    val budgetLeft: Int,
    val budgetProgress: Float,
    val spent: Int,
    val income: Int,
)
