package me.partypronl.piggy.presentation.tracking.track.categories.model

import me.partypronl.piggy.domain.tracking.category.model.Category

data class SelectableCategoryUIModel(
    val name: String,
    internal val category: Category,
)
