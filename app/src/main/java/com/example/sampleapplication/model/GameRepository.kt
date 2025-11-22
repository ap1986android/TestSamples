package com.example.sampleapplication.model

import java.time.Instant

class GameRepository {
    private val defaultGames = listOf(
        GameTask(1, "Game A", "Default Game A","2025-01-01T12:00:00Z",true),
        GameTask(2, "Game B","Default Game B", "2025-01-02T16:00:00Z",true)
    )
    suspend fun fetchUpcomingGames(): Result<List<GameTask>> = try {

        val games = RetrofitClient.api.getUpcomingGames()

        val sorted = games.sortedBy {
            Instant.parse(it.utcTimeStamp)
        }

        Result.success(sorted)

    } catch (e: Exception) {
        Result.failure(e)
//        val sorted = defaultGames.sortedBy {
//            Instant.parse(it.utcTimeStamp)
//        }
//        Result.success(sorted)

    }

}

