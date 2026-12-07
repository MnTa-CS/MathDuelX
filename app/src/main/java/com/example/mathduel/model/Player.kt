package com.example.mathduel.model

// The first player to reach this many correct answers wins
const val WIN_SCORE = 10

// Keeps track of ONE player: their score and which question they are on.
// Both players receive the same question list, so they see the same questions.
class Player(private val questions: List<Question>) {

    // Number of correct answers so far
    var score = 0

    // Position in the question list (private: only Player can change it)
    private var index = 0

    // The question this player is looking at right now.
    // "% size" wraps back to the start if the list ever runs out.
    fun current(): Question {
        return questions[index % questions.size]
    }

    // Checks the number the player tapped, then moves to the next question
    fun answer(choice: Int) {
        if (choice == current().answer) {
            score++
        }

        // Right or wrong, go to the next question (a wrong answer gives no point)
        index++
    }

    // True once the player has 10 points
    fun hasWon(): Boolean {
        return score >= WIN_SCORE
    }
}
