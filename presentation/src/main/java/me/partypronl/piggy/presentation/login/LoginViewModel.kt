package me.partypronl.piggy.presentation.login

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import me.partypronl.piggy.presentation.login.model.LoginUIState
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUIState())
    val uiState = _uiState.asStateFlow()

    private val _navigation = MutableEventFlow<LoginNavigation>()
    val navigation = _navigation.asEventFlow()

    private val _events = MutableEventFlow<LoginEvents>()
    val events = _events.asEventFlow()

    fun onContinueClicked() {
        _events.emitEvent(LoginEvents.StartBiometricsVerification)
    }

    fun onBiometricsResult(success: Boolean) {
        if (success) {
            _navigation.emitEvent(LoginNavigation.OpenHome)
        } else {
            _uiState.value = _uiState.value.copy(hasFailed = true)
        }
    }
}
