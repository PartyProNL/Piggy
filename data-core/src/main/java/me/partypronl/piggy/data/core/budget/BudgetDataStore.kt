package me.partypronl.piggy.data.core.budget

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.budget.model.Budget

interface BudgetDataStore {

    fun observe(): Flow<List<Budget>>
    fun store(budget: Budget)
}
