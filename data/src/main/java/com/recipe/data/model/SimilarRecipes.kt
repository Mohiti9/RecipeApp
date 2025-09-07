package com.recipe.data.model

import com.google.gson.annotations.SerializedName


data class SimilarRecipes (

  @SerializedName("id"             ) var id             : Int?    = null,
  @SerializedName("image"          ) var image          : String? = null,
  @SerializedName("imageType"      ) var imageType      : String? = null,
  @SerializedName("title"          ) var title          : String? = null,
  @SerializedName("readyInMinutes" ) var readyInMinutes : Int?    = null,
  @SerializedName("servings"       ) var servings       : Int?    = null,
  @SerializedName("sourceUrl"      ) var sourceUrl      : String? = null

)