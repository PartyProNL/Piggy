package me.partypronl.piggy.data.local.tracking.category

import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory
import java.util.UUID

@Factory
class CategoryEntityMapper {

    fun toEntity(model: Category): CategoryEntity {
        return CategoryEntity(
            id = model.id.toString(),
            name = model.name,
            isExpense = model.type == AmountType.Expense,
        )
    }

    fun toModels(entities: List<CategoryEntity>): List<Category> {
        return entities.map(::toModel)
    }

    private fun toModel(entity: CategoryEntity): Category {
        return Category(
            id = UUID.fromString(entity.id),
            name = entity.name,
            type = if (entity.isExpense) {
                AmountType.Expense
            } else {
                AmountType.Income
            }
        )
    }
}
