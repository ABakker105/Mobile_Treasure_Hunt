/*
* Assignment 7: Mobile Treasure Hunt
* StartScreen.kt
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
import com.example.mobiletreasurehunt.data.RulesDatasource
import com.example.mobiletreasurehunt.model.Rule
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height

@Composable
fun StartScreen(
    gameViewModel: GameViewModel = viewModel(),
    onStart: () -> Unit
) {
    val uiState by gameViewModel.uiState.collectAsState()

    val rules = RulesDatasource().loadRules()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFADD8E6))
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Treasure Hunt",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.height(16.dp))

        RuleList(
            ruleList = rules,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        )
        Button(
            onClick = {
                gameViewModel.startTimer()
                onStart() },
            modifier = Modifier
                .padding(top = 8.dp)
                .align(Alignment.Start)
        ) {
            Text("Start", fontSize = 20.sp)
        }
    }
}

@Composable
fun RuleList(ruleList: List<Rule>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(ruleList) { rule ->
            RuleCard(
                rule = rule,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun RuleCard(rule: Rule, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Text(
                text = rule.rule,
                modifier = Modifier.padding(10.dp),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}