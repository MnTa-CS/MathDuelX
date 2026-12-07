package com.example.mathduel

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mathduel.model.MatchHistoryDb

// HISTORY SCREEN (Controller): reads the saved matches from SQLite and shows them.
class HistoryActivity : AppCompatActivity() {

    // Runs when the screen is created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Show the layout file activity_history.xml
        setContentView(R.layout.activity_history)

        // Model: load all saved matches from the database
        val matches = MatchHistoryDb(this).allMatches()

        // View: the text box that will show them
        val historyText = findViewById<TextView>(R.id.historyText)

        if (matches.isEmpty()) {
            // No games played yet
            historyText.text = "No matches yet"
        } else {
            // Join all lines into one text, one match per line ("\n" = new line)
            historyText.text = matches.joinToString("\n")
        }
    }
}
