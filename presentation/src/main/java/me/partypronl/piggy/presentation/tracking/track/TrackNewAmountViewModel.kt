package me.partypronl.piggy.presentation.tracking.track

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.datetime.Instant
import me.partypronl.piggy.domain.tracking.TrackAmount
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import me.partypronl.piggy.presentation.util.launchCatchingOnIO
import org.koin.android.annotation.KoinViewModel
import org.koin.core.annotation.InjectedParam

@KoinViewModel
class TrackNewAmountViewModel(
    @InjectedParam private val args: TrackNewAmountArgs,
    private val trackAmount: TrackAmount,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(TrackNewAmountUIModel())
    val uiModel = _uiModel.asStateFlow()

    private val _navigation = MutableEventFlow<TrackNewAmountNavigation>()
    val navigation = _navigation.asEventFlow()

    fun onBackClicked() {
        _navigation.emitEvent(TrackNewAmountNavigation.GoBack)
    }

    fun onAmountInput(amount: Int) {
        _uiModel.update { it.copy(amount = amount) }
    }

    fun onDateInput(date: Instant) {
        _uiModel.update { it.copy(date = date) }
    }

    fun onDescriptionInput(description: String?) {
        _uiModel.update { it.copy(description = description) }
    }

    fun onSaveClicked() = viewModelScope.launchCatchingOnIO {
        trackAmount(
            category = args.category,
            type = args.type,
            amount = _uiModel.value.amount,
            date = _uiModel.value.date,
            description = _uiModel.value.description,
        )

        _navigation.emitEvent(TrackNewAmountNavigation.OpenTracking)
    }
}
