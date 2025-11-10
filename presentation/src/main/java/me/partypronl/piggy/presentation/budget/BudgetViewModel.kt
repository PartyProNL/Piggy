package me.partypronl.piggy.presentation.budget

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
import me.partypronl.piggy.domain.budget.ObserveBudgetSummary
import me.partypronl.piggy.domain.summary.ObserveSummary
import me.partypronl.piggy.domain.util.getNextMonth
import me.partypronl.piggy.domain.util.getPreviousMonth
import me.partypronl.piggy.presentation.home.HomeUIMapper
import me.partypronl.piggy.presentation.home.HomeUIModel
import me.partypronl.piggy.presentation.util.launchCatchingOnIO
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class BudgetViewModel(
    private val observeBudgetSummary: ObserveBudgetSummary,
    private val mapper: BudgetUIMapper,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(BudgetUIModel())
    val uiModel by lazy {
        startObservingSummary()
        _uiModel.asStateFlow()
    }

    fun onPreviousMonthClicked() {
        _uiModel.update { it.copy(selectedMonth = it.selectedMonth.getPreviousMonth()) }
    }

    fun onNextMonthClicked() {
        _uiModel.update { it.copy(selectedMonth = it.selectedMonth.getNextMonth()) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun startObservingSummary() = viewModelScope.launchCatchingOnIO(::onObserveSummaryError) {
        _uiModel.flatMapLatest { model ->
            observeBudgetSummary(
                month = model.selectedMonth,
            ).map { mapper.toUIModel(it) }
        }.collectLatest { summary ->
            _uiModel.update { it.copy(summary = summary) }
        }
    }

    private fun onObserveSummaryError(throwable: Throwable) {
        Log.e("BudgetViewModel", "An error occurred observing budget summary", throwable)
    }
}
