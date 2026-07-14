/*
* Assignment 7: Mobile Treasure Hunt
* MainActivity.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*/
package com.example.mobiletreasurehunt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.material3.Surface
import com.example.mobiletreasurehunt.ui.theme.MobileTreasureHuntTheme
import com.example.mobiletreasurehunt.ui.AppNavigation
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        setContent {
            MobileTreasureHuntTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    AppNavigation(fusedLocationClient)
                }
            }
        }
    }
}