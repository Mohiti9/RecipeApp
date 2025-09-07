package com.recipe.data.repository

import com.recipe.data.api.ApiServices
import com.recipe.data.api.safeApiCall
import com.recipe.data.model.RecipeDetailsEntity
import com.recipe.data.utils.NetworkStatus
import javax.inject.Inject

class RecipeDetailRepository  @Inject constructor(
    private val apiServices: ApiServices
) {

    suspend fun fetchRecipeInformation(
        recipeId: Int,
        apiKey: String,
        includeNutrition: Boolean = false
    ): NetworkStatus<RecipeDetailsEntity> {
        return safeApiCall(
            call = { apiServices.getRecipeInformation(recipeId, apiKey, includeNutrition) },
            result = { it } // identity mapping since the API returns RecipeDetailsEntity
        )
    }
}