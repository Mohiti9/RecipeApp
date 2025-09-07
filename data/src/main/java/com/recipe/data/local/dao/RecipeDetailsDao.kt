package com.recipe.data.local.dao

import androidx.room.*
import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.entity.IngredientEntity
import com.recipe.data.entity.InstructionStepEntity
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.entity.RecipeWithDetails
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDetailsDao {

    // -------------------- INSERT --------------------
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: RecipeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIngredients(ingredients: List<IngredientEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSteps(steps: List<InstructionStepEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEquipment(equipment: List<EquipmentEntity>)

    @Transaction
    @Query("SELECT * FROM recipes WHERE id = :recipeId")
    fun observeRecipeWithDetails(recipeId: Int): Flow<RecipeWithDetails?>



    @Transaction
    @Query("SELECT * FROM recipes")
    fun observeAllRecipesWithDetails(): Flow<List<RecipeWithDetails>>

    @Query("UPDATE recipes SET isFavorite = :isFavorite WHERE id = :recipeId")
    suspend fun updateFavorite(recipeId: Int, isFavorite: Boolean)

    @Query("SELECT * FROM recipes WHERE title LIKE '%' || :query || '%' COLLATE NOCASE")
    fun searchRecipesByName(query: String): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM recipes WHERE isFavorite = 1")
    fun observeFavoriteRecipes(): Flow<List<RecipeEntity>>


    @Query("SELECT * FROM recipes WHERE veryPopular = 1")
    fun getPopularRecipes(): Flow<List<RecipeEntity>>

    // Save full recipe (entity + relations)
    @Transaction
    suspend fun insertRecipeWithDetails(details: RecipeWithDetails) {
        insertRecipe(details.recipe)
        insertIngredients(details.ingredients)
        insertEquipment(details.equipment)
    }

    // -------------------- SELECT --------------------
    @Transaction
    @Query("SELECT * FROM recipes WHERE id = :recipeId")
    suspend fun getRecipeWithDetails(recipeId: Int): RecipeWithDetails?

    @Transaction
    @Query("SELECT * FROM recipes")
    suspend fun getAllRecipesWithDetails(): List<RecipeWithDetails>

    @Transaction
    @Query("SELECT * FROM equipment WHERE id = :recipeId")
    fun getAllEquipments(recipeId: Int) : Flow<List<EquipmentEntity>>

    @Transaction
    @Query("SELECT * FROM ingredients WHERE id = :recipeId")
    fun getAllIngredients(recipeId: Int) : Flow<List<IngredientEntity>>

    // -------------------- DELETE --------------------
    @Query("DELETE FROM recipes WHERE id = :recipeId")
    suspend fun deleteRecipe(recipeId: Int)

    @Query("DELETE FROM ingredients WHERE recipeId = :recipeId")
    suspend fun deleteIngredientsForRecipe(recipeId: Int)

    @Query("DELETE FROM instruction_steps WHERE recipeId = :recipeId")
    suspend fun deleteStepsForRecipe(recipeId: Int)

    @Query("DELETE FROM equipment WHERE recipeId = :recipeId")
    suspend fun deleteEquipmentForRecipe(recipeId: Int)

    @Transaction
    suspend fun deleteRecipeWithDetails(recipeId: Int) {
        deleteIngredientsForRecipe(recipeId)
        deleteStepsForRecipe(recipeId)
        deleteEquipmentForRecipe(recipeId)
        deleteRecipe(recipeId)
    }
}
