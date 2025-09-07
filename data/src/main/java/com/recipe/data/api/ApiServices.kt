package com.recipe.data.api

import com.recipe.data.entity.RecipeEntity
import com.recipe.data.model.RecipeDetailsEntity
import com.recipe.data.model.Recipes
import com.recipe.data.model.RecipesListResponse
import com.recipe.data.model.SimilarRecipes
import com.recipe.data.utils.BASE_URL
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiServices {
    @GET(BASE_URL+"users")
    suspend fun getUsers(): List<RecipeEntity>

    @GET("https://api.spoonacular.com/recipes/random")
    suspend fun getRandomRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int = 20
    ): Response<RecipesListResponse>


    @GET(BASE_URL + "https://api.spoonacular.com/recipes/{id}/similar")
    suspend fun getSimilarRecipes(
        @Path("id") recipeId: Int,
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int? = null  // Optional: limit results
    ): Response<List<SimilarRecipes>>


    @GET(BASE_URL + "recipes/{id}/information")
    suspend fun getRecipeInformation(
        @Path("id") recipeId: Int,
        @Query("apiKey") apiKey: String,
        @Query("includeNutrition") includeNutrition: Boolean = false
    ): Response<RecipeDetailsEntity>


}

