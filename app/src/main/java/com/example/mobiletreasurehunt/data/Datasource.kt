/*
* Assignment 7: Mobile Treasure Hunt
* Datasource.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*
* Resource:
* https://www.dhiwise.com/post/kotlin-gson-for-effective-json-handling
* Description: Used to understand how the JSON file should be structured an dhow to parse through JSON array
* Date: 3/5/2026
* */


package com.example.mobiletreasurehunt.data

import android.content.Context
import com.example.mobiletreasurehunt.R
import com.example.mobiletreasurehunt.model.Clue
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Datasource {
    fun load(context: Context): List<Clue> {
        val inputStream = context.resources.openRawResource(R.raw.clues)
        val json = inputStream.bufferedReader().use { it.readText() }

        val type = object : TypeToken<List<Clue>>() {}.type
        return Gson().fromJson(json, type)
    }
}