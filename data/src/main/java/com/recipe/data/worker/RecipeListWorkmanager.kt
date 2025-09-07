package com.recipe.data.worker


import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.recipe.data.di.WorkerEntryPoint
import com.recipe.data.repository.LocalDbRecipesRepository
import com.recipe.data.mapper.toEntity
import com.recipe.data.repository.RecipeListRepository
import com.recipe.data.utils.API_KEY
import com.recipe.data.utils.NetworkStatus
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import dagger.hilt.EntryPoints
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@HiltWorker
class FetchRecipesWorker @AssistedInject constructor(
    appContext: Context,
    workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {

        val entryPoint = EntryPoints.get(applicationContext, WorkerEntryPoint::class.java)
        val apiRepository = entryPoint.apiRepository()
        val localDbRepository = entryPoint.localDbRepository()
        Log.d("fetchRecipes", "doWork: ")
        return@withContext try {
            // Step 1: Call API
            // Step 2: Save to local DB
            val response = apiRepository.fetchRandomRecipes(apiKey = API_KEY)
            println("Not getting")
            response?.data?.recipes?.let { println("Listsize : ${it.size}" )}
            when (response) {
                is NetworkStatus.Success -> {
                    val recipes = response.data?.recipes
                    recipes?.let {
                        it.forEach { recipe ->
                            localDbRepository.insertRecipe(recipe.toEntity())

                            val ingredientEntities = recipe.extendedIngredients.map { ingredient ->
                                ingredient.toEntity(recipe.id ?: 0)  // ensure recipe.id is not null
                            }
                            localDbRepository.insertIngredients(ingredientEntities)

                            val equipmentEntities = recipe.analyzedInstructions
                                .flatMap { it.steps }
                                .flatMap { step -> step.equipment }
                                .mapNotNull { recipe.id?.let { it1 -> it.toEntity(it1) } }

                            localDbRepository.insertEquipment(equipmentEntities)

                        }
                    }
                    // update UI or store in DB
                }
                is NetworkStatus.Error -> {
                    println("Error: ${response.errorMessage}")
                }
                else -> {
                    println("Error: ${response.errorMessage}")
                }
            }


            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}

