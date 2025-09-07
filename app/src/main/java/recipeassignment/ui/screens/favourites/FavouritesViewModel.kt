package recipeassignment.ui.screens.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.data.repository.LocalDbRecipesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import recipeassignment.navigation.Screen.Favorites.route
import recipeassignment.ui.screens.favourites.model.FavouriteUiEvents
import recipeassignment.ui.screens.favourites.model.FavouritesUiState
import recipeassignment.ui.screens.home.model.HomeUiEvents
import recipeassignment.ui.screens.home.model.Recipe
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val localDbRepository: LocalDbRecipesRepository
)  : ViewModel(){


    init {
        fetchFavouriteRecipeList()
    }

    private val _recipeDetailUiState = MutableStateFlow(FavouritesUiState())
    val uiState = _recipeDetailUiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<FavouriteUiEvents>()
    val uiEvent = _uiEvent.asSharedFlow()

    private fun fetchFavouriteRecipeList(){
        viewModelScope.launch {
            localDbRepository.observeFavoriteRecipes()
                .collect { favoriteRecipes ->
                    _recipeDetailUiState.value = _recipeDetailUiState.value.copy(
                        favouriteRecipeDetails = favoriteRecipes.map {
                            Recipe(
                                id = it.id,
                                name = it.title,
                                timeToReady = "${it.readyInMinutes} min",
                                image = it.image ?: ""
                            )
                        }
                    )
                }
        }
    }

    fun onRecipeClick(route : String , recipeId : Int){
        viewModelScope.launch {
            _uiEvent.emit(FavouriteUiEvents.NavigateToRecipeDetails(route , recipeId))
        }
    }
}