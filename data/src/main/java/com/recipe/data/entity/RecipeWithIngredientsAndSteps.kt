package com.recipe.data.entity

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class RecipeWithDetails(
    @Embedded val recipe: RecipeEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "recipeId",
    )
    val ingredients: List<IngredientEntity> = emptyList(),

    @Relation(
        parentColumn = "id",
        entityColumn = "recipeId"
    )
    val equipment: List<EquipmentEntity> = emptyList()
)
