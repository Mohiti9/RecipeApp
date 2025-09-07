package com.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "us")
data class UsEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val amount: Double? = null,
    val unitShort: String? = null,
    val unitLong: String? = null
)
