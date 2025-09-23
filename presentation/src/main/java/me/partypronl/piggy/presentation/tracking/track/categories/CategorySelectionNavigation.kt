package me.partypronl.piggy.presentation.tracking.track.categories

import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType

sealed interface CategorySelectionNavigation {

    data object GoBack : CategorySelectionNavigation
    data object OpenCreateCategory : CategorySelectionNavigation
    data class OpenTrackAmount(val type: AmountType, val category: Category) : CategorySelectionNavigation
}
