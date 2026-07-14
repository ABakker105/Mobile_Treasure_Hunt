/*
* Assignment 7: Mobile Treasure Hunt
* GameViewModel.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*
* Referenced: https://www.slingacademy.com/article/how-to-format-time-with-hours-minutes-and-seconds-in-kotlin/
* Description: I used this to understand how to format the time.
* Date: 3/9/2026
*/
package com.example.mobiletreasurehunt.ui

import androidx.lifecycle.ViewModel
import com.example.mobiletreasurehunt.model.Clue
import kotlinx.coroutines.flow.MutableStateFlow
import android.content.Context
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.mobiletreasurehunt.data.Datasource
import com.example.mobiletreasurehunt.data.GameUiState
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

class GameViewModel : ViewModel() {
    // Holds Ui state for the app
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    // Loads clues from JSON into the state
    fun loadClues(context: Context) {
        val clues = Datasource().load(context)
        _uiState.update {currState ->
            currState.copy(
                clues = clues
            )
        }
    }
    // Returns current clue
    fun currClue(): Clue? {
        val state = _uiState.value
        val idx = state.currClueIdx
        val size = state.clues.size

        if (idx < 0) {
            return null
        }

        if (idx >= size) {
            return null
        }

        return state.clues[idx]
    }

    // Checks if the user is on the final clue
    fun isOnFinalClue(): Boolean {
        val state = _uiState.value
        val size = state.clues.size
        val idx = state.currClueIdx

        if (size == 0) {
            return false
        }

        val lastIdx = size - 1
        return idx == lastIdx
    }

    // Moves to next clue
    fun NextClue() {
        _uiState.update { currentState ->
            val nextIdx = currentState.currClueIdx + 1
            val size = currentState.clues.size

            currentState.copy(
                currClueIdx = nextIdx,
                treasureHuntComplete = nextIdx >= size,
                showHint = false
            )
        }
    }

    // Show the hint
    fun showHint() {
        _uiState.update { currentState ->
            currentState.copy(
                showHint = true
            )
        }
    }

    // Updates location permissions
    fun setLocaPerm(granted: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(
                hasLocationPerm = granted
            )
        }
    }

    // Checks if the user is close enough to the clue location
    fun checkLocationForClue(userLat: Double, userLon: Double, onClueSolved: () -> Unit) {
        val state = _uiState.value
        val clue = currClue()

        if (clue == null) {
            return
        }

        val clueLatitude = clue.latitude
        val clueLongitude = clue.longitude

        // Calculates distance using Haversine formula
        val distanceInKm = LocationUtils.calculateDistance(userLat, userLon, clueLatitude, clueLongitude)

        // Converts distance from km to m
        val distanceInMeters = distanceInKm * 1000.0

        val limit = 50.0

        if (distanceInMeters <= limit) {
            setTimerRunning(false)
            onClueSolved()
        } else {
            showIncorrectLocPopup()
        }
    }

    // Makes incorrect location popup appear
    fun showIncorrectLocPopup() {
        _uiState.update { current ->
            current.copy(incorrectLoc = true)
        }
    }

    // Hides incorrect location popup
    fun hideIncorrectLocPopup() {
        _uiState.update { current ->
            current.copy(incorrectLoc = false)
        }
    }

    // Sets the timer
    fun setTimerRunning(running: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(
                timerRunning = running
            )
        }
    }

    // Updates the elapsed time
    fun UpdateElapsedTime(millis: Long) {
        _uiState.update { currentState ->
            currentState.copy(
                elapsedMillis = millis
            )
        }
    }

    // Starts the timer
    fun startTimer() {
        setTimerRunning(true)

        viewModelScope.launch {
            val startTime = System.currentTimeMillis()

            while (_uiState.value.timerRunning) {
                val elapsed = System.currentTimeMillis() - startTime
                UpdateElapsedTime(elapsed)

                delay(1000)
            }
        }
    }

    // Stops the timer
    fun stopTimer() {
        setTimerRunning(false)
    }

    // Formats the time in M:SS
    fun formatTime(elapsedMillis: Long): String {
        val totalSeconds = elapsedMillis / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60

        return String.format("%d:%02d", minutes, seconds)
    }
}