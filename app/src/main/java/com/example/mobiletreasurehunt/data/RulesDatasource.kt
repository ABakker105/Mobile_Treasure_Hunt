/*
* Assignment 7: Mobile Treasure Hunt
* RulesDatasource.kt
* Name: Allessandra Bakker
* Email: bakkera@oregonstate.edu
* CS 492
* Oregon State University
*/
package com.example.mobiletreasurehunt.data

import com.example.mobiletreasurehunt.model.Rule

class RulesDatasource {
    fun loadRules(): List<Rule> {
        return listOf<Rule>(
            Rule("1. Read each clue carefully to determine the real-world location it describes."),
            Rule("2. Travel to the location you think matches the clue."),
            Rule("3. If you need help, use the Hint button for additional information."),
            Rule("4. When you arrive at the location, press the \"Found It!\" button."),
            Rule("5. The app will verify if you're at the correct location using GPS (accurate within ~5 meters)."),
            Rule("6. Your time starts when you press Start and continues until you complete all clues."),
            Rule("7. Try to complete the treasure hunt as quickly as possible!"),
            Rule("8. You can quit at any time using the Quit button.")
        )
    }
}