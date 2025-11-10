package me.partypronl.piggy.presentation.budget

import me.partypronl.piggy.domain.budget.model.BudgetSummary
import org.koin.core.annotation.Factory

@Factory
class BudgetUIMapper {

    fun toUIModel(summary: BudgetSummary): BudgetSummaryUIModel {
        return BudgetSummaryUIModel(
            budget = summary.budget,
            currentSpentPercentage = summary.spentPercentage,
            expectedSpentPercentage = summary.expectedPercentage,
            expectedLeftoverAmount = summary.expectedLeftoverAmount,
        )
    }
}
