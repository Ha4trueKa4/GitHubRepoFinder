package com.example.githubrepofinder.ui

import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubrepofinder.data.GitHubApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.http.Query

class GitHubRepoFinderViewModel : ViewModel() {
    private val apiService = GitHubApiService.create()
    private val _repos = MutableStateFlow<List<Repository>>(emptyList())
    val repos : StateFlow<List<Repository>> = _repos

    private val _isLoading = MutableStateFlow(false)
    val isLoading : StateFlow<Boolean> = _isLoading

    fun search(query: String) {
        if (query.isBlank()) {
            _repos.value = emptyList()
            return
        }
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = apiService.searchRepositories(query)
                _repos.value = response.items
            } catch (e : Exception) {
                _repos.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
}