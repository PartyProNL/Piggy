package me.partypronl.piggy.domain.tracking.category.model

import me.partypronl.piggy.domain.tracking.model.AmountType
import java.util.UUID

data class Category(
    val id: UUID,
    val name: String,
    val type: AmountType,
)
