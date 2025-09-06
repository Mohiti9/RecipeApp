package com.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "instruction_steps")
data class InstructionStepEntity(
    @PrimaryKey(autoGenerate = true)
    val stepId: Int = 0,  // Local PK
    val recipeId: Int,    // FK -> Recipe.id
    val stepNumber: Int,
    val step: String
)