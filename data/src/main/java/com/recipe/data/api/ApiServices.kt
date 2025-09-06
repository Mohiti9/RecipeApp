package com.recipe.data.api

import com.recipe.data.entity.UserEntity
import com.recipe.data.utils.BASE_URL
import retrofit2.http.GET

interface ApiServices {
    @GET(BASE_URL+"users")
    suspend fun getUsers(): List<UserEntity>
}