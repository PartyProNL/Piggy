package me.partypronl.piggy

import me.partypronl.piggy.data.core.DataCoreModule
import me.partypronl.piggy.data.local.DataLocalModule
import me.partypronl.piggy.domain.DomainModule
import me.partypronl.piggy.presentation.PresentationModule
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module

@Module(
    includes = [
        DomainModule::class,
        DataCoreModule::class,
        DataLocalModule::class,
        PresentationModule::class,
    ]
)
@ComponentScan("me.partypronl.piggy")
class KoinApplicationModule
