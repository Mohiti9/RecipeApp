package recipeassignment.ui.screens.recipeDetails.model

import androidx.compose.runtime.Immutable
import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.model.Recipes
import recipeassignment.ui.screens.home.model.Recipe

@Immutable
data class RecipeDetailsUiState(
    val recipeDetails : Recipes? = null,
    val equipment : List<Equipment>? = null,
    val ingredients : List<Equipment>? = null
)