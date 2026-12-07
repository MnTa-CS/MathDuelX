package com.example.mathduel.model

// Stores all 60 questions and prepares the questions for one game.
// "object" means only ONE copy exists, so we can call QuestionBank.prepareGame() directly.
// All questions are written by hand: every number and answer is a whole number from 1 to 999.
object QuestionBank {

    // The master list: 15 questions for each operation.
    // Each Question holds the text and the correct answer (the 4 choices are added later).
    private val questions = listOf(

        // Addition
        Question("347 + 128", 475),
        Question("256 + 319", 575),
        Question("184 + 237", 421),
        Question("462 + 389", 851),
        Question("95 + 378", 473),
        Question("523 + 198", 721),
        Question("76 + 689", 765),
        Question("415 + 276", 691),
        Question("308 + 457", 765),
        Question("639 + 184", 823),
        Question("227 + 566", 793),
        Question("148 + 399", 547),
        Question("87 + 156", 243),
        Question("372 + 245", 617),
        Question("554 + 367", 921),

        // Subtraction
        Question("612 − 275", 337),
        Question("845 − 367", 478),
        Question("503 − 186", 317),
        Question("730 − 245", 485),
        Question("924 − 458", 466),
        Question("381 − 97", 284),
        Question("656 − 279", 377),
        Question("470 − 183", 287),
        Question("999 − 512", 487),
        Question("702 − 348", 354),
        Question("815 − 596", 219),
        Question("264 − 128", 136),
        Question("583 − 294", 289),
        Question("940 − 675", 265),
        Question("337 − 149", 188),

        // Multiplication
        Question("23 × 7", 161),
        Question("14 × 12", 168),
        Question("36 × 8", 288),
        Question("47 × 6", 282),
        Question("19 × 9", 171),
        Question("25 × 16", 400),
        Question("58 × 4", 232),
        Question("13 × 15", 195),
        Question("72 × 9", 648),
        Question("34 × 11", 374),
        Question("29 × 7", 203),
        Question("86 × 5", 430),
        Question("17 × 18", 306),
        Question("64 × 3", 192),
        Question("21 × 24", 504),

        // Division (always divides exactly)
        Question("864 ÷ 8", 108),
        Question("252 ÷ 6", 42),
        Question("693 ÷ 7", 99),
        Question("455 ÷ 5", 91),
        Question("384 ÷ 12", 32),
        Question("918 ÷ 9", 102),
        Question("376 ÷ 4", 94),
        Question("561 ÷ 11", 51),
        Question("294 ÷ 3", 98),
        Question("728 ÷ 8", 91),
        Question("651 ÷ 7", 93),
        Question("540 ÷ 12", 45),
        Question("486 ÷ 6", 81),
        Question("350 ÷ 2", 175),
        Question("990 ÷ 9", 110)
    )

    // Wrong choices = correct answer plus or minus one of these numbers,
    // so the wrong choices look believable.
    private val offsets = listOf(-20, -10, -2, -1, 1, 2, 10, 20)

    // Returns the plain master list (used by the unit tests)
    fun allQuestions(): List<Question> {
        return questions
    }

    // Builds the question list for ONE game. Both players use this same list.
    fun prepareGame(): List<Question> {

        // Shuffle the order of the questions
        val shuffled = questions.shuffled()

        // Give every question 4 choices
        return shuffled.map { q ->

            // 3 wrong answers: the correct answer moved by 3 different random offsets
            val wrong = offsets.shuffled().take(3).map { q.answer + it }

            // Add the correct answer, shuffle the 4 numbers, and save them in a copy of the question
            q.copy(choices = (wrong + q.answer).shuffled())
        }
    }
}
