package me.partypronl.piggy.domain.budget

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.datetime.Month
import me.partypronl.piggy.domain.budget.model.Budget
import me.partypronl.piggy.domain.budget.model.BudgetSummary
import me.partypronl.piggy.domain.tracking.ObserveAmounts
import me.partypronl.piggy.domain.tracking.model.Amount
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.domain.util.getAmountOfDays
import me.partypronl.piggy.domain.util.getDaysPassed
import org.koin.core.annotation.Factory

@Factory
class ObserveBudgetSummary(
    private val observeBudget: ObserveBudget,
    private val observeAmounts: ObserveAmounts,
) {

    operator fun invoke(month: Month): Flow<BudgetSummary> {
        return combine(
            observeBudget(month),
                observeAmounts(
                    month = month,
                    typeFilter = AmountType.Expense,
                ),
            ) { budget, expenses ->
                buildSummary(budget, expenses)
            }
    }

    private fun buildSummary(budget: Budget, expenses: List<Amount>): BudgetSummary {
        val spentPercentage = expenses.sumOf { it.amount } / budget.amount.toFloat()
        val spentPercentagePerDay = spentPercentage / budget.month.getDaysPassed()
        val expectedPercentage = spentPercentagePerDay * budget.month.getAmountOfDays()
        val expensesPerDay = expenses.sumOf { it.amount } / budget.month.getDaysPassed()
        val expectedExpenses = expensesPerDay * budget.month.getAmountOfDays()
        val expectedLeftoverAmount = budget.amount - expectedExpenses

        return BudgetSummary(
            budget = budget.amount,
            spentPercentage = spentPercentage,
            expectedPercentage = expectedPercentage,
            expectedLeftoverAmount = expectedLeftoverAmount,
        )
    }
}
