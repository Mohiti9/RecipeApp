package recipeassignment.ui.screens.home

import android.util.Log
import androidx.compose.ui.window.isPopupLayout
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.mapper.toEntity
import com.recipe.data.repository.HomeRepository
import com.recipe.data.repository.LocalDbRecipesRepository
import com.recipe.data.repository.RecipeListRepository
import com.recipe.data.utils.API_KEY
import com.recipe.data.utils.NetworkStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import recipeassignment.ui.screens.favourites.model.FavouriteUiEvents
import recipeassignment.ui.screens.home.model.BottomSheetState
import recipeassignment.ui.screens.home.model.HomeUiEvents
import recipeassignment.ui.screens.home.model.HomeUiState
import recipeassignment.ui.screens.home.model.Recipe
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val localDbRepository: LocalDbRecipesRepository
) : ViewModel() {


    init {
        // Fetch from API when ViewModel is created
        observeLocalRecipes()
    }

    private fun observeSearch() {
        viewModelScope.launch {
            _homeUiState
                .map { it.searchQuery }
                .debounce(300)
                .distinctUntilChanged()
                .flatMapLatest { query ->
                    when {
                        query.isBlank() -> {
                            flowOf(emptyList())
                        }
                        else -> {
                            localDbRepository.searchRecipesByName(query)
                        }
                    }
                }
                .collect { results ->
                    Log.d("HomeViewModel", "Search results: $results")

                    _homeUiState.update { current ->
                        current.copy(searchResult = results)
                    }
                }
        }
    }



    private val _homeUiState = MutableStateFlow(HomeUiState())
    val uiState = _homeUiState.asStateFlow()
    private val _uiEvent = MutableSharedFlow<HomeUiEvents>()
    val uiEvent = _uiEvent.asSharedFlow()


    fun onSearchQueryChanged(query: String) {
        _homeUiState.update { uiState ->
            uiState.copy(searchQuery = query)
        }
        observeSearch()

    }

    fun onRecipeClick(route : String , recipeId : Int){
        viewModelScope.launch {
            _uiEvent.emit(HomeUiEvents.NavigateToRecipeDetails(route , recipeId))
        }
    }

    fun onSearchItemClick(recipe: RecipeEntity){
        viewModelScope.launch {
            _uiEvent.emit(HomeUiEvents.OnSearchItemClick(recipe))
        }
    }

    fun updateBottomSheet(newState: BottomSheetState?){
        _homeUiState.update { uiState->
            uiState.copy(bottomSheetState = newState)
        }
    }


    private fun observeLocalRecipes() {
        viewModelScope.launch {
            localDbRepository.observeAllRecipesWithDetails()
                .collect { recipes ->
                    _homeUiState.value = _homeUiState.value.copy(
                        allRecipes = recipes.map {
                            Recipe(
                                id = it.recipe.id,
                                name = it.recipe.title,
                                timeToReady = "${it.recipe.readyInMinutes} min",
                                image = it.recipe.image ?: ""
                            )
                        },
                        popularRecipes = recipes
                            .filter { it.recipe.veryPopular == true }
                            .map {
                                Recipe(
                                    id = it.recipe.id,
                                    name = it.recipe.title,
                                    timeToReady = "${it.recipe.readyInMinutes} min",
                                    image = it.recipe.image ?: ""
                                )
                            }
                    )
                }
        }
    }

    fun onFavoriteClick(recipeId: Int){
        viewModelScope.launch(Dispatchers.IO) {
            localDbRepository.setFavorite(recipeId , true)
        }
    }

}