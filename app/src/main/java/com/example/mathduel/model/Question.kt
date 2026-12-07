package com.example.mathduel.model

// One math question.
// Example: text = "864 ÷ 8", answer = 108, choices = [108, 98, 110, 107]
data class Question(

    // The question shown on screen
    val text: String,

    // The correct number
    val answer: Int,

    // The 4 numbers on the buttons (empty until prepareGame() fills them in)
    val choices: List<Int> = emptyList()
)
