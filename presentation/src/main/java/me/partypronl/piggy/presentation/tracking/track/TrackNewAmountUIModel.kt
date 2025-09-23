package me.partypronl.piggy.presentation.tracking.track

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant

data class TrackNewAmountUIModel(
    val amount: Int = 0,
    val date: Instant = Clock.System.now(),
    val description: String? = null,
) {

    val canSave = amount != 0
}
