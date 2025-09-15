package me.partypronl.piggy.domain.budget.model

import kotlinx.datetime.Month

data class Budget(
    val amount: Int,
    val month: Month,
)
