package me.partypronl.piggy.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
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
import me.partypronl.piggy.presentation.home.HomeUIModel
import me.partypronl.piggy.presentation.home.HomeSummaryUIModel
import me.partypronl.piggy.presentation.home.HomeViewModel
import me.partypronl.piggy.tracking.TrackNewAmountFAB
import me.partypronl.piggy.util.formatAmount
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel(),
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
    uiModel: HomeUIModel,
    navController: NavController,
    onClickNextMonth: () -> Unit,
    onClickPreviousMonth: () -> Unit,
    modifier: Modifier = Modifier,
) = Scaffold(
    topBar = { PiggyTopBar() },
    bottomBar = { PiggyNavigationBar(navController) },
    floatingActionButton = { TrackNewAmountFAB(navController) },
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
    uiModel: HomeSummaryUIModel,
    modifier: Modifier = Modifier,
) = Column(
    verticalArrangement = Arrangement.spacedBy(8.dp),
    modifier = modifier,
) {
    PiggyProgressableStatisticBlock(
        value = formatAmount(uiModel.budgetLeft),
        name = stringResource(R.string.home_budget_left),
        progress = uiModel.budgetProgress,
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_budget_pig),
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
            value = formatAmount(uiModel.income),
            name = stringResource(R.string.home_income),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_income),
                    contentDescription = null,
                )
            },
            modifier = Modifier.weight(1F),
        )

        PiggyStatisticBlock(
            value = formatAmount(uiModel.spent),
            name = stringResource(R.string.home_spent),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_expense),
                    contentDescription = null,
                )
            },
            modifier = Modifier.weight(1F),
        )
    }
}
