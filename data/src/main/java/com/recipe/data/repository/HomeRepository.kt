package com.recipe.data.repository

import com.recipe.data.api.ApiServices
import javax.inject.Inject

class HomeRepository @Inject constructor(
    private val apiServices: ApiServices
) {
    suspend fun getUsers() = apiServices.getUsers()
}