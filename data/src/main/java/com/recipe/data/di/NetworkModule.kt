package com.recipe.data.di

import com.recipe.data.api.ApiServices
import com.recipe.data.local.dao.RecipeDao
import com.recipe.data.local.dao.RecipeDetailsDao
import com.recipe.data.repository.LocalDbRecipesRepository
import com.recipe.data.repository.RecipeListRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import okio.Timeout
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val REQUEST_TIMEOUT = 30L
    private const val BASE_URL = "https://www.google.com/"

    @Provides
    @Singleton
    fun providesLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun providesOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(REQUEST_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(REQUEST_TIMEOUT, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun providesRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // <-- Add this
            .build()
    }

    @Provides
    @Singleton
    fun provideApiServices(
        retrofit: Retrofit
    ): ApiServices {
        return retrofit.create(ApiServices::class.java)
    }

    @Provides
    @Singleton
    fun provideRecipeListRepository(
        apiService: ApiServices
    ): RecipeListRepository {
        return RecipeListRepository(apiService)
    }

    @Provides
    @Singleton
    fun provideLocalDbRepository(
        recipeDao: RecipeDao , recipeDetailsDao: RecipeDetailsDao
    ): LocalDbRecipesRepository {
        return LocalDbRecipesRepository(recipeDao , recipeDetailsDao)
    }

}