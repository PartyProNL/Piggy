package me.partypronl.piggy.presentation.tracking

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import me.partypronl.piggy.domain.tracking.model.AmountType

data class TrackingUIModel(
    val selectedMonth: Month = Clock.System.todayIn(TimeZone.currentSystemDefault()).month, // TODO this kind of month doesnt hold a year!
    val typeFilter: AmountType? = null,
    val days: List<TrackingDayUIModel>? = null,
)

data class TrackingDayUIModel(
    val date: Instant,
    val amounts: List<TrackingAmountUIModel>,
)

data class TrackingAmountUIModel(
    val type: AmountType,
    val categoryName: String,
    val description: String?,
    val amount: Int,
)
