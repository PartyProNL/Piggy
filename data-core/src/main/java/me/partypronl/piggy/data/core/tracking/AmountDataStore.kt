package me.partypronl.piggy.data.core.tracking

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.tracking.model.Amount

interface AmountDataStore {

    fun observe(): Flow<List<Amount>>
    suspend fun store(amount: Amount)
    suspend fun delete(amount: Amount)
}
