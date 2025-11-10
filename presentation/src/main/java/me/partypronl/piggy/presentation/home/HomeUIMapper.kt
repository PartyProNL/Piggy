package me.partypronl.piggy.presentation.home

import me.partypronl.piggy.domain.summary.model.Summary
import org.koin.core.annotation.Factory

@Factory
class HomeUIMapper {

    fun toUIModel(summary: Summary): HomeSummaryUIModel {
        return HomeSummaryUIModel(
            budgetLeft = summary.budgetLeft,
            budgetProgress = summary.budgetProgress,
            spent = summary.expenses,
            income = summary.income,
        )
    }
}
