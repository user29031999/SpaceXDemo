package com.example.spacexdemo.data.remote.repository

import com.example.spacexdemo.data.remote.RetrofitClient
import com.example.spacexdemo.data.remote.dto.ResponseDto
import com.example.spacexdemo.model.Launch
import com.example.spacexdemo.model.toLaunch

class LaunchesRepository {
    suspend fun fetchRepository(): List<Launch> {
        return RetrofitClient.api.fetchLaunches().map {
            it.toLaunch()
        }
    }

    suspend fun fetchLaunchById(launchId: String): Launch {
        return RetrofitClient.api.fetchLaunchById(launchId).toLaunch()
    }
}