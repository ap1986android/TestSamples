package com.example.sampleapplication.model

data class GameTask(
    val gameId: Int,
    val homeTeam: String,
    val awayTeam: String,
    val utcTimeStamp: String,
    val isActive: Boolean
)