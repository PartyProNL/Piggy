package me.partypronl.piggy.presentation.navigation

import androidx.lifecycle.ViewModel
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class MainNavigationViewModel : ViewModel() {

    private val _navigation = MutableEventFlow<MainNavigation>()
    val navigation = _navigation.asEventFlow()

    fun onHomeClicked() {
        _navigation.emitEvent(MainNavigation.OpenHome)
    }

    fun onTrackingClicked() {
        _navigation.emitEvent(MainNavigation.OpenTracking)
    }

    fun onBudgetClicked() {
        _navigation.emitEvent(MainNavigation.OpenBudget)
    }
}
