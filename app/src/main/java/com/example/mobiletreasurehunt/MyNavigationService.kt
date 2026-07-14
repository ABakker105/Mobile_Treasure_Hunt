/*
* Assignment 7: Mobile Treasure Hunt
* MyNavigationService.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*
* Referenced: https://developer.android.com/develop/background-work/services
* Had to create this MyNavigationService to remove errors in AndroidManifest.xml
* Date: 3/7/2026
*/
package com.example.mobiletreasurehunt

import android.app.Service
import android.content.Intent
import android.os.IBinder

class MyNavigationService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}
