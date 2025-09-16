package me.partypronl.piggy.domain.budget.data

import me.partypronl.piggy.domain.budget.model.Budget

interface BudgetRepository {

    fun saveBudget(budget: Budget)
}
