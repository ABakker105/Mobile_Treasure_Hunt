/*
* Assignment 7: Mobile Treasure Hunt
* Clue.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
* */

package com.example.mobiletreasurehunt.model

data class Clue(
    val id: Int,
    val clueText: String,
    val hint: String,
    val info: String,
    val longitude: Double,
    val latitude: Double
)
