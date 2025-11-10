package me.partypronl.piggy.domain.summary.model

data class Summary(
    val budgetLeft: Int,
    val budgetProgress: Float,
    val income: Int,
    val expenses: Int,
)
