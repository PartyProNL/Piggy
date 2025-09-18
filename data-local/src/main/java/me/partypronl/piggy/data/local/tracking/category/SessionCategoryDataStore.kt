package me.partypronl.piggy.data.local.tracking.category

import me.partypronl.piggy.data.core.tracking.category.CategoryDataStore
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import org.koin.core.annotation.Single
import java.util.UUID

@Single
class SessionCategoryDataStore : CategoryDataStore {

    // TODO Replace with DatabaseCategoryDataStore

    private val categories = mutableListOf(
        Category(
            id = UUID.randomUUID(),
            name = "Electricity",
            type = AmountType.Expense,
        ),
        Category(
            id = UUID.randomUUID(),
            name = "Apartment rent",
            type = AmountType.Expense,
        ),
        Category(
            id = UUID.randomUUID(),
            name = "Groceries",
            type = AmountType.Expense,
        ),
        Category(
            id = UUID.randomUUID(),
            name = "Restaurants",
            type = AmountType.Expense,
        ),
        Category(
            id = UUID.randomUUID(),
            name = "Salary",
            type = AmountType.Income,
        ),
    )

    override fun store(category: Category) {
        categories.add(category)
    }

    override fun retrieve(): List<Category> {
        return categories
    }
}
