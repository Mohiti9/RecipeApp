package com.recipe.data.mapper

import com.recipe.data.entity.RecipeEntity
import com.recipe.data.model.Recipes

fun Recipes.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = this.id ?: 0, // Room requires a non-null primary key
        image = this.image,
        imageType = this.imageType,
        title = this.title ?: "",
        readyInMinutes = this.readyInMinutes,
        servings = this.servings,
        sourceUrl = this.sourceUrl,
        vegetarian = this.vegetarian,
        vegan = this.vegan,
        glutenFree = this.glutenFree,
        dairyFree = this.dairyFree,
        veryHealthy = this.veryHealthy,
        cheap = this.cheap,
        veryPopular = this.veryPopular,
        sustainable = this.sustainable,
        lowFodmap = this.lowFodmap,
        weightWatcherSmartPoints = this.weightWatcherSmartPoints,
        gaps = this.gaps,
        preparationMinutes = this.preparationMinutes?.toIntOrNull(),
        cookingMinutes = this.cookingMinutes?.toIntOrNull(),
        aggregateLikes = this.aggregateLikes,
        healthScore = this.healthScore?.toDouble(),
        creditsText = this.creditsText,
        license = this.license,
        sourceName = this.sourceName,
        pricePerServing = this.pricePerServing,
        summary = this.summary,
        instructions = this.instructions,
        spoonacularScore = this.spoonacularScore,
        spoonacularSourceUrl = this.spoonacularSourceUrl
    )
}
