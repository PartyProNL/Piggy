package me.partypronl.piggy.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import me.partypronl.piggy.login.LoginScreen

@Serializable
data object RootNavGraph {

    @Serializable
    data object Login

    @Serializable
    data object Home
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
        Text(text = "Home")
    }
}
