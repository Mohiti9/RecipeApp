package recipeassignment.ui.screens.home.model

import androidx.compose.runtime.Immutable
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.model.Ingredients

@Immutable
data class HomeUiState(
    val searchQuery: String = "",
    val searchResult: List<RecipeEntity> = emptyList(),
    val popularRecipes: List<Recipe> = emptyList(),
    val allRecipes: List<Recipe> = emptyList(),
    val bottomSheetState: BottomSheetState? = null
)

sealed class BottomSheetState() {
    data class SearchBottomSheet(val recipe: RecipeEntity) : BottomSheetState()
    data class IngredientBottomSheet(val recipe: RecipeEntity) : BottomSheetState()
    data class SimilarRecipeBottomSheet(val recipe: RecipeEntity) : BottomSheetState()
}