/*
* Assignment 7: Mobile Treasure Hunt
* ClueScreen.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*/
package com.example.mobiletreasurehunt.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority

@Composable
fun ClueScreen(
    fusedLocationClient: FusedLocationProviderClient,
    gameViewModel: GameViewModel = viewModel(),
    onClueSolved: () -> Unit,
    onQuit: () -> Unit
) {
    val uiState by gameViewModel.uiState.collectAsState()
    val clue = uiState.currentClue
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        gameViewModel.loadClues(context)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFADD8E6))
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Clue Page",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Time: ${gameViewModel.formatTime(uiState.elapsedMillis)}",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        var clueText = "No clue loaded"
        if (clue != null) {
            clueText = clue.clueText
        }

        Text(
            text = clueText
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { gameViewModel.showHint() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Show Hint", fontSize = 18.sp)
        }

        if (uiState.showHint && clue != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = clue.hint,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    null
                ).addOnSuccessListener { location ->
                    if (location != null) {
                        gameViewModel.checkLocationForClue(
                            userLat = location.latitude,
                            userLon = location.longitude,
                            onClueSolved = onClueSolved
                        )
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Found it!", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onQuit,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Quit", fontSize = 18.sp)
        }

        PopupBox(
            popupWidth = 250f,
            popupHeight = 150f,
            showPopup = uiState.incorrectLoc,
            onClickOutside = { gameViewModel.hideIncorrectLocPopup() }
        ) {
            Text("You are NOT at the correct location!")
        }
    }
}