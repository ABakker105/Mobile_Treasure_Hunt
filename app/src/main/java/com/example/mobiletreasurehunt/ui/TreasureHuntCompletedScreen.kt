/*
* Assignment 7: Mobile Treasure Hunt
* TreasureHuntCompletedScreen.kt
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
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.ui.text.style.TextAlign

@Composable
fun TreasureCompleteScreen(
    gameViewModel: GameViewModel = viewModel(),
    onHome: () -> Unit
) {
    val uiState by gameViewModel.uiState.collectAsState()
    val finalClue = uiState.currentClue

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFADD8E6))
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Treasure Hunt Completed!",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Total Time: ${gameViewModel.formatTime(uiState.elapsedMillis)}",
            style = MaterialTheme.typography.headlineSmall
        )

        var infoText = "No information about the location is available."

        if (finalClue != null) {
            infoText = finalClue.info
        }

        Text(
            text = infoText,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onHome,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Home", fontSize = 18.sp)
        }
    }
}