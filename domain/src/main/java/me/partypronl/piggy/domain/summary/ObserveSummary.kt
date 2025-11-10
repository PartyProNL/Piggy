package me.partypronl.piggy.domain.summary

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.datetime.Month
import me.partypronl.piggy.domain.budget.ObserveBudget
import me.partypronl.piggy.domain.budget.model.Budget
import me.partypronl.piggy.domain.summary.model.Summary
import me.partypronl.piggy.domain.tracking.ObserveAmounts
import me.partypronl.piggy.domain.tracking.model.Amount
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory

@Factory
class ObserveSummary(
    private val observeBudget: ObserveBudget,
    private val observeAmounts: ObserveAmounts,
) {

    operator fun invoke(month: Month): Flow<Summary> {
        return combine(
            observeBudget(month),
            observeAmounts(
                month = month,
                typeFilter = null,
            ),
        ) { budget, amounts ->
            buildSummary(budget, amounts)
        }
    }

    private fun buildSummary(budget: Budget, amounts: List<Amount>): Summary {
        val income = amounts.filter { it.type == AmountType.Income }.sumOf { it.amount }
        val expenses = amounts.filter { it.type == AmountType.Expense }.sumOf { it.amount }

        return Summary(
            budgetLeft = (budget.amount - expenses).coerceAtLeast(0),
            budgetProgress = (expenses / budget.amount.toFloat()).coerceAtMost(1.0F),
            income = income,
            expenses = expenses,
        )
    }
}
