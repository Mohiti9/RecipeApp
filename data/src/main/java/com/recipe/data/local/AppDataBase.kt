package com.recipe.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.recipe.data.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1, exportSchema = false)
abstract class AppDataBase : RoomDatabase() {

    abstract fun userDao(): UserDao
}