package com.example.spacexdemo.ui.launches

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spacexdemo.data.remote.repository.LaunchesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LaunchDetailsViewModel(launchId: String, val launchesRepository: LaunchesRepository) :
    ViewModel() {
    private val _launchDetailsState: MutableStateFlow<LaunchDetailsUiState> =
        MutableStateFlow(LaunchDetailsUiState(launchId))
    val launchDetailsState = _launchDetailsState.asStateFlow()

    init {
        fetchLaunchById()
    }

    fun fetchLaunchById() {
        viewModelScope.launch {
            _launchDetailsState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }
            try {
                val launch = launchesRepository.fetchLaunchById(launchDetailsState.value.launchId)
                _launchDetailsState.update {
                    it.copy(
                        launch = launch,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _launchDetailsState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }
}