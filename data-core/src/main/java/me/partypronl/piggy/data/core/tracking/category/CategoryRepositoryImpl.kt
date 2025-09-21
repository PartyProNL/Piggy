package me.partypronl.piggy.data.core.tracking.category

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.tracking.category.data.CategoryRepository
import me.partypronl.piggy.domain.tracking.category.model.Category
import org.koin.core.annotation.Factory

@Factory
class CategoryRepositoryImpl(
    private val dataStore: CategoryDataStore,
) : CategoryRepository {

    override suspend fun create(category: Category) {
        dataStore.store(category)
    }

    override fun observe(): Flow<List<Category>> {
        return dataStore.observe()
    }
}
