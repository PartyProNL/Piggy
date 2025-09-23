package me.partypronl.piggy.domain.tracking

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import me.partypronl.piggy.domain.tracking.data.AmountRepository
import me.partypronl.piggy.domain.tracking.model.Amount
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory

@Factory
class ObserveAmounts(
    private val repository: AmountRepository,
) {

    operator fun invoke(
        month: Month,
        typeFilter: AmountType?,
    ): Flow<List<Amount>> {
        return repository
            .observe()
            .map {
                filterAmounts(
                    amounts = it,
                    month = month,
                    typeFilter = typeFilter,
                )
            }
    }

    private fun filterAmounts(
        amounts: List<Amount>,
        month: Month,
        typeFilter: AmountType?,
    ): List<Amount> {
        val monthFiltered = amounts.filter {
            it.date.toLocalDateTime(TimeZone.currentSystemDefault()).month == month
        }

        val typeFiltered = if (typeFilter == null) {
            monthFiltered
        } else {
            monthFiltered.filter { it.type == typeFilter }
        }

        return typeFiltered
    }
}
