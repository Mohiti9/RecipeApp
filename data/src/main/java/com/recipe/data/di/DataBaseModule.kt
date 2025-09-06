package com.recipe.data.di

import android.content.Context
import androidx.room.Room
import com.recipe.data.local.AppDataBase
import com.recipe.data.local.dao.IngredientDao
import com.recipe.data.local.dao.InstructionDao
import com.recipe.data.local.dao.RecipeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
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
    fun providesRecipeDao(dataBase: AppDataBase): RecipeDao {
        return dataBase.recipeDao()
    }

    @Provides
    @Singleton
    fun providesIngredientDao(dataBase: AppDataBase): IngredientDao {
        return dataBase.ingredientDao()
    }

    @Provides
    @Singleton
    fun providesInstructionsDao(dataBase: AppDataBase): InstructionDao {
        return dataBase.instructionDao()
    }


}