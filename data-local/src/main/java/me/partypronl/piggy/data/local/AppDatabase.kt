package me.partypronl.piggy.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import me.partypronl.piggy.data.local.budget.BudgetEntity
import me.partypronl.piggy.data.local.budget.BudgetQueries
import me.partypronl.piggy.data.local.tracking.AmountEntity
import me.partypronl.piggy.data.local.tracking.AmountQueries
import me.partypronl.piggy.data.local.tracking.category.CategoryEntity
import me.partypronl.piggy.data.local.tracking.category.CategoryQueries

@Database(
    entities = [
        CategoryEntity::class,
        AmountEntity::class,
        BudgetEntity::class,
    ],
    version = 3,
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun categoryQueries(): CategoryQueries
    abstract fun amountQueries(): AmountQueries
    abstract fun budgetQueries(): BudgetQueries
}
