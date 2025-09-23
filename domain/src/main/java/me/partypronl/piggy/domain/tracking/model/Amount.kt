package me.partypronl.piggy.domain.tracking.model

import java.util.UUID
import kotlinx.datetime.Instant
import me.partypronl.piggy.domain.tracking.category.model.Category

data class Amount(
    val id: UUID,
    val category: Category,
    val amount: Int,
    val date: Instant,
    val description: String?,
    val type: AmountType,
)
