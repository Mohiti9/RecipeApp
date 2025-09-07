package com.recipe.data.mapper

import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.model.Equipment

fun Equipment.toEntity(recipeId : Int): EquipmentEntity {
    return EquipmentEntity(
        id = null, // let Room auto-generate the PK
        name = this.name,
        localizedName = this.localizedName,
        image = this.image,
        recipeId = recipeId
    )
}
