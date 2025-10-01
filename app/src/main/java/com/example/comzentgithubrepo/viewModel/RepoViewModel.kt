package com.example.comzentgithubrepo.viewModel

import android.content.Context
import androidx.lifecycle.*
import com.example.comzentgithubrepo.database.SLDatabase
import com.example.comzentgithubrepo.model.Repository
import com.example.comzentgithubrepo.repositories.RepoRepository
import com.example.comzentgithubrepo.util.UiState
import kotlinx.coroutines.launch

class RepoViewModel(private val repoRepository: RepoRepository) : ViewModel() {

    private val _uiState = MutableLiveData<UiState<List<Repository>>>()
    val uiState: LiveData<UiState<List<Repository>>> = _uiState

    private val currentQuery = MutableLiveData<String>()

    // This LiveData will emit cached lists directly from Room DB
    val cachedResults: LiveData<List<Repository>> = currentQuery.switchMap { query ->
        repoRepository.getCached(query)
    }

    fun search(query: String) {
        currentQuery.value = query
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = repoRepository.searchAndCache(query)
            if (result.isSuccess) {
                _uiState.value = UiState.Success(result.getOrNull() ?: emptyList())
            } else {
                _uiState.value = UiState.Error(result.exceptionOrNull()?.message ?: "Something went wrong")
            }
        }
    }
}

class RepoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repoRepository = SLDatabase.provideRepository(context)
        @Suppress("UNCHECKED_CAST")
        return RepoViewModel(repoRepository) as T
    }
}
