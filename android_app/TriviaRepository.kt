package com.example.triviaapp

object TriviaRepository {
    fun allQuestions(): List<TriviaQuestion> = listOf(
        TriviaQuestion(
            question = "Wat is de hoofdstad van Australië?",
            options = listOf("Sydney", "Canberra", "Melbourne", "Perth"),
            correctAnswer = "Canberra",
            category = Category.AARDRIJKSKUNDE,
            difficulty = Difficulty.GEMIDDELD
        ),
        TriviaQuestion(
            question = "Welke planeet heeft de meeste manen?",
            options = listOf("Mars", "Saturnus", "Jupiter", "Neptunus"),
            correctAnswer = "Saturnus",
            category = Category.WETENSCHAP,
            difficulty = Difficulty.MOEILIJK
        ),
        TriviaQuestion(
            question = "In welk jaar viel de Berlijnse Muur?",
            options = listOf("1979", "1989", "1991", "1999"),
            correctAnswer = "1989",
            category = Category.GESCHIEDENIS,
            difficulty = Difficulty.GEMIDDELD
        ),
        TriviaQuestion(
            question = "Welk land heeft de meeste eilanden ter wereld?",
            options = listOf("Indonesië", "Noorwegen", "Zweden", "Filipijnen"),
            correctAnswer = "Zweden",
            category = Category.AARDRIJKSKUNDE,
            difficulty = Difficulty.MOEILIJK
        ),
        TriviaQuestion(
            question = "Wat is de chemische formule van water?",
            options = listOf("CO2", "H2O", "NaCl", "O2"),
            correctAnswer = "H2O",
            category = Category.WETENSCHAP,
            difficulty = Difficulty.MAKKELIJK
        ),
        TriviaQuestion(
            question = "Wie was de eerste vrouw in de ruimte?",
            options = listOf("Sally Ride", "Valentina Teresjkova", "Mae Jemison", "Peggy Whitson"),
            correctAnswer = "Valentina Teresjkova",
            category = Category.GESCHIEDENIS,
            difficulty = Difficulty.MOEILIJK
        ),
        TriviaQuestion(
            question = "Welke rivier stroomt door Parijs?",
            options = listOf("Theems", "Rijn", "Seine", "Donau"),
            correctAnswer = "Seine",
            category = Category.AARDRIJKSKUNDE,
            difficulty = Difficulty.MAKKELIJK
        ),
        TriviaQuestion(
            question = "Hoeveel botten heeft een volwassen mens gemiddeld?",
            options = listOf("106", "206", "306", "406"),
            correctAnswer = "206",
            category = Category.WETENSCHAP,
            difficulty = Difficulty.GEMIDDELD
        ),
        TriviaQuestion(
            question = "Wie schreef de Nederlandse grondwet van 1848 grotendeels?",
            options = listOf("Thorbecke", "Willem I", "Multatuli", "Joop den Uyl"),
            correctAnswer = "Thorbecke",
            category = Category.GESCHIEDENIS,
            difficulty = Difficulty.GEMIDDELD
        )
    )
}
