package me.partypronl.piggy.data.local.tracking.category

import me.partypronl.piggy.data.core.tracking.category.CategoryDataStore
import me.partypronl.piggy.domain.tracking.category.model.Category
import org.koin.core.annotation.Single

@Single
class SessionCategoryDataStore : CategoryDataStore {

    // TODO Replace with DatabaseCategoryDataStore

    private val categories = mutableListOf<Category>()

    override fun store(category: Category) {
        categories.add(category)
    }

    override fun retrieve(): List<Category> {
        return categories
    }
}
