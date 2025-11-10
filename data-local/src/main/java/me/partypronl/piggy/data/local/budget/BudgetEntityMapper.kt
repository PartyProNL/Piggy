package me.partypronl.piggy.data.local.budget

import kotlinx.datetime.Month
import me.partypronl.piggy.domain.budget.model.Budget
import org.koin.core.annotation.Factory

@Factory
class BudgetEntityMapper {

    fun toEntity(budget: Budget): BudgetEntity {
        return BudgetEntity(
            monthId = budget.month.ordinal.toString(), // TODO include year?
            amount = budget.amount,
        )
    }

    fun toModels(entities: List<BudgetEntity>): List<Budget> = entities.map(::toModel)

    private fun toModel(entity: BudgetEntity): Budget {
        return Budget(
            month = Month(entity.monthId.toInt()),
            amount = entity.amount,
        )
    }
}
