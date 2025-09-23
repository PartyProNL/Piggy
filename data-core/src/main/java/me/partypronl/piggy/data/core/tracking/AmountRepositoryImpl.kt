package me.partypronl.piggy.data.core.tracking

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.tracking.data.AmountRepository
import me.partypronl.piggy.domain.tracking.model.Amount
import org.koin.core.annotation.Factory

@Factory
class AmountRepositoryImpl(
    private val dataStore: AmountDataStore,
) : AmountRepository {

    override fun observe(): Flow<List<Amount>> {
        return dataStore.observe()
    }

    override suspend fun create(amount: Amount) {
        dataStore.store(amount)
    }

    override suspend fun delete(amount: Amount) {
        dataStore.delete(amount)
    }
}
