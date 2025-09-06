package com.recipe.data.di

import android.content.Context
import androidx.room.Room
import com.recipe.data.local.AppDataBase
import com.recipe.data.local.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(Singleton::class)
object DataBaseModule {

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context): AppDataBase {
        return Room.databaseBuilder(
            context,
            AppDataBase::class.java,
            "AppDatabase"
        ).build()
    }

    @Provides
    @Singleton
    fun providesUserDao(dataBase: AppDataBase): UserDao {
        return dataBase.userDao()
    }

}