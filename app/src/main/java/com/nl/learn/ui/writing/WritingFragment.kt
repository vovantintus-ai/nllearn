package com.nl.learn.ui.writing

import android.graphics.Color
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nl.learn.R
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.db.WordEntity
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentWritingBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WritingFragment : Fragment() {

    private var _binding: FragmentWritingBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null
    private lateinit var prefs: UserPrefs

    private var words: List<WordEntity> = emptyList()
    private var currentIndex = 0
    private var score = 0
    private var total = 0
    private var answered = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentWritingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = UserPrefs(requireContext())

        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("nl", "NL")
                tts?.setSpeechRate(prefs.ttsSpeechRate)
            }
        }

        loadWords()
        setupButtons()
    }

    private fun s(ru: String, en: String) = if (prefs.language == "en") en else ru

    private fun loadWords() {
        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            val due = db.wordDao().getFlashcards(System.currentTimeMillis(), limit = 30)
            words = (if (due.size >= 5) due else db.wordDao().getNewWords(limit = 30)).shuffled()
            currentIndex = 0
            score = 0
            total = 0
            showQuestion()
        }
    }

    private fun showQuestion() {
        if (words.isEmpty()) return
        if (currentIndex >= words.size) {
            showFinished()
            return
        }

        answered = false
        val word = words[currentIndex]

        _binding?.apply {
            // Показываем русский → пишем нидерландский
            tvRussianPrompt.text = word.russian
            tvHint.text = s("Напиши по-нидерландски:", "Write in Dutch:")
            tvProgress.text = "${currentIndex + 1} / ${words.size}  ✅ $score"
            etAnswer.text?.clear()
            etAnswer.isEnabled = true
            tvResult.visibility = View.GONE
            tvCorrectWord.visibility = View.GONE
            btnCheck.isEnabled = true
            btnCheck.text = s("Проверить", "Check")
            btnNext.visibility = View.GONE
            btnPrev.isEnabled = currentIndex > 0
            btnPrev.alpha = if (currentIndex > 0) 1f else 0.4f

            // Подсказка — первая буква
            val firstLetter = word.dutch.first().uppercase()
            tvLetterHint.text = s("Подсказка: $firstLetter...", "Hint: $firstLetter...")
            tvLetterHint.visibility = View.VISIBLE

            etAnswer.requestFocus()
        }
    }

    private fun setupButtons() {
        // Проверка ответа при нажатии Enter
        binding.etAnswer.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                checkAnswer()
                true
            } else false
        }

        binding.btnCheck.setOnClickListener { checkAnswer() }

        binding.btnNext.setOnClickListener {
            currentIndex++
            showQuestion()
        }

        binding.btnPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                answered = false
                showQuestion()
            }
        }

        binding.btnShuffle.setOnClickListener {
            words = words.shuffled()
            currentIndex = 0
            score = 0
            total = 0
            showQuestion()
        }

        binding.btnListen.setOnClickListener {
            val word = words.getOrNull(currentIndex) ?: return@setOnClickListener
            tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
        }

        binding.btnRepeat.setOnClickListener {
            loadWords()
            binding.layoutFinished.visibility = View.GONE
            binding.layoutQuestion.visibility = View.VISIBLE
        }
    }

    private fun checkAnswer() {
        if (answered) return
        val word = words[currentIndex]
        val userInput = binding.etAnswer.text.toString().trim()
        if (userInput.isBlank()) return

        answered = true
        total++

        // Скрываем клавиатуру
        val imm = requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.etAnswer.windowToken, 0)

        val isCorrect = userInput.equals(word.dutch, ignoreCase = true)

        _binding?.apply {
            etAnswer.isEnabled = false
            btnCheck.isEnabled = false
            tvResult.visibility = View.VISIBLE
            tvCorrectWord.visibility = View.VISIBLE
            btnNext.visibility = View.VISIBLE

            if (isCorrect) {
                score++
                tvResult.text = s("✅ Правильно!", "✅ Correct!")
                tvResult.setTextColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
                tvCorrectWord.text = word.dutch
                tvCorrectWord.setTextColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
            } else {
                tvResult.text = s("❌ Неверно. Правильно:", "❌ Wrong. Correct:")
                tvResult.setTextColor(ContextCompat.getColor(requireContext(), R.color.wrong_red))
                tvCorrectWord.text = word.dutch
                tvCorrectWord.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent))
            }

            tvProgress.text = "${currentIndex + 1} / ${words.size}  ✅ $score"
        }

        // Произносим правильный ответ
        tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)

        // Сохраняем прогресс
        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            db.progressDao().addProgress(
                date = today,
                words = 1,
                correct = if (isCorrect) 1 else 0,
                wrong = if (!isCorrect) 1 else 0
            )
        }

        // Автопереход через 2 сек
        lifecycleScope.launch {
            delay(2000)
            currentIndex++
            showQuestion()
        }
    }

    private fun showFinished() {
        // Считаем урок завершённым
        prefs.totalLessons = prefs.totalLessons + 1
        prefs.lessonsToday = prefs.lessonsToday + 1

        _binding?.apply {
            layoutQuestion.visibility = View.GONE
            layoutFinished.visibility = View.VISIBLE
            val pct = if (total > 0) (score * 100) / total else 0
            tvFinishedScore.text = s(
                "✅ Правильно: $score / $total ($pct%)",
                "✅ Correct: $score / $total ($pct%)"
            )
            val comment = when {
                pct >= 90 -> s("🎉 Отлично! Ты хорошо знаешь эти слова!", "🎉 Excellent!")
                pct >= 70 -> s("👍 Хорошо! Ещё немного практики.", "👍 Good job!")
                pct >= 50 -> s("🙂 Неплохо. Повторяй чаще!", "🙂 Not bad. Keep practising!")
                else -> s("📚 Нужно больше практики. Не сдавайся!", "📚 More practice needed!")
            }
            tvFinishedComment.text = comment
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tts?.shutdown()
        _binding = null
    }
}
