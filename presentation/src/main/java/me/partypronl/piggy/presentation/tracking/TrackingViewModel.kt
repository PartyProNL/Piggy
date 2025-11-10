package me.partypronl.piggy.presentation.tracking

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import me.partypronl.piggy.domain.tracking.ObserveAmounts
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.domain.util.getNextMonth
import me.partypronl.piggy.domain.util.getPreviousMonth
import me.partypronl.piggy.presentation.util.launchCatchingOnIO
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class TrackingViewModel(
    private val observeAmounts: ObserveAmounts,
    private val mapper: TrackingUIMapper,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(TrackingUIModel())
    val uiModel by lazy {
        startObservingAmounts()
        _uiModel.asStateFlow()
    }

    fun onPreviousMonthClicked() {
        _uiModel.update { it.copy(selectedMonth = it.selectedMonth.getPreviousMonth()) }
    }

    fun onNextMonthClicked() {
        _uiModel.update { it.copy(selectedMonth = it.selectedMonth.getNextMonth()) }
    }

    fun setTypeFilter(type: AmountType?) {
        _uiModel.update { it.copy(typeFilter = type) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun startObservingAmounts() = viewModelScope.launchCatchingOnIO(::onObserveAmountsError) {
        _uiModel.flatMapLatest { model ->
            observeAmounts(
                month = model.selectedMonth,
                typeFilter = model.typeFilter,
            ).map { mapper.toUIModels(it) }
        }.collectLatest { days ->
            _uiModel.update { it.copy(days = days) }
        }
    }

    private fun onObserveAmountsError(throwable: Throwable) {
        Log.e("TrackingViewModel", "An error occurred observing amounts", throwable)
    }
}
