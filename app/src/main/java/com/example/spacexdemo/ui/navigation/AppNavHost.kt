package com.example.spacexdemo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.spacexdemo.data.remote.repository.LaunchesRepository
import com.example.spacexdemo.ui.launches.LaunchDetailsScreen
import com.example.spacexdemo.ui.launches.LaunchDetailsViewModel
import com.example.spacexdemo.ui.launches.LaunchesScreen
import com.example.spacexdemo.ui.launches.LaunchesViewModel

@Composable
fun AppHavHost(navHostController: NavHostController, launchesRepository: LaunchesRepository) {
    NavHost(navHostController, LaunchesScreenRoute) {
        composable<LaunchesScreenRoute> {
            val launchesViewModel = LaunchesViewModel(launchesRepository)
            LaunchesScreen(launchesViewModel, onLaunchClick = { launch ->
                navHostController.navigate(LaunchDetailsRoute(launch.id))
            })
        }
        composable<LaunchDetailsRoute> { backStack ->
            val launch = backStack.toRoute<LaunchDetailsRoute>().launchId
            val launchDetailsViewModel = LaunchDetailsViewModel(launch, launchesRepository)
            LaunchDetailsScreen(launchDetailsViewModel)
        }
    }
}