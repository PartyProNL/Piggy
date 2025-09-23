package me.partypronl.piggy.data.local.tracking

import androidx.room.Embedded
import androidx.room.Relation
import me.partypronl.piggy.data.local.tracking.category.CategoryEntity

data class AmountWithCategory(
    @Embedded val amountEntity: AmountEntity,

    @Relation(
        parentColumn = "categoryId",
        entityColumn = "id"
    )
    val categoryEntity: CategoryEntity,
)
