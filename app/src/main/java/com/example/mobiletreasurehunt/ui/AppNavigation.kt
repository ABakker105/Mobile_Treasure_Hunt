/*
* Assignment 7: Mobile Treasure Hunt
* AppNavigation.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*/
package com.example.mobiletreasurehunt.ui

import androidx.navigation.compose.NavHost
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavHostController
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.composable
import androidx.compose.foundation.layout.padding
import com.google.android.gms.location.FusedLocationProviderClient

enum class AppScreen {
    Start,
    Permission,
    Clue,
    ClueSolved,
    TreasureComplete
}

@Composable
fun AppNavigation(
    fusedLocationClient: FusedLocationProviderClient,
    gameViewModel: GameViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppScreen.Permission.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = AppScreen.Permission.name) {
                PermissionScreen(
                    gameViewModel = gameViewModel,
                    onPermissionGranted = {
                        navController.navigate(AppScreen.Start.name)
                    }
                )
            }
            composable(route = AppScreen.Start.name) {
                StartScreen(
                    gameViewModel = gameViewModel,
                    onStart = {
                        navController.navigate(AppScreen.Clue.name)
                    }
                )
            }
            composable(route = AppScreen.Clue.name) {
                ClueScreen(
                    fusedLocationClient = fusedLocationClient,
                    gameViewModel = gameViewModel,
                    onClueSolved = {
                        if (gameViewModel.isOnFinalClue()) {
                            gameViewModel.stopTimer()
                            navController.navigate(AppScreen.TreasureComplete.name)
                        } else {
                            navController.navigate(AppScreen.ClueSolved.name)
                        }
                    },
                    onQuit = {
                        navController.navigate(AppScreen.Start.name)
                    }
                )
            }
            composable(route = AppScreen.ClueSolved.name) {
                ClueSolvedScreen(
                    gameViewModel = gameViewModel,
                    onNextClue = {
                        navController.navigate(AppScreen.Clue.name)
                    }
                )
            }
            composable(route = AppScreen.TreasureComplete.name) {
                TreasureCompleteScreen(
                    gameViewModel = gameViewModel,
                    onHome = {
                        navController.navigate(AppScreen.Start.name)
                    }
                )
            }
        }
    }
}