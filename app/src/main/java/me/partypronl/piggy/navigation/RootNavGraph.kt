package me.partypronl.piggy.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import me.partypronl.piggy.budget.BudgetScreen
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.home.HomeScreen
import me.partypronl.piggy.login.LoginScreen
import me.partypronl.piggy.tracking.TrackingScreen
import me.partypronl.piggy.tracking.new.CategorySelectionScreen
import me.partypronl.piggy.util.createNavType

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

    @Serializable
    data class SelectCategory(val type: AmountType)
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

    composable<RootNavGraph.SelectCategory>(
        typeMap = mapOf(createNavType(AmountType::class)),
    ) {
        CategorySelectionScreen(
            type = it.toRoute<RootNavGraph.SelectCategory>().type,
            navController = navController,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
