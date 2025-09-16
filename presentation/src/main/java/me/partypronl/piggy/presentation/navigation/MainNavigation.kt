package me.partypronl.piggy.presentation.navigation

sealed interface MainNavigation {

    data object OpenHome : MainNavigation
    data object OpenTracking : MainNavigation
    data object OpenBudget : MainNavigation
}
