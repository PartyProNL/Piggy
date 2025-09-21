package me.partypronl.piggy.domain.tracking.category

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.partypronl.piggy.domain.tracking.category.data.CategoryRepository
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Factory

@Factory
class ObserveCategories(
    private val repository: CategoryRepository,
) {

    operator fun invoke(type: AmountType): Flow<List<Category>> {
        return repository
            .observe()
            .map { categories ->
                categories.filter { it.type == type }
            }
    }
}
