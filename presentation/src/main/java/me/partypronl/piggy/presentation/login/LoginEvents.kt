package me.partypronl.piggy.presentation.login

sealed interface LoginEvents {

    data object StartBiometricsVerification : LoginEvents
}
