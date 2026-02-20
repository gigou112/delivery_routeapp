package com.example.triviaapp

import android.content.Context
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var engine: TriviaEngine
    private var timer: CountDownTimer? = null

    private lateinit var titleText: TextView
    private lateinit var questionText: TextView
    private lateinit var feedbackText: TextView
    private lateinit var timerText: TextView
    private lateinit var scoreText: TextView
    private lateinit var highScoreText: TextView
    private lateinit var categorySpinner: Spinner
    private lateinit var difficultySpinner: Spinner
    private lateinit var timedModeSwitch: Switch
    private lateinit var startButton: Button
    private lateinit var nextButton: Button
    private lateinit var fiftyButton: Button
    private lateinit var skipButton: Button

    private lateinit var answerButtons: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bindViews()
        setupSpinners()

        engine = TriviaEngine(TriviaRepository.allQuestions())

        startButton.setOnClickListener { startGame() }
        nextButton.setOnClickListener {
            engine.nextQuestion()
            showQuestion()
        }
        fiftyButton.setOnClickListener { useFiftyFifty() }
        skipButton.setOnClickListener {
            engine.skipQuestion()
            showQuestion()
        }

        answerButtons.forEach { button ->
            button.setOnClickListener {
                submitAnswer(button.text.toString())
            }
        }

        titleText.text = "Trivia Master"
        feedbackText.text = "Kies instellingen en druk op Start"
        refreshScoreViews()
    }

    private fun bindViews() {
        titleText = findViewById(R.id.titleText)
        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)
        timerText = findViewById(R.id.timerText)
        scoreText = findViewById(R.id.scoreText)
        highScoreText = findViewById(R.id.highScoreText)
        categorySpinner = findViewById(R.id.categorySpinner)
        difficultySpinner = findViewById(R.id.difficultySpinner)
        timedModeSwitch = findViewById(R.id.timedModeSwitch)
        startButton = findViewById(R.id.startButton)
        nextButton = findViewById(R.id.nextButton)
        fiftyButton = findViewById(R.id.fiftyButton)
        skipButton = findViewById(R.id.skipButton)

        val answerA: Button = findViewById(R.id.answerA)
        val answerB: Button = findViewById(R.id.answerB)
        val answerC: Button = findViewById(R.id.answerC)
        val answerD: Button = findViewById(R.id.answerD)
        answerButtons = listOf(answerA, answerB, answerC, answerD)
    }

    private fun setupSpinners() {
        categorySpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            Category.entries.map { it.label }
        )

        difficultySpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            Difficulty.entries.map { it.label }
        )
    }

    private fun startGame() {
        timer?.cancel()
        val category = Category.entries[categorySpinner.selectedItemPosition]
        val difficulty = Difficulty.entries[difficultySpinner.selectedItemPosition]
        engine.start(category, difficulty)

        feedbackText.text = "Spel gestart!"
        fiftyButton.isEnabled = true
        skipButton.isEnabled = true
        nextButton.isEnabled = false

        showQuestion()
    }

    private fun showQuestion() {
        val question = engine.currentQuestion
        if (question == null) {
            endGame()
            return
        }

        questionText.text = question.question
        val options = question.options.shuffled()
        answerButtons.forEachIndexed { index, button ->
            button.text = options[index]
            button.isEnabled = true
        }

        nextButton.isEnabled = false
        feedbackText.text = ""
        startTimerIfNeeded()
        refreshScoreViews()
    }

    private fun submitAnswer(answer: String) {
        timer?.cancel()
        val correct = engine.submitAnswer(answer)

        answerButtons.forEach { it.isEnabled = false }
        if (correct) {
            feedbackText.text = "✅ Goed! Streak: ${engine.streak}"
        } else {
            feedbackText.text = "❌ Fout. Goed antwoord: ${engine.currentQuestion?.correctAnswer}"
        }

        nextButton.isEnabled = true
        refreshScoreViews()
    }

    private fun useFiftyFifty() {
        val reducedOptions = engine.useFiftyFifty()
        if (reducedOptions.isEmpty()) return

        answerButtons.forEach { button ->
            button.isEnabled = reducedOptions.contains(button.text.toString())
        }

        if (engine.fiftyFiftyUsed) {
            fiftyButton.isEnabled = false
            feedbackText.text = "50/50 geactiveerd"
        }
    }

    private fun startTimerIfNeeded() {
        timer?.cancel()
        if (!timedModeSwitch.isChecked) {
            timerText.text = "Timer: uit"
            return
        }

        timer = object : CountDownTimer(15_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                timerText.text = "Timer: ${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                timerText.text = "Timer: 0s"
                answerButtons.forEach { it.isEnabled = false }
                engine.submitAnswer("__NO_ANSWER__")
                feedbackText.text = "⏰ Tijd op!"
                nextButton.isEnabled = true
                refreshScoreViews()
            }
        }.start()
    }

    private fun endGame() {
        timer?.cancel()
        timerText.text = "Timer: klaar"

        val finalScore = engine.score
        val prefs = getSharedPreferences("trivia", Context.MODE_PRIVATE)
        val savedHigh = prefs.getInt("high_score", 0)
        if (finalScore > savedHigh) {
            prefs.edit().putInt("high_score", finalScore).apply()
            feedbackText.text = "🎉 Nieuw highscore: $finalScore"
        } else {
            feedbackText.text = "Klaar! Eindscore: $finalScore"
        }

        questionText.text = "Geen vragen meer. Druk op Start voor een nieuwe ronde."
        answerButtons.forEach {
            it.text = "-"
            it.isEnabled = false
        }

        nextButton.isEnabled = false
        fiftyButton.isEnabled = false
        skipButton.isEnabled = false
        refreshScoreViews()
    }

    private fun refreshScoreViews() {
        scoreText.text = "Score: ${engine.score}"
        val high = getSharedPreferences("trivia", Context.MODE_PRIVATE).getInt("high_score", 0)
        highScoreText.text = "Highscore: $high"
        skipButton.isEnabled = !engine.skipUsed && engine.hasQuestions()
    }
}
