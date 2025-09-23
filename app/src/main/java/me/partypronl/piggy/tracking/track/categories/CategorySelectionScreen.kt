package me.partypronl.piggy.tracking.track.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import me.partypronl.piggy.R
import me.partypronl.piggy.domain.tracking.model.AmountType
import me.partypronl.piggy.generic.NavigablePiggyTopBar
import me.partypronl.piggy.generic.PiggyHeader
import me.partypronl.piggy.generic.button.PiggyButton
import me.partypronl.piggy.generic.chip.PiggyChip
import me.partypronl.piggy.navigation.RootNavGraph
import me.partypronl.piggy.presentation.tracking.track.categories.CategorySelectionArgs
import me.partypronl.piggy.presentation.tracking.track.categories.CategorySelectionNavigation
import me.partypronl.piggy.presentation.tracking.track.categories.CategorySelectionViewModel
import me.partypronl.piggy.presentation.tracking.track.categories.model.CategorySelectionUIModel
import me.partypronl.piggy.presentation.tracking.track.categories.model.SelectableCategoryUIModel
import me.partypronl.piggy.presentation.util.EventFlow
import me.partypronl.piggy.tracking.track.categories.create.CreateCategorySheet
import me.partypronl.piggy.util.CollectEvents
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun CategorySelectionScreen(
    type: AmountType,
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: CategorySelectionViewModel = koinViewModel() {
        parametersOf(CategorySelectionArgs(type))
    },
) {
    val uiModel by viewModel.uiModel.collectAsState()
    var isCreateSheetVisible by remember { mutableStateOf(false) }

    viewModel.navigation.HandleNavigation(
        navController = navController,
        showCreateSheet = { isCreateSheetVisible = true },
    )

    Content(
        type = type,
        uiModel = uiModel,
        onClickBack = viewModel::onBackClicked,
        onClickNew = viewModel::onNewClicked,
        onClickContinue = viewModel::onContinueClicked,
        onClickCategory = viewModel::onCategoryClicked,
        modifier = modifier,
    )

    CreateCategorySheet(
        type = type,
        visible = isCreateSheetVisible,
        onDismissRequest = { isCreateSheetVisible = false },
        updateSelectionViewModel = viewModel::onCategoryCreated,
    )
}

@Composable
private fun Content(
    type: AmountType,
    uiModel: CategorySelectionUIModel,
    onClickBack: () -> Unit,
    onClickNew: () -> Unit,
    onClickContinue: () -> Unit,
    onClickCategory: (SelectableCategoryUIModel) -> Unit,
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
            title = stringResource(R.string.category_selection_title),
            subtitle = stringResource(R.string.category_selection_subtitle),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp),
        )

        uiModel.categories?.let {
            CategoriesList(
                selected = uiModel.selectedCategory,
                categories = it,
                onClickNew = onClickNew,
                onClickCategory = onClickCategory,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Spacer(modifier = Modifier.weight(1F))

        PiggyButton(
            onClick = onClickContinue,
            enabled = uiModel.canContinue,
            text = stringResource(R.string.category_selection_continue),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
        )
    }
}

@Composable
private fun CategoriesList(
    selected: SelectableCategoryUIModel?,
    categories: List<SelectableCategoryUIModel>,
    onClickNew: () -> Unit,
    onClickCategory: (SelectableCategoryUIModel) -> Unit,
    modifier: Modifier = Modifier,
) = FlowRow(
    horizontalArrangement = Arrangement.spacedBy(4.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
    modifier = modifier,
) {
    for (category in categories) {
        CategoryChip(
            category = category,
            selected = selected == category,
            onClick = { onClickCategory(category) },
        )
    }

    NewCategoryChip(onClick = onClickNew)
}

@Composable
private fun NewCategoryChip(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) = PiggyChip(
    selected = false,
    text = stringResource(R.string.new_category),
    onClick = onClick,
    modifier = modifier,
    leadingIcon = R.drawable.ic_add,
)

@Composable
private fun CategoryChip(
    category: SelectableCategoryUIModel,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) = PiggyChip(
    selected = selected,
    text = category.name,
    onClick = onClick,
    modifier = modifier,
)

@Composable
private fun EventFlow<CategorySelectionNavigation>.HandleNavigation(
    navController: NavController,
    showCreateSheet: () -> Unit,
) {
    CollectEvents {
        when (it) {
            is CategorySelectionNavigation.GoBack -> {
                navController.popBackStack()
            }
            is CategorySelectionNavigation.OpenTrackAmount -> navController.navigate(
               RootNavGraph.TrackNewAmount(
                   type = it.type,
                   category = it.category,
               )
            )
            is CategorySelectionNavigation.OpenCreateCategory -> showCreateSheet()
        }
    }
}
