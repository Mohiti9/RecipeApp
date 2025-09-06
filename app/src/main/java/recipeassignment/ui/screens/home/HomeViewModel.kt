package recipeassignment.ui.screens.home

import androidx.lifecycle.ViewModel
import com.recipe.data.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import recipeassignment.ui.screens.home.model.HomeUiEvents
import recipeassignment.ui.screens.home.model.HomeUiState
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
 private val repository: HomeRepository
): ViewModel() {

 private val _homeUiState = MutableStateFlow(HomeUiState())
 val uiState = _homeUiState.asStateFlow()
 private val _uiEvent = MutableSharedFlow<HomeUiEvents>()
 val uiEvent = _uiEvent.asSharedFlow()


}