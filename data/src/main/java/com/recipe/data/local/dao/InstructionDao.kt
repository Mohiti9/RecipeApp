package com.recipe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.recipe.data.entity.InstructionStepEntity

@Dao
interface InstructionDao {

    // Insert all steps for a recipe
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSteps(steps: List<InstructionStepEntity>)

    // Get ordered steps for a recipe
    @Query("SELECT * FROM instruction_steps WHERE recipeId = :recipeId ORDER BY stepNumber ASC")
    suspend fun getStepsForRecipe(recipeId: Int): List<InstructionStepEntity>

    // Search step text (optional)
    @Query("SELECT * FROM instruction_steps WHERE step LIKE '%' || :query || '%'")
    suspend fun searchSteps(query: String): List<InstructionStepEntity>

    // Delete steps for a given recipe
    @Query("DELETE FROM instruction_steps WHERE recipeId = :recipeId")
    suspend fun clearStepsForRecipe(recipeId: Int)

    // Delete all steps
    @Query("DELETE FROM instruction_steps")
    suspend fun clearAllSteps()
}