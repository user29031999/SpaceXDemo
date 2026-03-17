package com.example.spacexdemo.data.remote

import com.example.spacexdemo.data.remote.dto.ResponseDto
import com.example.spacexdemo.data.remote.dto.ResponseDtoItem
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("launches")
    suspend fun fetchLaunches(): ResponseDto

    @GET("launches/{id}")
    suspend fun fetchLaunchById(@Path("id") launchId: String): ResponseDtoItem
}