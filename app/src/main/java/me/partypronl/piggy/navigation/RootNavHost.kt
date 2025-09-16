package me.partypronl.piggy.navigation

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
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
    modifier = modifier.background(MaterialTheme.colorScheme.surfaceContainerHighest),
) {
    rootRoutes(navController)
}
