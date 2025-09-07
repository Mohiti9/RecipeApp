package com.recipe.data.model
import com.google.gson.annotations.SerializedName


data class RecipesListResponse (

  @SerializedName("recipes" ) var recipes : ArrayList<Recipes> = arrayListOf()

)