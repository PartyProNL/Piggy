package me.partypronl.piggy.presentation.tracking.track.categories.create

sealed interface CreateCategoryNavigation {

    data object GoBack : CreateCategoryNavigation
}
