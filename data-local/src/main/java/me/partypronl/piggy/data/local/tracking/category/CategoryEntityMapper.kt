package me.partypronl.piggy.data.local.tracking.category

import me.partypronl.piggy.data.local.util.AmountTypeMapper
import me.partypronl.piggy.domain.tracking.category.model.Category
import org.koin.core.annotation.Factory
import java.util.UUID

@Factory
class CategoryEntityMapper(
    private val amountTypeMapper: AmountTypeMapper,
) {

    fun toEntity(model: Category): CategoryEntity {
        return CategoryEntity(
            id = model.id.toString(),
            name = model.name,
            isExpense = amountTypeMapper.toEntity(model.type),
        )
    }

    fun toModels(entities: List<CategoryEntity>): List<Category> {
        return entities.map(::toModel)
    }

    fun toModel(entity: CategoryEntity): Category {
        return Category(
            id = UUID.fromString(entity.id),
            name = entity.name,
            type = amountTypeMapper.toModel(entity.isExpense),
        )
    }
}
