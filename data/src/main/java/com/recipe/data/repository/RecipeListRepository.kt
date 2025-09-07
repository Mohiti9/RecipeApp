package com.recipe.data.repository


import com.recipe.data.api.ApiServices
import com.recipe.data.api.safeApiCall
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.model.Recipes
import com.recipe.data.model.RecipesListResponse
import com.recipe.data.utils.NetworkStatus
import javax.inject.Inject

class RecipeListRepository @Inject constructor(
    private val apiServices: ApiServices
)  {

    /**
     * Fetch random recipes safely
     */
    suspend fun fetchRandomRecipes(
        apiKey: String,
        number: Int = 20
    ): NetworkStatus<RecipesListResponse> {
        return safeApiCall(
            call = { apiServices.getRandomRecipes(apiKey, number) },
            result = { it } // map API response to List<Recipes>
        )
    }
}