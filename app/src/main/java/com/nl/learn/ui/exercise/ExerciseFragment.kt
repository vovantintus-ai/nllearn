package com.nl.learn.ui.exercise

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nl.learn.R
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.db.WordEntity
import com.nl.learn.databinding.FragmentExerciseBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ExerciseFragment : Fragment() {

    private var _binding: FragmentExerciseBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null

    private var allWords: List<WordEntity> = emptyList()
    private var currentWord: WordEntity? = null
    private var score = 0
    private var total = 0
    private var answered = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentExerciseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("nl", "NL")
                tts?.setSpeechRate(0.85f)
            }
        }
        loadWords()
    }

    private fun loadWords() {
        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            allWords = db.wordDao().getFlashcards(System.currentTimeMillis(), limit = 50)
            if (allWords.size < 4) {
                allWords = db.wordDao().getNewWords(limit = 20)
            }
            if (allWords.size >= 4) nextQuestion()
            else binding.tvQuestion.text = "Недостаточно слов. Сначала изучи карточки!"
        }
    }

    private fun nextQuestion() {
        if (allWords.size < 4) return
        answered = false

        // Выбираем случайное слово
        currentWord = allWords.random()
        val correct = currentWord!!

        // Генерируем 3 неправильных ответа
        val wrong = allWords.filter { it.id != correct.id }.shuffled().take(3)
        val options = (wrong + correct).shuffled()

        _binding?.apply {
            tvQuestion.text = correct.dutch
            tvScore.text = "✅ $score / $total"
            btnSpeak.visibility = View.VISIBLE

            val buttons = listOf(btnOption1, btnOption2, btnOption3, btnOption4)
            buttons.forEachIndexed { i, btn ->
                btn.text = options[i].russian
                btn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.surface_variant))
                btn.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_surface))
                btn.isEnabled = true
                btn.setOnClickListener { checkAnswer(btn, options[i], correct) }
            }
        }
    }

    private fun checkAnswer(clickedBtn: Button, chosen: WordEntity, correct: WordEntity) {
        if (answered) return
        answered = true
        total++

        val isCorrect = chosen.id == correct.id
        if (isCorrect) {
            score++
            clickedBtn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
        } else {
            clickedBtn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.wrong_red))
            // Подсвечиваем правильный ответ
            val buttons = listOf(binding.btnOption1, binding.btnOption2, binding.btnOption3, binding.btnOption4)
            buttons.forEach { btn ->
                if (btn.text == correct.russian) {
                    btn.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
                }
            }
        }

        // Произносим правильный ответ
        tts?.speak(correct.dutch, TextToSpeech.QUEUE_FLUSH, null, null)

        // Сохраняем прогресс
        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            db.progressDao().addProgress(today, exercises = 1, correct = if (isCorrect) 1 else 0, wrong = if (!isCorrect) 1 else 0)
        }

        // Следующий вопрос через 1.5 сек
        binding.root.postDelayed({ nextQuestion() }, 1500)
    }

    private fun setupButtons() {
        binding.btnSpeak.setOnClickListener {
            currentWord?.let { tts?.speak(it.dutch, TextToSpeech.QUEUE_FLUSH, null, null) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tts?.shutdown()
        _binding = null
    }
}
