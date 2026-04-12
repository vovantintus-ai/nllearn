package com.nl.learn.ui.home

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.nl.learn.R
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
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

        loadStats()
        setupButtons()
    }

    private fun loadStats() {
        val prefs = UserPrefs(requireContext())
        val db = AppDatabase.get(requireContext())
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

        lifecycleScope.launch {
            val totalWords = db.wordDao().totalCount()
            val learnedWords = db.wordDao().learnedCount()
            val newWords = db.wordDao().newCount()
            val todayProgress = db.progressDao().getByDate(today)
            val todayWords = todayProgress?.wordsStudied ?: 0
            val goal = prefs.dailyGoal
            val streak = prefs.streak

            _binding?.apply {
                tvStreak.text = getString(R.string.home_streak, streak)
                tvTotalLearned.text = getString(R.string.home_total_learned, learnedWords, totalWords)
                tvTodayProgress.text = getString(R.string.home_today_progress, todayWords, goal)
                progressToday.max = goal
                progressToday.progress = todayWords.coerceAtMost(goal)
                tvNewWords.text = getString(R.string.home_new_words, newWords)

                // Приветствие по времени
                val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
                val greeting = when {
                    hour in 5..11 -> "Goedemorgen!"
                    hour in 12..17 -> "Goedemiddag!"
                    hour in 18..22 -> "Goedenavond!"
                    else -> "Hallo!"
                }
                tvGreeting.text = greeting
            }
        }
    }

    private fun setupButtons() {
        binding.btnStartFlashcards.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_flashcard)
        }
        binding.btnVocabulary.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_vocabulary)
        }
        binding.btnExercise.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_exercise)
        }
        binding.btnDialogues.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_dialogue)
        }
        binding.btnKnm.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_knm)
        }
        binding.btnProgress.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_progress)
        }
        binding.btnPronunciation.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_pronunciation)
        }
        binding.btnWriting.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_writing)
        }

        binding.cardGosha.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_gosha)
        }

        // Слово дня — случайное слово с TTS
        binding.btnWordOfDay.setOnClickListener {
            lifecycleScope.launch {
                val db = AppDatabase.get(requireContext())
                val words = db.wordDao().getNewWords(limit = 1)
                val word = words.firstOrNull()
                if (word != null) {
                    binding.tvWordOfDay.text = "${word.dutch}\n${word.russian}"
                    tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tts?.shutdown()
        _binding = null
    }
}
