package me.partypronl.piggy.tracking.track.categories.create

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import me.partypronl.piggy.R
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.generic.button.PiggyButton
import me.partypronl.piggy.presentation.tracking.track.categories.create.CreateCategoryArgs
import me.partypronl.piggy.presentation.tracking.track.categories.create.CreateCategoryNavigation
import me.partypronl.piggy.presentation.tracking.track.categories.create.CreateCategoryViewModel
import me.partypronl.piggy.presentation.tracking.track.categories.create.model.CreateCategoryUIModel
import me.partypronl.piggy.presentation.util.EventFlow
import me.partypronl.piggy.util.CollectEvents
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun CreateCategorySheet(
    type: AmountType,
    visible: Boolean,
    onDismissRequest: () -> Unit,
    updateSelectionViewModel: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CreateCategoryViewModel = koinViewModel {
        parametersOf(CreateCategoryArgs(
            type = type,
            updateSelectionViewModel = updateSelectionViewModel,
        ))
    },
) {
    val uiModel by viewModel.uiModel.collectAsState()
    viewModel.navigation.HandleNavigation(onDismissRequest)

    LaunchedEffect(visible) {
        if (visible) viewModel.onScreenStarted()
    }

    if (visible) {
        Content(
            type = type,
            uiModel = uiModel,
            onClickBack = viewModel::onBackClicked,
            onClickSave = viewModel::onSaveClicked,
            onNameInput = viewModel::onNameInput,
            modifier = modifier,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(
    type: AmountType,
    uiModel: CreateCategoryUIModel,
    onClickBack: () -> Unit,
    onClickSave: () -> Unit,
    onNameInput: (String) -> Unit,
    modifier: Modifier = Modifier,
) = ModalBottomSheet(
    onDismissRequest = onClickBack,
    modifier = modifier,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 40.dp),
    ) {
        OutlinedTextField(
            value = uiModel.currentName,
            onValueChange = onNameInput,
            label = {
                Text(
                    text = stringResource(R.string.new_category_label),
                )
            },
            placeholder = {
                Text(
                    text = if (type == AmountType.Expense) {
                        stringResource(R.string.new_category_placeholder_expense)
                    } else {
                        stringResource(R.string.new_category_placeholder_income)
                    }
                )
            },
            modifier = Modifier.fillMaxWidth(),
        )

        PiggyButton(
            onClick = onClickSave,
            enabled = uiModel.canSave,
            text = stringResource(R.string.save_category),
            icon = R.drawable.ic_check,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun EventFlow<CreateCategoryNavigation>.HandleNavigation(
    onDismissRequest: () -> Unit,
) {
    CollectEvents {
        when (it) {
            is CreateCategoryNavigation.GoBack -> onDismissRequest()
        }
    }
}
