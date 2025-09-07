package com.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val image: String?,
    val imageType: String?,
    val title: String,
    val readyInMinutes: Int?,
    val servings: Int?,
    val sourceUrl: String?,
    val vegetarian: Boolean?,
    val vegan: Boolean?,
    val glutenFree: Boolean?,
    val dairyFree: Boolean?,
    val veryHealthy: Boolean?,
    val cheap: Boolean?,
    val veryPopular: Boolean?,
    val sustainable: Boolean?,
    val lowFodmap: Boolean?,
    val weightWatcherSmartPoints: Int?,
    val gaps: String?,
    val preparationMinutes: Int?,
    val cookingMinutes: Int?,
    val aggregateLikes: Int?,
    val healthScore: Double?,
    val creditsText: String?,
    val license: String?,
    val sourceName: String?,
    val pricePerServing: Double?,
    val summary: String?,
    val instructions: String?,
    val spoonacularScore: Double?,
    val spoonacularSourceUrl: String?,
    val isFavorite: Boolean = false

)