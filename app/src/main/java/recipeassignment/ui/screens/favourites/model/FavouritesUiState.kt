package recipeassignment.ui.screens.favourites.model

import androidx.compose.runtime.Immutable
import com.recipe.data.model.Recipes
import recipeassignment.ui.screens.home.model.Recipe

@Immutable
data class FavouritesUiState(
    val favouriteRecipeDetails : List<Recipe> = emptyList(),
)