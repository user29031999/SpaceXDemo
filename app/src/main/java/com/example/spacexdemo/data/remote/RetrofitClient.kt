package com.example.spacexdemo.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    val httpClient =
        OkHttpClient().newBuilder().addNetworkInterceptor(
            HttpLoggingInterceptor().setLevel(
                HttpLoggingInterceptor.Level.BODY
            )
        ).build()

    val api: ApiService =
        Retrofit.Builder().baseUrl("https://api.spacexdata.com/v4/").addConverterFactory(
            GsonConverterFactory.create()
        ).client(httpClient)
            .build().create(ApiService::class.java)
}