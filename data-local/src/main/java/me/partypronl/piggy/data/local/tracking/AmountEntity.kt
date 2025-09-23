package me.partypronl.piggy.data.local.tracking

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import me.partypronl.piggy.data.local.tracking.category.CategoryEntity

@Entity(
    tableName = "amounts",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
data class AmountEntity(
    @PrimaryKey val id: String,
    val categoryId: String,
    val amount: Int,
    val date: Long,
    val description: String?,
    val isExpense: Boolean,
)
