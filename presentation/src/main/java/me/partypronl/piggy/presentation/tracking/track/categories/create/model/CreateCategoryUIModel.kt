package me.partypronl.piggy.presentation.tracking.track.categories.create.model

data class CreateCategoryUIModel(
    val currentName: String = "",
) {

    val canSave = currentName.isNotBlank()
}
