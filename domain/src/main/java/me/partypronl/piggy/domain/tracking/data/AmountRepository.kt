package me.partypronl.piggy.domain.tracking.data

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.tracking.model.Amount

interface AmountRepository {

    fun observe(): Flow<List<Amount>>
    suspend fun create(amount: Amount)
    suspend fun delete(amount: Amount)
}
