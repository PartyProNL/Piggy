package me.partypronl.piggy.presentation.tracking.track.selector

import androidx.lifecycle.ViewModel
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class TrackNewAmountSelectorViewModel : ViewModel() {

    private val _navigation = MutableEventFlow<TrackNewAmountSelectorNavigation>()
    val navigation = _navigation.asEventFlow()

    fun onTrackNewExpenseClicked() {
        _navigation.emitEvent(TrackNewAmountSelectorNavigation.OpenCategorySelection(AmountType.Expense))
    }

    fun onTrackNewIncomeClicked() {
        _navigation.emitEvent(TrackNewAmountSelectorNavigation.OpenCategorySelection(AmountType.Income))
    }
}
