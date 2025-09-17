package me.partypronl.piggy.domain.tracking.category

import me.partypronl.piggy.domain.tracking.category.data.CategoryRepository
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory

@Factory
class GetCategories(
    private val repository: CategoryRepository,
) {

    operator fun invoke(type: AmountType): List<Category> {
        return repository
            .getAll()
            .filter { it.type == type }
    }
}
