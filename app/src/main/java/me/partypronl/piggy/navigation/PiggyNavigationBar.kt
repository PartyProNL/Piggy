package me.partypronl.piggy.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import me.partypronl.piggy.R
import me.partypronl.piggy.presentation.navigation.MainNavigation
import me.partypronl.piggy.presentation.navigation.MainNavigationViewModel
import me.partypronl.piggy.presentation.util.EventFlow
import me.partypronl.piggy.util.CollectEvents
import org.koin.androidx.compose.koinViewModel

@Composable
fun PiggyNavigationBar(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: MainNavigationViewModel = koinViewModel(),
) {
    viewModel.navigation.HandleNavigation(navController)
    val currentBackStackEntry by navController.currentBackStackEntryAsState()

    Content(
        currentDestination = currentBackStackEntry?.destination,
        onClickHome = viewModel::onHomeClicked,
        onClickTracking = viewModel::onTrackingClicked,
        onClickBudget = viewModel::onBudgetClicked,
        modifier = modifier,
    )
}

@Composable
private fun Content(
    currentDestination: NavDestination?,
    onClickHome: () -> Unit,
    onClickTracking: () -> Unit,
    onClickBudget: () -> Unit,
    modifier: Modifier = Modifier,
) = NavigationBar(
    modifier = modifier,
) {
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = NavigationBarDefaults.containerColor,
        indicatorColor = MaterialTheme.colorScheme.onSurface,
    )

    NavigationBarItem(
        selected = currentDestination?.hasRoute(RootNavGraph.Home::class) ?: false,
        onClick = onClickHome,
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_home),
                contentDescription = stringResource(R.string.main_navigation_home),
            )
        },
        label = {
            Text(text = stringResource(R.string.main_navigation_home))
        },
        colors = itemColors,
    )

    NavigationBarItem(
        selected = currentDestination?.hasRoute(RootNavGraph.Tracking::class) ?: false,
        onClick = onClickTracking,
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_tracking),
                contentDescription = stringResource(R.string.main_navigation_tracking),
            )
        },
        label = {
            Text(text = stringResource(R.string.main_navigation_tracking))
        },
        colors = itemColors,
    )

    NavigationBarItem(
        selected = currentDestination?.hasRoute(RootNavGraph.Budget::class) ?: false,
        onClick = onClickBudget,
        icon = {
            Icon(
                painter = painterResource(R.drawable.ic_wallet),
                contentDescription = stringResource(R.string.main_navigation_budget),
            )
        },
        label = {
            Text(text = stringResource(R.string.main_navigation_budget))
        },
        colors = itemColors,
    )
}

@Composable
private fun EventFlow<MainNavigation>.HandleNavigation(navController: NavController) {
    CollectEvents {
        when (it) {
            is MainNavigation.OpenHome -> navController.navigate(RootNavGraph.Home) {
                popUpTo(0) { inclusive = true }
            }
            is MainNavigation.OpenTracking -> navController.navigate(RootNavGraph.Tracking) {
                popUpTo(0) { inclusive = true }
            }
            is MainNavigation.OpenBudget -> navController.navigate(RootNavGraph.Budget) {
                popUpTo(0) { inclusive = true }
            }
        }
    }
}
