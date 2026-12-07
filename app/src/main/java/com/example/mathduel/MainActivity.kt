package com.example.mathduel

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import coil.load

// START SCREEN (Controller): shows the title and two image buttons.
class MainActivity : AppCompatActivity() {

    // Runs when the screen is created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Show the layout file activity_main.xml
        setContentView(R.layout.activity_main)

        // Find the two buttons in the layout by their id
        val startButton = findViewById<ImageView>(R.id.startButton)
        val historyButton = findViewById<ImageView>(R.id.historyButton)

        // INTERNET: Coil downloads each picture from the web and shows it in the ImageView
        startButton.load("https://placehold.co/600x180/1F3B34/FFFFFF/png?text=Start")
        historyButton.load("https://placehold.co/600x180/1F3B34/FFFFFF/png?text=History")

        // Tap Start -> open the game screen
        startButton.setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java))
        }

        // Tap History -> open the history screen
        historyButton.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }
}
