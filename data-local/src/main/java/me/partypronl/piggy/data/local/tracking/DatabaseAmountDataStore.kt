package me.partypronl.piggy.data.local.tracking

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.partypronl.piggy.data.core.tracking.AmountDataStore
import me.partypronl.piggy.data.local.AppDatabase
import me.partypronl.piggy.domain.tracking.model.Amount
import org.koin.core.annotation.Factory

@Factory
class DatabaseAmountDataStore(
    private val appDatabase: AppDatabase,
    private val mapper: AmountEntityMapper,
) : AmountDataStore {

    override fun observe(): Flow<List<Amount>> {
        return appDatabase.amountQueries()
            .observeAll()
            .map { mapper.toModels(it) }
    }

    override suspend fun store(amount: Amount) {
        appDatabase.amountQueries()
            .insert(mapper.toEntity(amount))
    }

    override suspend fun delete(amount: Amount) {
        appDatabase.amountQueries()
            .delete(mapper.toEntity(amount))
    }
}
