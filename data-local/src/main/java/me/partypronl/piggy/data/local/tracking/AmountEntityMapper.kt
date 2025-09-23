package me.partypronl.piggy.data.local.tracking

import me.partypronl.piggy.data.local.tracking.category.CategoryEntityMapper
import me.partypronl.piggy.data.local.util.AmountTypeMapper
import me.partypronl.piggy.data.local.util.InstantMapper
import me.partypronl.piggy.domain.tracking.model.Amount
import org.koin.core.annotation.Factory
import java.util.UUID

@Factory
class AmountEntityMapper(
    private val categoryMapper: CategoryEntityMapper,
    private val instantMapper: InstantMapper,
    private val amountTypeMapper: AmountTypeMapper,
) {

    fun toModels(entities: List<AmountWithCategory>) = entities.map(::toModel)

    fun toModel(entity: AmountWithCategory): Amount {
        return Amount(
            id = UUID.fromString(entity.amountEntity.id),
            category = categoryMapper.toModel(entity.categoryEntity),
            amount = entity.amountEntity.amount,
            date = instantMapper.toModel(entity.amountEntity.date),
            description = entity.amountEntity.description,
            type = amountTypeMapper.toModel(entity.amountEntity.isExpense),
        )
    }

    fun toEntity(model: Amount): AmountEntity {
        return AmountEntity(
            id = model.id.toString(),
            categoryId = model.category.id.toString(),
            amount = model.amount,
            date = instantMapper.toEntity(model.date),
            description = model.description,
            isExpense = amountTypeMapper.toEntity(model.type),
        )
    }
}
