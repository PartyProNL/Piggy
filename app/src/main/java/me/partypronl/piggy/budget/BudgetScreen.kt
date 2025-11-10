package me.partypronl.piggy.budget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.domain.util.isCurrentMonth
import me.partypronl.piggy.generic.PiggyTopBar
import me.partypronl.piggy.generic.input.PiggyMonthSelector
import me.partypronl.piggy.generic.stats.PiggyProgressableStatisticBlock
import me.partypronl.piggy.generic.stats.PiggyStatisticBlock
import me.partypronl.piggy.navigation.PiggyNavigationBar
import me.partypronl.piggy.presentation.budget.BudgetSummaryUIModel
import me.partypronl.piggy.presentation.budget.BudgetUIModel
import me.partypronl.piggy.presentation.budget.BudgetViewModel
import me.partypronl.piggy.util.formatAmount
import me.partypronl.piggy.util.formatPercentage
import org.koin.androidx.compose.koinViewModel

@Composable
fun BudgetScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: BudgetViewModel = koinViewModel(),
) {
    val uiModel by viewModel.uiModel.collectAsState()

    Content(
        uiModel = uiModel,
        onClickNextMonth = viewModel::onNextMonthClicked,
        onClickPreviousMonth = viewModel::onPreviousMonthClicked,
        navController = navController,
        modifier = modifier,
    )
}

@Composable
private fun Content(
    uiModel: BudgetUIModel,
    navController: NavController,
    onClickNextMonth: () -> Unit,
    onClickPreviousMonth: () -> Unit,
    modifier: Modifier = Modifier,
) = Scaffold(
    topBar = { PiggyTopBar() },
    bottomBar = { PiggyNavigationBar(navController) },
    modifier = modifier,
) { innerPadding ->
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(innerPadding),
    ) {
        PiggyMonthSelector(
            currentMonth = uiModel.selectedMonth,
            onClickNextMonth = if (!uiModel.selectedMonth.isCurrentMonth()) {
                onClickNextMonth
            } else null,
            onClickPreviousMonth = onClickPreviousMonth,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
        )

        uiModel.summary?.let {
            Summary(
                uiModel = it,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun Summary(
    uiModel: BudgetSummaryUIModel,
    modifier: Modifier = Modifier,
) = Column(
    verticalArrangement = Arrangement.spacedBy(8.dp),
    modifier = modifier,
) {
    PiggyStatisticBlock(
        value = formatAmount(uiModel.budget),
        name = stringResource(R.string.budget_this_month),
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_wallet),
                contentDescription = null,
                modifier = Modifier.size(60.dp),
            )
        },
        modifier = Modifier.fillMaxWidth(),
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        PiggyStatisticBlock(
            value = formatPercentage(uiModel.currentSpentPercentage),
            name = stringResource(R.string.budget_currently_spent),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_graph_up),
                    contentDescription = null,
                )
            },
            modifier = Modifier.weight(1F),
        )

        PiggyStatisticBlock(
            value = formatPercentage(uiModel.expectedSpentPercentage),
            name = stringResource(R.string.budget_expected_spent),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_analysis),
                    contentDescription = null,
                )
            },
            modifier = Modifier.weight(1F),
        )
    }

    PiggyProgressableStatisticBlock(
        value = formatAmount(uiModel.expectedLeftoverAmount),
        name = stringResource(R.string.budget_expected_leftover_amount),
        progress = uiModel.expectedSpentPercentage,
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_budget_pig),
                contentDescription = null,
                modifier = Modifier.size(60.dp),
            )
        },
        modifier = Modifier.fillMaxWidth(),
    )
}
