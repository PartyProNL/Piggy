package me.partypronl.piggy.tracking

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.domain.util.isCurrentMonth
import me.partypronl.piggy.generic.PiggyTopBar
import me.partypronl.piggy.generic.input.PiggyMonthSelector
import me.partypronl.piggy.navigation.PiggyNavigationBar
import me.partypronl.piggy.presentation.tracking.TrackingAmountUIModel
import me.partypronl.piggy.presentation.tracking.TrackingDayUIModel
import me.partypronl.piggy.presentation.tracking.TrackingUIModel
import me.partypronl.piggy.presentation.tracking.TrackingViewModel
import me.partypronl.piggy.util.formatAmount
import me.partypronl.piggy.util.formatDate
import org.koin.androidx.compose.koinViewModel

@Composable
fun TrackingScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: TrackingViewModel = koinViewModel(),
) {
    val uiModel by viewModel.uiModel.collectAsState()

    Content(
        uiModel = uiModel,
        navController = navController,
        onClickNextMonth = viewModel::onNextMonthClicked,
        onClickPreviousMonth = viewModel::onPreviousMonthClicked,
        onFilterType = viewModel::setTypeFilter,
        modifier = modifier,
    )
}

@Composable
private fun Content(
    uiModel: TrackingUIModel,
    navController: NavController,
    onClickNextMonth: () -> Unit,
    onClickPreviousMonth: () -> Unit,
    onFilterType: (AmountType?) -> Unit,
    modifier: Modifier = Modifier,
) = Scaffold(
    topBar = { PiggyTopBar() },
    bottomBar = { PiggyNavigationBar(navController) },
    floatingActionButton = { TrackNewAmountFAB(navController) },
    modifier = modifier,
) { innerPadding ->
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 0.dp)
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
                .padding(bottom = 8.dp),
        )

        TabSwitcher(
            type = uiModel.typeFilter,
            onFilterType = onFilterType,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
        )

        uiModel.days?.let {
            DaysList(
                days = it
            )
        }
    }
}

@Composable
private fun TabSwitcher(
    type: AmountType?,
    onFilterType: (AmountType?) -> Unit,
    modifier: Modifier = Modifier,
) = Row(
    modifier = modifier
        .background(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = CircleShape,
        )
        .padding(4.dp),
) {
    TabSwitcherButton(
        text = stringResource(R.string.tracking_screen_tab_income),
        isActive = type == AmountType.Income,
        onSelect = { onFilterType(AmountType.Income) },
        modifier = Modifier.weight(1F),
    )

    TabSwitcherButton(
        text = stringResource(R.string.tracking_screen_tab_all),
        isActive = type == null,
        onSelect = { onFilterType(null) },
        modifier = Modifier.weight(1F),
    )

    TabSwitcherButton(
        text = stringResource(R.string.tracking_screen_tab_expense),
        isActive = type == AmountType.Expense,
        onSelect = { onFilterType(AmountType.Expense) },
        modifier = Modifier.weight(1F),
    )
}

@Composable
private fun TabSwitcherButton(
    text: String,
    isActive: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
) = Text(
    text = text,
    textAlign = TextAlign.Center,
    style = MaterialTheme.typography.labelSmall,
    color = if (isActive) {
        MaterialTheme.colorScheme.surfaceContainerHighest
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    },
    modifier = modifier
        .clip(CircleShape)
        .clickable(onClick = onSelect)
        .background(
            color = if (isActive) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.surfaceContainer
            }
        )
        .padding(vertical = 12.dp)
)

@Composable
private fun DaysList(
    days: List<TrackingDayUIModel>,
    modifier: Modifier = Modifier,
) = LazyColumn(
    verticalArrangement = Arrangement.spacedBy(16.dp),
    modifier = modifier,
) {
    items(days) {
        DayItem(day = it)
    }
}

@Composable
private fun DayItem(
    day: TrackingDayUIModel,
    modifier: Modifier = Modifier
) = Column(
    verticalArrangement = Arrangement.spacedBy(2.dp),
    modifier = modifier,
) {
    Text(
        text = formatDate(day.date),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.inverseOnSurface,
        modifier = Modifier.padding(start = 12.dp),
    )

    for ((index, amount) in day.amounts.withIndex()) {
        AmountItem(
            index = index,
            lastIndex = day.amounts.lastIndex,
            amount = amount,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun AmountItem(
    index: Int,
    lastIndex: Int,
    amount: TrackingAmountUIModel,
    modifier: Modifier = Modifier,
) = Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = modifier
        .background(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = RoundedCornerShape(
                topStart = if (index == 0) 22.dp else 4.dp,
                topEnd = if (index == 0) 22.dp else 4.dp,
                bottomStart = if (index == lastIndex) 22.dp else 4.dp,
                bottomEnd = if (index == lastIndex) 22.dp else 4.dp,
            ),
        )
        .padding(
            start = 12.dp,
            end = 16.dp,
            top = 12.dp,
            bottom = 12.dp,
        ),
) {
    Icon(
        painter = painterResource(
            if (amount.type == AmountType.Expense) {
                R.drawable.ic_expense
            } else {
                R.drawable.ic_income
            }
        ),
        contentDescription = if (amount.type == AmountType.Expense) {
            stringResource(R.string.tracking_amount_alt_expense)
        } else {
            stringResource(R.string.tracking_amount_alt_income)
        },
        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5F),
        modifier = Modifier
            .padding(end = 8.dp)
            .size(20.dp),
    )

    Text(
        text = amount.categoryName,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(end = 8.dp),
    )

    amount.description?.let {
        Text(
            text = it,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8F),
        )
    }

    Spacer(modifier = Modifier.weight(1F))

    Text(
        text = formatAmount(amount.amount),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}
