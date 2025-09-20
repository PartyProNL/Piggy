package me.partypronl.piggy.presentation.tracking.track.categories

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import me.partypronl.piggy.domain.tracking.category.GetCategories
import me.partypronl.piggy.presentation.tracking.track.categories.model.CategorySelectionUIModel
import me.partypronl.piggy.presentation.tracking.track.categories.model.SelectableCategoryUIModel
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import org.koin.android.annotation.KoinViewModel
import org.koin.core.annotation.InjectedParam

@KoinViewModel
class CategorySelectionViewModel(
    @InjectedParam private val args: CategorySelectionArgs,
    private val getCategories: GetCategories,
    private val mapper: CategorySelectionUIMapper,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(CategorySelectionUIModel())
    val uiModel by lazy {
        loadCategories()
        _uiModel.asStateFlow()
    }

    private val _navigation = MutableEventFlow<CategorySelectionNavigation>()
    val navigation = _navigation.asEventFlow()

    fun onCategoryClicked(uiModel: SelectableCategoryUIModel) {
        if (_uiModel.value.selectedCategory == uiModel ) {
            _uiModel.value = _uiModel.value.copy(selectedCategory = null)
        } else {
            _uiModel.value = _uiModel.value.copy(selectedCategory = uiModel)
        }
    }

    fun onBackClicked() {
        _navigation.emitEvent(CategorySelectionNavigation.GoBack)
    }

    fun onContinueClicked() {
        _navigation.emitEvent(CategorySelectionNavigation.OpenTrackAmount)
    }

    fun onNewClicked() {
        _navigation.emitEvent(CategorySelectionNavigation.OpenCreateCategory)
    }

    fun onCategoryCreated(name: String) {
        loadCategories()
        val newCategory = _uiModel.value.categories?.find { it.name == name } ?: return
        _uiModel.value = _uiModel.value.copy(selectedCategory = newCategory)
    }

    private fun loadCategories() {
        val categories = getCategories(args.type)
        val mapped = mapper.toUIModels(categories)

        _uiModel.value = _uiModel.value.copy(categories = mapped)
    }
}
