package me.partypronl.piggy.presentation.login

sealed interface LoginNavigation {

    data object OpenHome : LoginNavigation
}
