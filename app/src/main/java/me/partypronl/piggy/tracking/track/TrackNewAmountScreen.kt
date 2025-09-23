package me.partypronl.piggy.tracking.track

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.navigation.RootNavGraph
import me.partypronl.piggy.presentation.tracking.track.TrackNewAmountArgs
import me.partypronl.piggy.presentation.tracking.track.TrackNewAmountNavigation
import me.partypronl.piggy.presentation.tracking.track.TrackNewAmountViewModel
import me.partypronl.piggy.presentation.util.EventFlow
import me.partypronl.piggy.util.CollectEvents
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun TrackNewAmountScreen(
    navController: NavController,
    type: AmountType,
    category: Category,
    modifier: Modifier = Modifier,
    viewModel: TrackNewAmountViewModel = koinViewModel {
        parametersOf(TrackNewAmountArgs(type, category))
    },
) {
    val uiModel by viewModel.uiModel.collectAsState()
    viewModel.navigation.HandleNavigation(navController)

    // TODO
}

@Composable
private fun EventFlow<TrackNewAmountNavigation>.HandleNavigation(
    navController: NavController,
) {
    CollectEvents {
        when (it) {
            is TrackNewAmountNavigation.GoBack -> navController.popBackStack()
            is TrackNewAmountNavigation.OpenTracking -> navController.navigate(RootNavGraph.Tracking) {
                popUpTo(0) { inclusive = false }
            }
        }
    }
}
