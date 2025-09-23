package me.partypronl.piggy.presentation.tracking.track.selector

import me.partypronl.piggy.domain.tracking.model.AmountType

sealed interface TrackNewAmountSelectorNavigation {

    data class OpenCategorySelection(val type: AmountType) : TrackNewAmountSelectorNavigation
}
