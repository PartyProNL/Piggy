package me.partypronl.piggy.domain.tracking.category

import me.partypronl.piggy.domain.tracking.category.data.CategoryRepository
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory
import java.util.UUID

@Factory
class CreateCategory(
    private val repository: CategoryRepository,
) {

    suspend operator fun invoke(
        name: String,
        type: AmountType,
    ) {
        val newCategory = Category(
            id = UUID.randomUUID(),
            name = name,
            type = type,
        )

        repository.create(newCategory)
    }
}
