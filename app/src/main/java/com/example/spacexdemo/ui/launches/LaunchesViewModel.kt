package com.example.spacexdemo.ui.launches

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spacexdemo.data.remote.repository.LaunchesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LaunchesViewModel(val launchesRepository: LaunchesRepository) : ViewModel() {
    private val _launchesState: MutableStateFlow<LaunchesScreenUiState> = MutableStateFlow(
        LaunchesScreenUiState()
    )
    val launchesState = _launchesState.asStateFlow()

    init {
        fetchLaunches()
    }

    fun fetchLaunches() {
        viewModelScope.launch {
            _launchesState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }
            try {
                val launches = launchesRepository.fetchRepository()
                _launchesState.update {
                    it.copy(
                        launches = launches,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _launchesState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }
}