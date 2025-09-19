package me.partypronl.piggy.presentation.tracking.track.categories

import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.presentation.tracking.track.categories.model.SelectableCategoryUIModel
import org.koin.core.annotation.Factory

@Factory
class CategorySelectionUIMapper {

    fun toUIModels(categories: List<Category>): List<SelectableCategoryUIModel> {
        return categories.map(::toUIModel)
    }

    private fun toUIModel(category: Category): SelectableCategoryUIModel {
        return SelectableCategoryUIModel(
            name = category.name,
            category = category,
        )
    }
}
