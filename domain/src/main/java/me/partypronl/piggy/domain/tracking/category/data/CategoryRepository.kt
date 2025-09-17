package me.partypronl.piggy.domain.tracking.category.data

import me.partypronl.piggy.domain.tracking.category.model.Category

interface CategoryRepository {

    fun create(category: Category)
    fun getAll(): List<Category>
}
