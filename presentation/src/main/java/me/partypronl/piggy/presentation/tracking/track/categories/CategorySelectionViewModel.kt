package me.partypronl.piggy.presentation.tracking.track.categories

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import me.partypronl.piggy.domain.tracking.category.ObserveCategories
import me.partypronl.piggy.presentation.tracking.track.categories.model.CategorySelectionUIModel
import me.partypronl.piggy.presentation.tracking.track.categories.model.SelectableCategoryUIModel
import me.partypronl.piggy.presentation.util.MutableEventFlow
import me.partypronl.piggy.presentation.util.asEventFlow
import me.partypronl.piggy.presentation.util.emitEvent
import me.partypronl.piggy.presentation.util.launchCatchingOnIO
import org.koin.android.annotation.KoinViewModel
import org.koin.core.annotation.InjectedParam

@KoinViewModel
class CategorySelectionViewModel(
    @InjectedParam private val args: CategorySelectionArgs,
    private val observeCategories: ObserveCategories,
    private val mapper: CategorySelectionUIMapper,
) : ViewModel() {

    private val _uiModel = MutableStateFlow(CategorySelectionUIModel())
    val uiModel by lazy {
        startObservingCategories()
        _uiModel.asStateFlow()
    }

    private val _navigation = MutableEventFlow<CategorySelectionNavigation>()
    val navigation = _navigation.asEventFlow()

    private var nameOfCategoryToSelect: String? = null

    fun onCategoryClicked(uiModel: SelectableCategoryUIModel) {
        if (_uiModel.value.selectedCategory == uiModel ) {
            _uiModel.update { it.copy(selectedCategory = null) }
        } else {
            _uiModel.update { it.copy(selectedCategory = uiModel) }
        }
    }

    fun onBackClicked() {
        _navigation.emitEvent(CategorySelectionNavigation.GoBack)
    }

    fun onContinueClicked() {
        _uiModel.value.selectedCategory?.let { selectedCategory ->
            _navigation.emitEvent(
                CategorySelectionNavigation.OpenTrackAmount(
                    type = args.type,
                    category = selectedCategory.category,
                )
            )
        }
    }

    fun onNewClicked() {
        _navigation.emitEvent(CategorySelectionNavigation.OpenCreateCategory)
    }

    fun onCategoryCreated(name: String) {
        nameOfCategoryToSelect = name
    }

    private fun startObservingCategories() = viewModelScope.launchCatchingOnIO(::onObserveCategoriesError) {
        observeCategories(args.type).collectLatest { categories ->
            val mapped = mapper.toUIModels(categories)
            _uiModel.update { it.copy(categories = mapped) }

            nameOfCategoryToSelect?.let { name ->
                val newCategory = _uiModel.value.categories?.find { it.name == name } ?: return@let
                _uiModel.update { it.copy(selectedCategory = newCategory) }
            }
        }
    }

    private fun onObserveCategoriesError(throwable: Throwable) {
        Log.e("CategorySelectionViewModel", "An error occurred observing categories", throwable)
    }
}
