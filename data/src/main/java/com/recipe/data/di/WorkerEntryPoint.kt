package com.recipe.data.di

import com.recipe.data.repository.LocalDbRecipesRepository
import com.recipe.data.repository.RecipeListRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface WorkerEntryPoint {
    fun apiRepository(): RecipeListRepository
    fun localDbRepository(): LocalDbRecipesRepository
}