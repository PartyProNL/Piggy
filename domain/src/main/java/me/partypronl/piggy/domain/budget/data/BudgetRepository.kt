package me.partypronl.piggy.domain.budget.data

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.budget.model.Budget

interface BudgetRepository {

    fun observeBudgets(): Flow<List<Budget>>
    fun saveBudget(budget: Budget)
}
