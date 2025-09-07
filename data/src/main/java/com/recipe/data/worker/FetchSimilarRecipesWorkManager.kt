import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.recipe.data.repository.LocalDbRecipesRepository
import com.recipe.data.repository.SimilarRecipesListRepository
import com.recipe.data.utils.NetworkStatus
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@HiltWorker
class FetchSimilarRecipesWorkManager @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val apiRepository: SimilarRecipesListRepository,
    private val localDbRepository: LocalDbRecipesRepository
) : CoroutineWorker(appContext, workerParams) {

    companion object {
        const val KEY_RECIPE_ID = "recipe_id"
    }

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val recipeId = inputData.getInt(KEY_RECIPE_ID, -1)
        if (recipeId == -1) return@withContext Result.failure()

        return@withContext try {
            val response = apiRepository.fetchSimilarRecipes(
                recipeId = recipeId,
                apiKey = "your_api_key_here"
            )

            when (response) {
                is NetworkStatus.Success -> {
                    response.data?.let {
                        // Save to local DB
//                        localDbRepository.insert(it)
                    }
                }
                is NetworkStatus.Error -> {
                    println("Error: ${response.errorMessage}")
                }
                else -> {
                    println("Unknown Error")
                }
            }

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}
