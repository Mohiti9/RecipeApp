package com.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.recipe.data.model.Metric
import com.recipe.data.model.Us


@Entity(tableName = "measures")
data class MeasureEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,   // Primary key for Room

    val us: Us? = Us(),
    val metric: Metric? = Metric()
)
