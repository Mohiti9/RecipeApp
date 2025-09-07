package com.recipe.data.local.dao

import androidx.room.*
import com.recipe.data.entity.SimilarRecipesEntity
import com.recipe.data.model.SimilarRecipes

@Dao
interface SimilarRecipesDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: SimilarRecipesEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllRecipes(recipes: List<SimilarRecipesEntity>)

    @Query("SELECT * FROM similar_recipes")
    suspend fun getAllRecipes(): List<SimilarRecipesEntity>

    @Query("SELECT * FROM similar_recipes WHERE id = :id")
    suspend fun getRecipeById(id: Int): SimilarRecipesEntity?

    @Delete
    suspend fun deleteRecipe(recipe: SimilarRecipesEntity)

    @Query("DELETE FROM similar_recipes")
    suspend fun clearAll()
}
