package me.partypronl.piggy.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

@Composable
fun RootNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) = NavHost(
    navController = navController,
    startDestination = RootNavGraph.Login,
    modifier = modifier,
) {
    rootRoutes(navController)
}
