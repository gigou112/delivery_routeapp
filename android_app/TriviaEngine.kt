package com.example.triviaapp

class TriviaEngine(
    private val questions: List<TriviaQuestion>
) {
    private var queue: MutableList<TriviaQuestion> = mutableListOf()
    var currentQuestion: TriviaQuestion? = null
        private set

    var score: Int = 0
        private set
    var streak: Int = 0
        private set
    var askedCount: Int = 0
        private set

    var fiftyFiftyUsed: Boolean = false
        private set
    var skipUsed: Boolean = false
        private set

    fun start(category: Category, difficulty: Difficulty) {
        val filtered = questions
            .filter { category == Category.ALLEMAAL || it.category == category }
            .filter { difficulty == Difficulty.ALLEMAAL || it.difficulty == difficulty }
            .shuffled()

        queue = filtered.toMutableList()
        score = 0
        streak = 0
        askedCount = 0
        fiftyFiftyUsed = false
        skipUsed = false
        currentQuestion = queue.firstOrNull()
    }

    fun submitAnswer(answer: String): Boolean {
        val question = currentQuestion ?: return false
        askedCount += 1

        val correct = question.correctAnswer == answer
        if (correct) {
            streak += 1
            score += if (streak >= 3) 2 else 1
        } else {
            streak = 0
        }
        return correct
    }

    fun nextQuestion(): TriviaQuestion? {
        if (queue.isNotEmpty()) {
            queue.removeAt(0)
        }
        currentQuestion = queue.firstOrNull()
        return currentQuestion
    }

    fun useFiftyFifty(): List<String> {
        val question = currentQuestion ?: return emptyList()
        if (fiftyFiftyUsed) return question.options

        fiftyFiftyUsed = true
        val wrong = question.options.filter { it != question.correctAnswer }.shuffled().take(2)
        return (wrong + question.correctAnswer).shuffled()
    }

    fun skipQuestion(): TriviaQuestion? {
        if (skipUsed) return currentQuestion
        skipUsed = true
        askedCount += 1
        return nextQuestion()
    }

    fun hasQuestions(): Boolean = currentQuestion != null
}
