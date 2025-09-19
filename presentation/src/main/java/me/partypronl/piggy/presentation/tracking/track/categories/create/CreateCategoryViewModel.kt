package me.partypronl.piggy.presentation.tracking.track.categories.create

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import me.partypronl.piggy.domain.tracking.category.CreateCategory
import me.partypronl.piggy.presentation.tracking.track.categories.create.model.CreateCategoryUIModel
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class CreateCategoryViewModel(
    private val args: CreateCategoryArgs,
    private val createCategory: CreateCategory,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(CreateCategoryUIModel())
    val uiModel = _uiModel.asStateFlow()

    private val _navigation = MutableEventFlow<CreateCategoryNavigation>()
    val navigation = _navigation.asEventFlow()

    fun onNameInput(name: String) {
        _uiModel.value = _uiModel.value.copy(currentName = name)
    }

    fun onSaveClicked() {
        createCategory(
            name = _uiModel.value.currentName,
            type = args.type,
        )

        _navigation.emitEvent(CreateCategoryNavigation.GoBack)
    }

    fun onBackClicked() {
        _navigation.emitEvent(CreateCategoryNavigation.GoBack)
    }
}
