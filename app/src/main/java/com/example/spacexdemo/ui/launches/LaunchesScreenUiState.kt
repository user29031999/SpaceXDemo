package com.example.spacexdemo.ui.launches

import com.example.spacexdemo.model.Launch

data class LaunchesScreenUiState(
    val launches: List<Launch> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
