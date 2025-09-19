package me.partypronl.piggy.presentation.tracking.track.categories

sealed interface CategorySelectionNavigation {

    data object GoBack : CategorySelectionNavigation
    data object OpenTrackAmount : CategorySelectionNavigation
    data object OpenCreateCategory : CategorySelectionNavigation
}
