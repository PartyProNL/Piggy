package me.partypronl.piggy.presentation.tracking.track

import me.partypronl.piggy.domain.tracking.model.AmountType

sealed interface TrackNewAmountSelectorNavigation {

    data class OpenCategorySelection(val type: AmountType) : TrackNewAmountSelectorNavigation
}
