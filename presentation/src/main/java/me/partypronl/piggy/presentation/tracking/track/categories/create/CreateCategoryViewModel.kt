package me.partypronl.piggy.presentation.tracking.track.categories.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import me.partypronl.piggy.domain.tracking.category.CreateCategory
import me.partypronl.piggy.presentation.tracking.track.categories.create.model.CreateCategoryUIModel
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import me.partypronl.piggy.presentation.util.launchCatchingOnIO
import org.koin.android.annotation.KoinViewModel
import org.koin.core.annotation.InjectedParam

@KoinViewModel
class CreateCategoryViewModel(
    @InjectedParam private val args: CreateCategoryArgs,
    private val createCategory: CreateCategory,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(CreateCategoryUIModel())
    val uiModel = _uiModel.asStateFlow()

    private val _navigation = MutableEventFlow<CreateCategoryNavigation>()
    val navigation = _navigation.asEventFlow()

    fun onScreenStarted() {
        _uiModel.value = CreateCategoryUIModel()
    }

    fun onNameInput(name: String) {
        _uiModel.value = _uiModel.value.copy(currentName = name)
    }

    fun onSaveClicked() = viewModelScope.launchCatchingOnIO {
        val categoryName = _uiModel.value.currentName
        createCategory(
            name = categoryName,
            type = args.type,
        )

        _navigation.emitEvent(CreateCategoryNavigation.GoBack)
        args.updateSelectionViewModel(categoryName)
    }

    fun onBackClicked() {
        _navigation.emitEvent(CreateCategoryNavigation.GoBack)
    }
}
