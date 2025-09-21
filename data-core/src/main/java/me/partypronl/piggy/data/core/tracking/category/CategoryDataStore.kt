package me.partypronl.piggy.data.core.tracking.category

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.tracking.category.model.Category

interface CategoryDataStore {

    suspend fun store(category: Category)
    fun observe(): Flow<List<Category>>
}
