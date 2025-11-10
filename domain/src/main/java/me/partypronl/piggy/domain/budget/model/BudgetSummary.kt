package me.partypronl.piggy.domain.budget.model

data class BudgetSummary(
    val budget: Int,
    val spentPercentage: Float,
    val expectedPercentage: Float,
    val expectedLeftoverAmount: Int,
)
