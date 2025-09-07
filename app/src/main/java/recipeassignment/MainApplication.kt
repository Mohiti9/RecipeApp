package recipeassignment

import android.app.Application
import android.content.Context
import com.recipe.data.worker.FetchRecipesWorker
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        scheduleRecipeListWork(applicationContext)
    }
}

private fun scheduleRecipeListWork(context: Context) {
    val constraints = androidx.work.Constraints.Builder()
        .setRequiredNetworkType(androidx.work.NetworkType.CONNECTED)
        .build()

    val recipeListWorkRequest = androidx.work.OneTimeWorkRequestBuilder<FetchRecipesWorker>()
        .setConstraints(constraints)
        .build()

    androidx.work.WorkManager.getInstance(context).enqueueUniqueWork(
        FetchRecipesWorker::class.java.name,
        androidx.work.ExistingWorkPolicy.KEEP,
        recipeListWorkRequest
    )

    println("${FetchRecipesWorker::class.java.name} work request enqueued.")
}