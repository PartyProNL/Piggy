package me.partypronl.piggy.domain.budget

import kotlinx.datetime.Month
import me.partypronl.piggy.domain.budget.data.BudgetRepository
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class SetBudget(
    private val repository: BudgetRepository,
) {

    operator fun invoke(
        amount: Int,
        month: Month,
    ) {
        val budget = Budget(amount, month)
        repository.saveBudget(budget)
    }
}
