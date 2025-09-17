package me.partypronl.piggy.data.core.tracking.category

import me.partypronl.piggy.domain.tracking.category.model.Category

interface CategoryDataStore {

    fun store(category: Category)
    fun retrieve(): List<Category>
}
