package me.partypronl.piggy.tracking

import androidx.activity.compose.BackHandler
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.material3.ToggleFloatingActionButtonDefaults.animateIcon
import androidx.compose.runtime.derivedStateOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.navigation.RootNavGraph
import me.partypronl.piggy.presentation.tracking.track.selector.TrackNewAmountSelectorNavigation
import me.partypronl.piggy.presentation.tracking.track.selector.TrackNewAmountSelectorViewModel
import me.partypronl.piggy.presentation.util.EventFlow
import me.partypronl.piggy.util.CollectEvents
import org.koin.androidx.compose.koinViewModel

@Composable
fun TrackNewAmountFAB(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: TrackNewAmountSelectorViewModel = koinViewModel(),
) {
    viewModel.navigation.HandleNavigation(navController)

    var menuExpanded by remember { mutableStateOf(false) }
    BackHandler(menuExpanded) { menuExpanded = false }

    Menu(
        expanded = menuExpanded,
        onToggleExpanded = { menuExpanded = !menuExpanded },
        onClickTrackExpense = viewModel::onTrackNewExpenseClicked,
        onClickTrackIncome = viewModel::onTrackNewIncomeClicked,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun Menu(
    expanded: Boolean,
    onToggleExpanded: (Boolean) -> Unit,
    onClickTrackExpense: () -> Unit,
    onClickTrackIncome: () -> Unit,
    modifier: Modifier = Modifier,
) = FloatingActionButtonMenu(
    expanded = expanded,
    modifier = modifier,
    button = {
        val containerColor = MaterialTheme.colorScheme.onSurface
        val iconColor = MaterialTheme.colorScheme.surfaceContainerHighest

        ToggleFloatingActionButton(
            checked = expanded,
            onCheckedChange = onToggleExpanded,
            containerColor = { containerColor },
            containerCornerRadius = { lerp(20.dp, 28.dp, it) }
        ) {
            val icon by remember {
                derivedStateOf {
                    if (checkedProgress > 0.5f) R.drawable.ic_close else R.drawable.ic_add
                }
            }

            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier
                    .animateIcon(
                        checkedProgress = { checkedProgress },
                        color = { iconColor },
                    ),
            )
        }
    }
) {
    FloatingActionButtonMenuItem(
        containerColor = MaterialTheme.colorScheme.onSurface,
        contentColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        onClick = {
            onToggleExpanded(false)
            onClickTrackExpense()
        },
        text = {
            Text(
                text = "Expense",
            )
        },
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_expense),
                contentDescription = null,
            )
        },
    )

    FloatingActionButtonMenuItem(
        containerColor = MaterialTheme.colorScheme.onSurface,
        contentColor = MaterialTheme.colorScheme.surfaceContainerHighest,
        onClick = {
            onToggleExpanded(false)
            onClickTrackIncome()
        },
        text = {
            Text(
                text = "Income",
            )
        },
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_income),
                contentDescription = null,
            )
        },
    )
}

@Composable
private fun EventFlow<TrackNewAmountSelectorNavigation>.HandleNavigation(navController: NavController) {
    CollectEvents {
        when (it) {
            is TrackNewAmountSelectorNavigation.OpenCategorySelection -> {
                navController.navigate(RootNavGraph.SelectCategory(it.type))
            }
        }
    }
}
