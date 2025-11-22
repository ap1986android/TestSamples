package com.example.sampleapplication.model

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
class GameViewModel(
    private val repo: GameRepository = GameRepository()
) : ViewModel() {

    private val _games = MutableLiveData<List<GameTask>?>()
    val games: LiveData<List<GameTask>?> = _games

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    fun loadGames() {
        viewModelScope.launch {
            val result = repo.fetchUpcomingGames()

            if (result.isSuccess) {
                _games.value = result.getOrNull()
            } else {
                _error.value = result.exceptionOrNull()?.message ?: "Error loading games"
            }
        }
    }
}

