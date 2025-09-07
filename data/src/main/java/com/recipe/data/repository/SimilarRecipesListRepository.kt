package com.recipe.data.repository


import com.recipe.data.api.ApiServices
import com.recipe.data.api.safeApiCall
import com.recipe.data.model.SimilarRecipes
import com.recipe.data.utils.NetworkStatus
import javax.inject.Inject

class SimilarRecipesListRepository @Inject constructor(
    private val apiServices: ApiServices
) {
    /**
     * Fetch similar recipes safely
     */
    suspend fun fetchSimilarRecipes(
        recipeId: Int,
        apiKey: String,
        number: Int? = null
    ): NetworkStatus<List<SimilarRecipes>> {
        return safeApiCall(
            call = { apiServices.getSimilarRecipes(recipeId = recipeId, apiKey = apiKey, number = number) },
            result = { it ?: emptyList() } // map null response to empty list
        )
    }
}