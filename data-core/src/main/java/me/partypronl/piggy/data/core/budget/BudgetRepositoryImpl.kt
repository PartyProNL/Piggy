package me.partypronl.piggy.data.core.budget

import me.partypronl.piggy.domain.budget.data.BudgetRepository
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class BudgetRepositoryImpl(
    private val dataStore: BudgetDataStore,
) : BudgetRepository {

    override fun saveBudget(budget: Budget) {
        // dataStore.store()
    }
}
