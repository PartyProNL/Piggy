package me.partypronl.piggy.presentation.budget

import kotlinx.datetime.Clock
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

data class BudgetUIModel(
    val selectedMonth: Month = Clock.System.todayIn(TimeZone.currentSystemDefault()).month, // TODO this kind of month doesnt hold a year!
    val summary: BudgetSummaryUIModel? = null,
)

data class BudgetSummaryUIModel(
    val budget: Int,
    val currentSpentPercentage: Float,
    val expectedSpentPercentage: Float,
    val expectedLeftoverAmount: Int,
)
