package me.partypronl.piggy.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import me.partypronl.piggy.budget.BudgetScreen
import me.partypronl.piggy.home.HomeScreen
import me.partypronl.piggy.login.LoginScreen
import me.partypronl.piggy.tracking.TrackingScreen

@Serializable
data object RootNavGraph {

    @Serializable
    data object Login

    @Serializable
    data object Home

    @Serializable
    data object Tracking

    @Serializable
    data object Budget
}

fun NavGraphBuilder.rootRoutes(
    navController: NavController,
) {
    composable<RootNavGraph.Login> {
        LoginScreen(
            navController = navController,
            modifier = Modifier.fillMaxSize(),
        )
    }

    composable<RootNavGraph.Home> {
        HomeScreen(
            navController = navController,
            modifier = Modifier.fillMaxSize(),
        )
    }

    composable<RootNavGraph.Tracking> {
        TrackingScreen(
            navController = navController,
            modifier = Modifier.fillMaxSize(),
        )
    }

    composable<RootNavGraph.Budget> {
        BudgetScreen(
            navController = navController,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
