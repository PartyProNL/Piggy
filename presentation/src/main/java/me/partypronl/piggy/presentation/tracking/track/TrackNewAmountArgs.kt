package me.partypronl.piggy.presentation.tracking.track

import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType

data class TrackNewAmountArgs(
    val type: AmountType,
    val category: Category,
)
