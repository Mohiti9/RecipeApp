package com.recipe.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "equipment")
data class EquipmentEntity(

    @PrimaryKey(autoGenerate = true)
    var id: Int? = null,

    @ColumnInfo(name = "recipeId")
    val recipeId: Int,

    var name: String? = null,

    var localizedName: String? = null,

    var image: String? = null
)
