package me.partypronl.piggy.data.local.util

import kotlinx.datetime.Instant
import org.koin.core.annotation.Factory

@Factory
class InstantMapper {

    fun toModel(epochMilliSeconds: Long): Instant {
        return Instant.fromEpochMilliseconds(epochMilliSeconds)
    }

    fun toEntity(instant: Instant): Long {
        return instant.toEpochMilliseconds()
    }
}
