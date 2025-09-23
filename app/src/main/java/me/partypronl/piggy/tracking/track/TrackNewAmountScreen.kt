package me.partypronl.piggy.tracking.track

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.domain.tracking.category.model.Category
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.generic.NavigablePiggyTopBar
import me.partypronl.piggy.generic.PiggyHeader
import me.partypronl.piggy.generic.button.PiggyButton
import me.partypronl.piggy.navigation.RootNavGraph
import me.partypronl.piggy.presentation.tracking.track.TrackNewAmountArgs
import me.partypronl.piggy.presentation.tracking.track.TrackNewAmountNavigation
import me.partypronl.piggy.presentation.tracking.track.TrackNewAmountUIModel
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

    Content(
        type = type,
        category = category,
        uiModel = uiModel,
        onClickBack = viewModel::onBackClicked,
        onClickSave = viewModel::onSaveClicked,
        modifier = modifier,
    )
}

@Composable
private fun Content(
    type: AmountType,
    category: Category,
    uiModel: TrackNewAmountUIModel,
    onClickBack: () -> Unit,
    onClickSave: () -> Unit,
    modifier: Modifier = Modifier,
) = Scaffold(
    topBar = {
        NavigablePiggyTopBar(
            text = if (type == AmountType.Expense) {
                stringResource(R.string.track_expense)
            } else {
                stringResource(R.string.track_income)
            },
            leadingButton = {
                IconButton(
                    onClick = onClickBack,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_chevron_left),
                        contentDescription = stringResource(R.string.back),
                    )
                }
            },
        )
    },
    modifier = modifier,
) { innerPadding ->
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 40.dp)
            .padding(innerPadding),
    ) {
        PiggyHeader(
            title = stringResource(R.string.track_new_amount_title),
            subtitle = stringResource(R.string.track_new_amount_subtitle, category.name.lowercase()),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp),
        )

        Spacer(modifier = Modifier.weight(1F))

        PiggyButton(
            onClick = onClickSave,
            enabled = uiModel.canSave,
            text = stringResource(R.string.track_new_amount_save),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
        )
    }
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
