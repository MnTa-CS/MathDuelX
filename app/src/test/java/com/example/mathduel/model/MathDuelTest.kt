package com.example.mathduel.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// Automatic checks that the game logic works (they run on the computer, no phone needed)
class MathDuelTest {

    // TEST 1: every hand-written question has the right answer
    @Test
    fun everyQuestionInTheBankIsCorrect() {
        for (q in QuestionBank.allQuestions()) {

            // Split "347 + 128" into "347", "+" and "128"
            val (left, op, right) = q.text.split(" ")
            val a = left.toInt()
            val b = right.toInt()

            // Work out the real answer for this operator
            val expected = when (op) {
                "+" -> a + b
                "−" -> a - b
                "×" -> a * b
                "÷" -> {
                    // Division must have no remainder
                    assertEquals("${q.text} has a remainder", 0, a % b)
                    a / b
                }
                else -> error("Unknown operator in ${q.text}")
            }

            // The stored answer must match, and the numbers must stay in range
            assertEquals(q.text, expected, q.answer)
            assertTrue(q.text, a in 1..999 && b in 1..999)
            assertTrue(q.text, q.answer in 21..999)
        }
    }

    // TEST 2: each question gets 4 different choices, and one of them is correct
    @Test
    fun choicesAreFourDifferentNumbersIncludingTheAnswer() {

        // Shuffling is random, so repeat the check 50 times
        repeat(50) {
            for (q in QuestionBank.prepareGame()) {
                assertEquals(4, q.choices.size)

                // A set removes duplicates, so its size must still be 4
                assertEquals(4, q.choices.toSet().size)

                assertTrue(q.answer in q.choices)
                assertTrue(q.choices.all { it >= 1 })
            }
        }
    }

    // TEST 3: both players see the same questions
    @Test
    fun bothPlayersGetTheSameQuestions() {
        val questions = QuestionBank.prepareGame()
        val player1 = Player(questions)
        val player2 = Player(questions)

        repeat(20) {
            assertEquals(player1.current(), player2.current())

            // Player 1 answers correctly, Player 2 answers wrongly (-1 is never a choice)
            player1.answer(player1.current().answer)
            player2.answer(-1)
        }
    }

    // TEST 4: a wrong answer gives no point, and 10 correct answers win
    @Test
    fun wrongAnswerGivesNoPointAndTenRightAnswersWin() {
        val player = Player(QuestionBank.prepareGame())

        player.answer(-1)
        assertEquals(0, player.score)

        // 9 correct answers: not enough yet
        repeat(9) { player.answer(player.current().answer) }
        assertFalse(player.hasWon())

        // The 10th correct answer wins
        player.answer(player.current().answer)
        assertTrue(player.hasWon())
    }
}
