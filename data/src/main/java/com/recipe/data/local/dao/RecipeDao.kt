package com.recipe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.entity.RecipeWithDetails

@Dao
interface RecipeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: RecipeEntity)

    @Transaction
    @Query("SELECT * FROM recipes WHERE id = :recipeId")
    suspend fun getRecipeById(recipeId: Int): RecipeWithDetails?

    @Transaction
    @Query("SELECT * FROM recipes")
    suspend fun getAllRecipes(): List<RecipeWithDetails>

    @Transaction
    @Query("SELECT * FROM recipes WHERE title LIKE '%' || :query || '%'")
    suspend fun searchRecipes(query: String): List<RecipeWithDetails>

    @Query("DELETE FROM recipes")
    suspend fun clearRecipes()
}