# Math Duel

A two-player math race on one screen, built with Kotlin for Android (phones and tablets).
Player 1 plays on the left half, Player 2 on the right. Both get the same 60 shuffled questions
(+ − × ÷, whole numbers only, 4 choices each). A right answer fills your progress bar, and the first
to 10 correct answers wins. Every finished match is saved and shown on the History screen.

**Demo video:** [_add link here_](https://drive.google.com/file/d/12PdprE7sOFkqrSmzEbSHqCCHmMOFFbn2/view?usp=sharing)

## Screenshots

_Add: Start screen, a match in progress, History, and the same game on a tablet / in landscape._

## How each requirement is met

| Requirement | How | Where |
|---|---|---|
| MVC | Model = questions, players, database. View = XML layouts. Controller = Activities | `model/`, `res/layout/`, `*Activity.kt` |
| Coroutines | `lifecycleScope.launch` + `delay(20)` fills each progress bar step by step | `GameActivity.animateBar()` |
| Database (SQLite) | `SQLiteOpenHelper` stores each finished match (winner, score, time) in `math_duel.db` | `model/MatchHistoryDb.kt` |
| Internet | Coil downloads the Start and History button images; `INTERNET` permission declared | `MainActivity.kt`, `AndroidManifest.xml` |
| Phones and tablets | Size-specific resources: `values-sw600dp`, `values-land`, `layout-sw600dp`, `layout-land`; the layout reloads on rotation | `res/`, `GameActivity.onConfigurationChanged()` |

The game itself works offline; only the two button images need the internet.

## Project structure

```
app/src/main/java/com/example/mathduel/
├── MainActivity.kt      Start screen (Controller)
├── GameActivity.kt      Game screen (Controller)
├── HistoryActivity.kt   History screen (Controller)
└── model/
    ├── Question.kt
    ├── QuestionBank.kt  60 questions, prepareGame()
    ├── Player.kt        score, current question, win rule
    └── MatchHistoryDb.kt SQLite database
app/src/main/res/        layouts and size-specific folders
app/src/test/            MathDuelTest.kt (4 unit tests)
```

## Build and run

1. Open the project in Android Studio.
2. Let Gradle sync (needs internet the first time).
3. Run on an emulator or a device (Android 7.0 / API 24 or newer). Try a phone and a tablet, and rotate.

Run the unit tests with `./gradlew test`.

## Tech

Kotlin · AndroidX AppCompat · Lifecycle (`lifecycleScope`) · Coil 2.7.0 · SQLite · JUnit 4
