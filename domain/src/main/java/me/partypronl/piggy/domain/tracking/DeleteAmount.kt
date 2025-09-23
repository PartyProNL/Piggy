package me.partypronl.piggy.domain.tracking

import me.partypronl.piggy.domain.tracking.data.AmountRepository
import me.partypronl.piggy.domain.tracking.model.Amount
import org.koin.core.annotation.Factory

@Factory
class DeleteAmount(
    private val repository: AmountRepository,
) {

    suspend operator fun invoke(amount: Amount) {
        repository.delete(amount)
    }
}
