package recipeassignment.ui.screens.recipeDetails

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipe.data.model.Recipes
import com.recipe.data.repository.LocalDbRecipesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import recipeassignment.ui.screens.recipeDetails.model.Equipment
import recipeassignment.ui.screens.recipeDetails.model.RecipeDetailsUiState
import javax.inject.Inject

@HiltViewModel
class RecipeDetailsScreenViewModel @Inject constructor(
    private val localDbRepository: LocalDbRecipesRepository
)  : ViewModel() {

    private val _recipeDetailUiState = MutableStateFlow(RecipeDetailsUiState())
    val uiState = _recipeDetailUiState.asStateFlow()

    private val _isRecipeFaviorte = MutableStateFlow(false)
    val isRecipeFavoriteUiState = _isRecipeFaviorte.asStateFlow()


    fun loadRecipe(recipeId: Int) {
        viewModelScope.launch {
            localDbRepository.observeRecipeWithDetails(recipeId)
                .collect { recipeWithDetails ->
                    recipeWithDetails?.let { recipe ->
                        _recipeDetailUiState.value = _recipeDetailUiState.value.copy(
                            recipeDetails = Recipes(
                                id = recipe.recipe.id,
                                title = recipe.recipe.title,
                                image = recipe.recipe.image,
                                readyInMinutes = recipe.recipe.readyInMinutes,
                                servings = recipe.recipe.servings,
                                instructions = recipe.recipe.instructions,
                                summary = recipe.recipe.summary,
                                pricePerServing = recipe.recipe.pricePerServing
                            )
                        )
                        _isRecipeFaviorte.value = recipe.recipe.isFavorite
                    }
                }


            localDbRepository.getAllEquipments(recipeId)
                .collect{ equipment ->
                    Log.d("EquipmentV", equipment?.size.toString() ?: "Test")
                    equipment?.let {
                        _recipeDetailUiState.value = _recipeDetailUiState.value.copy(
                            equipment = equipment.map {
                                Equipment(
                                    image = it.image,
                                    title = it.name
                                )
                            }
                        )
                    }
                }

            localDbRepository.getAllIngredients(recipeId)
                .collect{ ingredients ->
                    ingredients?.let {
                        Log.d("IngredientsV", ingredients.size.toString() ?: "Test")
                        _recipeDetailUiState.value = _recipeDetailUiState.value.copy(
                            ingredients = ingredients.map {
                                Equipment(
                                    image = it.image,
                                    title = it.name
                                )
                            }
                        )
                    }
                }



        }
    }

    fun onFavoriteClick(recipeId: Int){
        viewModelScope.launch(Dispatchers.IO) {
            localDbRepository.setFavorite(recipeId , !_isRecipeFaviorte.value)
        }
    }
}