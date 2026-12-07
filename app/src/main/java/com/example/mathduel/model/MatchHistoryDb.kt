package com.example.mathduel.model

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Saves and loads finished matches using SQLite (a small database stored on the phone).
// SQLiteOpenHelper creates and opens the database file for us.
// Values passed to it: context, file name, no custom cursor (null), version number 1.
class MatchHistoryDb(context: Context) : SQLiteOpenHelper(context, "math_duel.db", null, 1) {

    // Android calls this ONCE, the first time the database file is created
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE matches (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +   // row number, goes up by 1 automatically
                "winner TEXT, " +                            // e.g. "Player 1"
                "score TEXT, " +                             // e.g. "10 - 7"
                "time_ms INTEGER)"                           // match length in milliseconds
        )
    }

    // Android calls this if the version number is raised later.
    // Simple approach: delete the old table and build a new empty one.
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS matches")
        onCreate(db)
    }

    // Saves ONE finished match as a new row
    fun addMatch(winner: String, score: String, timeMs: Long) {

        // ContentValues = a box of column name -> value pairs
        val values = ContentValues()
        values.put("winner", winner)
        values.put("score", score)
        values.put("time_ms", timeMs)

        // Open the database for writing and insert the row
        writableDatabase.insert("matches", null, values)
    }

    // Returns every saved match as a text line, newest first.
    // Example line: "Player 1 won 10 - 7 in 23.4 s"
    fun allMatches(): List<String> {
        val lines = mutableListOf<String>()

        // Run a SELECT query. The cursor walks through the result rows one by one.
        val cursor = readableDatabase.rawQuery(
            "SELECT winner, score, time_ms FROM matches ORDER BY id DESC",
            null
        )

        // moveToNext() goes to the next row, and returns false when there are no more rows
        while (cursor.moveToNext()) {
            val winner = cursor.getString(0)                 // column 0 = winner
            val score = cursor.getString(1)                  // column 1 = score
            val seconds = cursor.getLong(2) / 1000.0         // column 2 = milliseconds -> seconds

            // "%.1f" = show 1 decimal place
            lines.add("$winner won $score in ${"%.1f".format(seconds)} s")
        }

        // Always close the cursor when finished
        cursor.close()

        return lines
    }
}
