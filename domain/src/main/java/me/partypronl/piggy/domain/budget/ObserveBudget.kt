package me.partypronl.piggy.domain.budget

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.Month
import me.partypronl.piggy.domain.budget.data.BudgetRepository
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class ObserveBudget(
    private val repository: BudgetRepository,
    private val getDefaultBudget: GetDefaultBudget,
) {

    operator fun invoke(month: Month): Flow<Budget> {
        return repository.observeBudgets()
            .map { budgets ->
                budgets.find { it.month == month } ?: getDefaultBudget(month)
            }
    }
}
