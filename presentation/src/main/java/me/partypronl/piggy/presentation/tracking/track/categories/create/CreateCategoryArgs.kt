package me.partypronl.piggy.presentation.tracking.track.categories.create

import me.partypronl.piggy.domain.tracking.model.AmountType

data class CreateCategoryArgs(
    val type: AmountType,
    val updateSelectionViewModel: (String) -> Unit,
)
