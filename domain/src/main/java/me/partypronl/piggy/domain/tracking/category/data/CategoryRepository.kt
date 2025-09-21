package me.partypronl.piggy.domain.tracking.category.data

import kotlinx.coroutines.flow.Flow
import me.partypronl.piggy.domain.tracking.category.model.Category

interface CategoryRepository {

    suspend fun create(category: Category)
    fun observe(): Flow<List<Category>>
}
