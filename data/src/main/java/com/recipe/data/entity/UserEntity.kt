package com.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.net.IDN

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id : String,
    val name: String,
    val mobileNo : String
)
