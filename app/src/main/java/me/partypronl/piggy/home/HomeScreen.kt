package me.partypronl.piggy.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import me.partypronl.piggy.generic.PiggyTopBar
import me.partypronl.piggy.navigation.PiggyNavigationBar
import me.partypronl.piggy.tracking.TrackNewAmountFAB

@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
) {


    Content(
        navController = navController,
        modifier = modifier,
    )
}

@Composable
private fun Content(
    navController: NavController,
    modifier: Modifier = Modifier,
) = Scaffold(
    topBar = { PiggyTopBar() },
    bottomBar = { PiggyNavigationBar(navController) },
    floatingActionButton = { TrackNewAmountFAB(navController) },
    modifier = modifier,
) { innerPadding ->
    Column(modifier = Modifier.padding(innerPadding)) {
        Text("Home")
    }
}
