package com.recipe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.recipe.data.entity.IngredientEntity

@Dao
interface IngredientDao {

    // Insert a list of ingredients for a recipe
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIngredients(ingredients: List<IngredientEntity>)

    // Get ingredients by recipe id
    @Query("SELECT * FROM ingredients WHERE recipeId = :recipeId")
    suspend fun getIngredientsForRecipe(recipeId: Int): List<IngredientEntity>

    // Search ingredient by name (optional)
    @Query("SELECT * FROM ingredients WHERE name LIKE '%' || :query || '%'")
    suspend fun searchIngredient(query: String): List<IngredientEntity>

    // Delete all ingredients for a recipe
    @Query("DELETE FROM ingredients WHERE recipeId = :recipeId")
    suspend fun clearIngredientsForRecipe(recipeId: Int)

    // Delete all ingredients
    @Query("DELETE FROM ingredients")
    suspend fun clearAllIngredients()
}