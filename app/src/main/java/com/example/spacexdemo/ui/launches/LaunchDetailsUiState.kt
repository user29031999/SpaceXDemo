package com.example.spacexdemo.ui.launches

import com.example.spacexdemo.model.Launch

data class LaunchDetailsUiState(
    val launchId: String,
    val launch: Launch? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
