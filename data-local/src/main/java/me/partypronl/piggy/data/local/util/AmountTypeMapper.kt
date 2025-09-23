package me.partypronl.piggy.data.local.util

import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory

@Factory
class AmountTypeMapper {

    fun toModel(isExpense: Boolean): AmountType {
        return if (isExpense) AmountType.Expense else AmountType.Income
    }

    fun toEntity(type: AmountType): Boolean {
        return type == AmountType.Expense
    }
}
