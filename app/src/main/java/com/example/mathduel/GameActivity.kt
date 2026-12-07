package com.example.mathduel

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mathduel.model.MatchHistoryDb
import com.example.mathduel.model.Player
import com.example.mathduel.model.Question
import com.example.mathduel.model.QuestionBank
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// GAME SCREEN (Controller): connects the buttons and text (View) to the players (Model).
class GameActivity : AppCompatActivity() {

    // ---------- MODEL (the game data) ----------

    // One shuffled question list with 4 choices each, shared by both players
    private val questions = QuestionBank.prepareGame()

    private val player1 = Player(questions)
    private val player2 = Player(questions)

    // When the game started (in milliseconds), used to time the match
    private val startTime = System.currentTimeMillis()

    // Remembered so the screen can be redrawn after a rotation
    private var gameOver = false
    private var resultMessage = ""

    // ---------- VIEW (widgets from activity_game.xml) ----------
    // "lateinit" = we fill these in onCreate() before using them

    private lateinit var bar1: ProgressBar
    private lateinit var bar2: ProgressBar
    private lateinit var resultText: TextView

    private lateinit var p1Question: TextView
    private lateinit var p2Question: TextView

    private lateinit var p1Buttons: List<Button>
    private lateinit var p2Buttons: List<Button>

    // ---------- SET UP THE SCREEN ----------

    // Runs when the screen is created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLayout()
    }

    // Runs when the device is rotated. Because of android:configChanges the screen is NOT
    // recreated, so we load the layout again ourselves: Android then picks
    // layout-land/ or layout/ (and values-land/ or values/) for the new orientation.
    // The players, questions and start time are fields of this class, so the match is kept.
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        showLayout()
    }

    // Loads the layout file, connects the widgets, and draws the current game state
    private fun showLayout() {

        // Show the layout file activity_game.xml (the landscape version when sideways)
        setContentView(R.layout.activity_game)

        // Connect each variable to its widget in the XML by id
        bar1 = findViewById(R.id.bar1)
        bar2 = findViewById(R.id.bar2)
        resultText = findViewById(R.id.resultText)

        p1Question = findViewById(R.id.p1Question)
        p2Question = findViewById(R.id.p2Question)

        // Each player has 4 answer buttons, kept together in one list
        p1Buttons = listOf(
            findViewById(R.id.p1Choice1),
            findViewById(R.id.p1Choice2),
            findViewById(R.id.p1Choice3),
            findViewById(R.id.p1Choice4)
        )
        p2Buttons = listOf(
            findViewById(R.id.p2Choice1),
            findViewById(R.id.p2Choice2),
            findViewById(R.id.p2Choice3),
            findViewById(R.id.p2Choice4)
        )

        // Make the buttons react to taps (each list belongs to its own player)
        setClickListeners(p1Buttons, player1)
        setClickListeners(p2Buttons, player2)

        // Show the current question for both players
        showQuestions()

        // After a rotation the new widgets start empty, so restore the saved state
        bar1.progress = player1.score * 10
        bar2.progress = player2.score * 10
        resultText.text = resultMessage
        if (gameOver) {
            lockButtons()
        }
    }

    // Tells every button in the list to send its number to the given player when tapped
    private fun setClickListeners(buttons: List<Button>, player: Player) {
        for (button in buttons) {
            button.setOnClickListener {
                onAnswer(player, button.text.toString().toInt())
            }
        }
    }

    // ---------- PLAYING THE GAME ----------

    // Runs every time any answer button is tapped
    private fun onAnswer(player: Player, choice: Int) {

        // Model: check the answer, update the score, move to the next question
        player.answer(choice)

        // View: move this player's progress bar to the new score
        val bar = if (player == player1) bar1 else bar2
        animateBar(bar, player.score)

        // Did this answer give the player 10 points?
        if (player.hasWon()) {
            endGame(player)
        } else {
            showQuestions()
        }
    }

    // COROUTINE: slowly fills the bar up to the new score, 1 step every 20 ms.
    // The bar's max is 100, so each point is worth 10 steps.
    // delay() pauses only this coroutine, so both players can keep tapping meanwhile.
    // lifecycleScope cancels the coroutine automatically when the screen closes.
    private fun animateBar(bar: ProgressBar, score: Int) {
        lifecycleScope.launch {
            while (bar.progress < score * 10) {
                bar.progress += 1
                delay(20)
            }
        }
    }

    // Shows the current question of BOTH players
    private fun showQuestions() {
        show(player1.current(), p1Question, p1Buttons)
        show(player2.current(), p2Question, p2Buttons)
    }

    // Writes one question and its 4 choices onto the screen
    private fun show(question: Question, questionText: TextView, buttons: List<Button>) {

        // Example: "864 ÷ 8 ="
        questionText.text = "${question.text} ="

        // Put the 1st choice on the 1st button, the 2nd on the 2nd, and so on
        for (i in 0..3) {
            buttons[i].text = question.choices[i].toString()
        }
    }
    
    // Disables all 8 answer buttons (used when the match is over)
    private fun lockButtons() {
        for (button in p1Buttons + p2Buttons) {
            button.isEnabled = false
        }
    }
    
    // Shows the winner, locks the buttons, and saves the match to SQLite
    private fun endGame(winner: Player) {

        // How long the match took (now minus start time)
        val timeMs = System.currentTimeMillis() - startTime

        // Text for the winner's name and the final score, e.g. "Player 1" and "10 - 7"
        val name = if (winner == player1) "Player 1" else "Player 2"
        val score = "${player1.score} - ${player2.score}"

        // Example: "Player 1 wins! 10 - 7, 23.4 s"
        resultMessage = "$name wins! $score, ${"%.1f".format(timeMs / 1000.0)} s"
        resultText.text = resultMessage
        gameOver = true

        // Disable all 8 buttons so nobody can keep playing
        lockButtons()

        // DATABASE: save this match as a new row
        MatchHistoryDb(this).addMatch(name, score, timeMs)
    }
}
