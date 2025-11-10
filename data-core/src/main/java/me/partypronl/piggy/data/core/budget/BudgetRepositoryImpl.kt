package me.partypronl.piggy.data.core.budget

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.budget.data.BudgetRepository
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class BudgetRepositoryImpl(
    private val dataStore: BudgetDataStore,
) : BudgetRepository {

    override fun observeBudgets(): Flow<List<Budget>> {
        return dataStore.observe()
    }

    override fun saveBudget(budget: Budget) {
         dataStore.store(budget)
    }
}
