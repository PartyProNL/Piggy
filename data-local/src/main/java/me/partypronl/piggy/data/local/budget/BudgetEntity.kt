package me.partypronl.piggy.data.local.budget

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budgets")
data class BudgetEntity(
    @PrimaryKey val monthId: String,
    val amount: Int,
)
