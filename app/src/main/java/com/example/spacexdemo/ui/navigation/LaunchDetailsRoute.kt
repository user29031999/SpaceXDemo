package com.example.spacexdemo.ui.navigation

import com.example.spacexdemo.model.Launch
import kotlinx.serialization.Serializable

@Serializable
data class LaunchDetailsRoute(
    val launchId: String
)
