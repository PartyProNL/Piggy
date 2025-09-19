package me.partypronl.piggy.presentation.tracking.track.categories.model

data class CategorySelectionUIModel(
    val categories: List<SelectableCategoryUIModel>? = null,
    val selectedCategory: SelectableCategoryUIModel? = null,
) {

    val canContinue = selectedCategory != null
}
