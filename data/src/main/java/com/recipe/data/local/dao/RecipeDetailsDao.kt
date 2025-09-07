package com.recipe.data.local.dao

import androidx.room.*
import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.entity.IngredientEntity
import com.recipe.data.entity.InstructionStepEntity
import com.recipe.data.entity.RecipeEntity
import com.recipe.data.entity.RecipeWithDetails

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
