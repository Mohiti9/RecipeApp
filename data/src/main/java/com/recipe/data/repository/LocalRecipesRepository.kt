package com.recipe.data.repository

import com.recipe.data.entity.RecipeEntity
import com.recipe.data.entity.IngredientEntity
import com.recipe.data.entity.InstructionStepEntity
import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.entity.RecipeWithDetails
import com.recipe.data.local.dao.RecipeDetailsDao
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalDbRecipesRepository @Inject constructor(
    private val dao: RecipeDetailsDao
) {

    // -------------------- INSERT --------------------
    suspend fun insertRecipe(recipe: RecipeEntity) =
        dao.insertRecipe(recipe)

    suspend fun insertIngredients(ingredients: List<IngredientEntity>) =
        dao.insertIngredients(ingredients)

    suspend fun insertSteps(steps: List<InstructionStepEntity>) =
        dao.insertSteps(steps)

    suspend fun insertEquipment(equipment: List<EquipmentEntity>) =
        dao.insertEquipment(equipment)

    suspend fun insertRecipeWithDetails(details: RecipeWithDetails) =
        dao.insertRecipeWithDetails(details)

    // -------------------- SELECT --------------------
    suspend fun getRecipeWithDetails(recipeId: Int): RecipeWithDetails? =
        dao.getRecipeWithDetails(recipeId)

    suspend fun getAllRecipesWithDetails(): List<RecipeWithDetails> =
        dao.getAllRecipesWithDetails()

    // -------------------- DELETE --------------------
    suspend fun deleteRecipeWithDetails(recipeId: Int) =
        dao.deleteRecipeWithDetails(recipeId)

    suspend fun deleteRecipe(recipeId: Int) =
        dao.deleteRecipe(recipeId)
}
