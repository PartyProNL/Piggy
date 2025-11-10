package me.partypronl.piggy.domain.budget

import kotlinx.datetime.Month
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class GetDefaultBudget {

    operator fun invoke(month: Month): Budget {
        return Budget(
            amount = DefaultBudgetAmount,
            month = month,
        )
    }

    companion object {

        private const val DefaultBudgetAmount = 50_000
    }
}
