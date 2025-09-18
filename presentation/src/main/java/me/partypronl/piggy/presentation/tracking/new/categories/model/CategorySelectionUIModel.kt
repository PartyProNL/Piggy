package me.partypronl.piggy.presentation.tracking.new.categories.model

data class CategorySelectionUIModel(
    val categories: List<SelectableCategoryUIModel>? = null,
    val selectedCategory: SelectableCategoryUIModel? = null,
) {

    val canContinue = selectedCategory != null
}
