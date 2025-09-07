package recipeassignment.ui.screens.home

import androidx.compose.ui.window.isPopupLayout
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.data.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import recipeassignment.ui.screens.home.model.HomeUiEvents
import recipeassignment.ui.screens.home.model.HomeUiState
import recipeassignment.ui.screens.home.model.Recipe
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository
) : ViewModel() {

    private val _homeUiState = MutableStateFlow(
        HomeUiState(
            allRecipes = listOf(
                Recipe(
                    name = "Shahi Paneer",
                    timeToReady = "25 min",
                    image = "image"
                ),
                Recipe(
                    name = "Shahi Paneer",
                    timeToReady = "25 min",
                    image = "image"
                ),
                Recipe(
                    name = "Shahi Paneer",
                    timeToReady = "25 min",
                    image = "image"
                )
            ),
            popularRecipes = listOf(
                Recipe(
                    name = "Shahi Paneer",
                    timeToReady = "25 min",
                    image = "image"
                ),
                Recipe(
                    name = "Shahi Paneer",
                    timeToReady = "25 min",
                    image = "image"
                ),
                Recipe(
                    name = "Shahi Paneer",
                    timeToReady = "25 min",
                    image = "image"
                )
            )
        )
    )
    val uiState = _homeUiState.asStateFlow()
    private val _uiEvent = MutableSharedFlow<HomeUiEvents>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun onRecipeClick(route: String){
        viewModelScope.launch {
            _uiEvent.emit(HomeUiEvents.NavigateToRecipeDetails(route))
        }
    }


}