package me.partypronl.piggy.data.local.tracking.category

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.partypronl.piggy.data.core.tracking.category.CategoryDataStore
import me.partypronl.piggy.data.local.AppDatabase
import me.partypronl.piggy.domain.tracking.category.model.Category
import org.koin.core.annotation.Factory

@Factory
class DatabaseCategoryDataStore(
    private val database: AppDatabase,
    private val mapper: CategoryEntityMapper,
) : CategoryDataStore {

    override suspend fun store(category: Category) {
        database
            .categoryQueries()
            .insert(mapper.toEntity(category))
    }

    override fun observe(): Flow<List<Category>> {
        return database
            .categoryQueries()
            .observeAll()
            .map { mapper.toModels(it) }
    }
}
