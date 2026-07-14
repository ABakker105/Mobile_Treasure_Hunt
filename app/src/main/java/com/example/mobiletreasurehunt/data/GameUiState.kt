/*
* Assignment 7: Mobile Treasure Hunt
* GameUiState.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*
* Referenced:
* https://kotlinandroid.org/kotlin/array/kotlin-array-get-or-null/
* Description: Referenced for the safe list-access example using getOrNull() when retrieving the current clue
* Date: 3/9/2026
* */
package com.example.mobiletreasurehunt.data

import com.example.mobiletreasurehunt.model.Clue

data class GameUiState(
    val clues: List<Clue> = listOf(),
    val currClueIdx: Int = 0,
    val elapsedMillis: Long = 0L,
    val timerRunning: Boolean = false,
    val hasLocationPerm: Boolean = false,
    val showHint: Boolean = false,
    val treasureHuntComplete: Boolean = false,
    val incorrectLoc: Boolean = false
) {
    val currentClue: Clue?
        get() = clues.getOrNull(currClueIdx)
}
