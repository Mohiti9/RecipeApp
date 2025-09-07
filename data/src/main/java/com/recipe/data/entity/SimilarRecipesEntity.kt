package com.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "similar_recipes")
data class SimilarRecipesEntity(

    @PrimaryKey
    val id: Int,   // API already provides unique id

    val image: String? = null,
    val imageType: String? = null,
    val title: String? = null,
    val readyInMinutes: Int? = null,
    val servings: Int? = null,
    val sourceUrl: String? = null
)
