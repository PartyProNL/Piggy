package me.partypronl.piggy.presentation.tracking

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import me.partypronl.piggy.domain.tracking.model.Amount
import org.koin.core.annotation.Factory

@Factory
class TrackingUIMapper {

    fun toUIModels(amounts: List<Amount>): List<TrackingDayUIModel> {
        val perDay = amounts.groupBy {
            it.date.toLocalDateTime(TimeZone.currentSystemDefault()).dayOfYear
        }

        return perDay.map { toDayUIModel(it.value) }
    }

    private fun toDayUIModel(amounts: List<Amount>): TrackingDayUIModel {
        return TrackingDayUIModel(
            date = amounts.first().date,
            amounts = amounts.map { toAmountUIModel(it) },
        )
    }

    private fun toAmountUIModel(amount: Amount): TrackingAmountUIModel {
        return TrackingAmountUIModel(
            type = amount.type,
            categoryName = amount.category.name,
            description = amount.description,
            amount = amount.amount,
        )
    }
}
