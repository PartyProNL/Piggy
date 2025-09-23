package me.partypronl.piggy.presentation.tracking.track

sealed interface TrackNewAmountNavigation {

    data object GoBack : TrackNewAmountNavigation
    data object OpenTracking : TrackNewAmountNavigation
}
