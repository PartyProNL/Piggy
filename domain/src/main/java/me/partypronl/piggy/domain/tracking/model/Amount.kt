package me.partypronl.piggy.domain.tracking.model

import java.util.UUID
import kotlinx.datetime.Instant
import me.partypronl.piggy.domain.tracking.category.model.Category

sealed interface Amount {

    val id: UUID
    val category: Category
    val amount: Int
    val date: Instant

    data class Income(
        override val id: UUID,
        override val category: Category,
        override val amount: Int,
        override val date: Instant,
    ) : Amount

    data class Expense(
        override val id: UUID,
        override val category: Category,
        override val amount: Int,
        override val date: Instant,
    ) : Amount
}
