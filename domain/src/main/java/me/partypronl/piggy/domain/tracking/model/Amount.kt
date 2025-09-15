package me.partypronl.piggy.domain.tracking.model

import java.util.UUID
import kotlinx.datetime.Instant

sealed interface Amount {

    val id: UUID
    val amount: Int
    val date: Instant

    data class Income(
        override val id: UUID,
        override val amount: Int,
        override val date: Instant,
    ) : Amount

    data class Expense(
        override val id: UUID,
        override val amount: Int,
        override val date: Instant,
    ) : Amount
}
