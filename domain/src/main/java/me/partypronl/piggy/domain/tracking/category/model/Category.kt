package me.partypronl.piggy.domain.tracking.category.model

import kotlinx.serialization.Serializable
import me.partypronl.piggy.domain.serialization.UUIDSerializer
import me.partypronl.piggy.domain.tracking.model.AmountType
import java.util.UUID

@Serializable
data class Category(
    @Serializable(with = UUIDSerializer::class) val id: UUID,
    val name: String,
    val type: AmountType,
)
