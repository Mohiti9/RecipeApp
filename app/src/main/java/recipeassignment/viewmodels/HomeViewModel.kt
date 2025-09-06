package recipeassignment.viewmodels

import androidx.lifecycle.ViewModel
import com.recipe.data.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
 private val repository: HomeRepository
): ViewModel() {
}