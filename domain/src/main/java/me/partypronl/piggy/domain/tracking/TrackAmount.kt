package me.partypronl.piggy.domain.tracking

import kotlinx.datetime.Instant
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.data.AmountRepository
import me.partypronl.piggy.domain.tracking.model.Amount
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory
import java.util.UUID

@Factory
class TrackAmount(
    private val repository: AmountRepository,
) {

    suspend operator fun invoke(
        category: Category,
        type: AmountType,
        amount: Int,
        date: Instant,
        description: String?,
    ) {
        val newAmount = Amount(
            id = UUID.randomUUID(),
            category = category,
            amount = amount,
            date = date,
            description = description,
            type = type
        )

        repository.create(newAmount)
    }
}
