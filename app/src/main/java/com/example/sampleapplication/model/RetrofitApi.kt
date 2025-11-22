package com.example.sampleapplication.model

import retrofit2.http.GET

interface ApiService {

    @GET("UpcomingGames")
    suspend fun getUpcomingGames(): List<GameTask>


}