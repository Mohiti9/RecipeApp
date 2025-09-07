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
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import recipeassignment.ui.screens.favourites.model.FavouriteUiEvents
import recipeassignment.ui.screens.home.model.HomeUiEvents
import recipeassignment.ui.screens.home.model.HomeUiState
import recipeassignment.ui.screens.home.model.Recipe
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository,
    private val apiRepository: RecipeListRepository,
    private val localDbRepository: LocalDbRecipesRepository
) : ViewModel() {


    init {
        // Fetch from API when ViewModel is created
        observeLocalRecipes()
    }

    private val _homeUiState = MutableStateFlow(HomeUiState())
    val uiState = _homeUiState.asStateFlow()
    private val _uiEvent = MutableSharedFlow<HomeUiEvents>()
    val uiEvent = _uiEvent.asSharedFlow()
    // 🔹 Search query state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    // 🔹 Search results (only recipe names)
    private val _searchResults = MutableStateFlow<List<RecipeEntity>>(emptyList())
    val searchResults = _searchResults.asStateFlow()


    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        observeSearch()
    }

    fun onRecipeClick(route : String , recipeId : Int){
        viewModelScope.launch {
            _uiEvent.emit(HomeUiEvents.NavigateToRecipeDetails(route , recipeId))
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


    private fun observeSearch() {
        viewModelScope.launch {
            _searchQuery
                .debounce(300)
                .distinctUntilChanged()
                .flatMapLatest { query ->
                    if (query.isBlank()) {
                        flowOf(emptyList())
                    } else {
                        localDbRepository.searchRecipesByName(query)
                    }
                }
                .collect { results ->
                    Log.d("HomeViewModel", "Search results: $results")
                    _searchResults.value = results
                }
        }
    }


}