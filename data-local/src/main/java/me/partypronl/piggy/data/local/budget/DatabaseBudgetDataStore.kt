package me.partypronl.piggy.data.local.budget

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.partypronl.piggy.data.core.budget.BudgetDataStore
import me.partypronl.piggy.data.local.AppDatabase
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class DatabaseBudgetDataStore(
    private val appDatabase: AppDatabase,
    private val mapper: BudgetEntityMapper,
) : BudgetDataStore {

    override fun observe(): Flow<List<Budget>> {
        return appDatabase
            .budgetQueries()
            .observeAll()
            .map { mapper.toModels(it) }
    }

    override fun store(budget: Budget) {
        appDatabase
            .budgetQueries()
            .insertOrUpdate(
                entity = mapper.toEntity(budget),
            )
    }
}
