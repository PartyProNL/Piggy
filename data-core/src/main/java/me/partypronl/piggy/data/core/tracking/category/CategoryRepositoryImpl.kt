package me.partypronl.piggy.data.core.tracking.category

import me.partypronl.piggy.domain.tracking.category.data.CategoryRepository
import me.partypronl.piggy.domain.tracking.category.model.Category
import org.koin.core.annotation.Factory

@Factory
class CategoryRepositoryImpl(
    private val dataStore: CategoryDataStore,
) : CategoryRepository {

    override fun create(category: Category) {
        dataStore.store(category)
    }

    override fun getAll(): List<Category> {
        return dataStore.retrieve()
    }
}
