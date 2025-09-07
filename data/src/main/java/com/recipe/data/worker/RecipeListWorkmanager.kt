package com.recipe.data.worker


import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.recipe.data.repository.LocalDbRecipesRepository
import com.recipe.data.mapper.toEntity
import com.recipe.data.repository.RecipeListRepository
import com.recipe.data.utils.API_KEY
import com.recipe.data.utils.NetworkStatus
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@HiltWorker
class FetchRecipesWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val apiRepository: RecipeListRepository,
    private val localDbRepository: LocalDbRecipesRepository
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        return@withContext try {
            // Step 1: Call API
            // Step 2: Save to local DB
            when (val response = apiRepository.fetchRandomRecipes(apiKey = API_KEY)) {
                is NetworkStatus.Success -> {
                    val recipes = response.data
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

