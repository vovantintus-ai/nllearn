package com.nl.learn.ui.flashcard

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nl.learn.R
import com.nl.learn.core.DutchPhonetics
import com.nl.learn.core.SpacedRepetition
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.db.WordEntity
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentFlashcardBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FlashcardFragment : Fragment() {

    private var _binding: FragmentFlashcardBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null

    private var cards: MutableList<WordEntity> = mutableListOf()
    private var currentIndex = 0
    private var showingBack = false
    private var sessionCorrect = 0
    private var sessionWrong = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFlashcardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tts = TextToSpeech(requireContext()) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("nl", "NL")
                tts?.setSpeechRate(UserPrefs(requireContext()).ttsSpeechRate)
            }
        }

        loadCards()
        setupButtons()
    }

    private fun loadCards() {
        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            val now = System.currentTimeMillis()
            val due = db.wordDao().getFlashcards(now, limit = 20).toMutableList()
            if (due.isEmpty()) {
                // Нет карточек для повторения — берём новые
                val newOnes = db.wordDao().getNewWords(limit = 10)
                cards = newOnes.toMutableList()
            } else {
                cards = due
            }
            currentIndex = 0
            showCard()
        }
    }

    private fun showCard() {
        if (cards.isEmpty()) {
            showFinished()
            return
        }
        if (currentIndex >= cards.size) {
            showFinished()
            return
        }

        showingBack = false
        val card = cards[currentIndex]
        val prefs = UserPrefs(requireContext())
        _binding?.apply {
            tvCardFront.text = card.dutch
            tvCardBack.text = card.russian
            tvCardBack.visibility = View.GONE
            tvExample.visibility = View.GONE
            btnCorrect.visibility = View.GONE
            btnWrong.visibility = View.GONE
            btnFlip.visibility = View.VISIBLE
            tvProgress.text = "${currentIndex + 1} / ${cards.size}"
            tvLevel.text = SpacedRepetition.levelName(card.box)
            // Транскрипция
            tvTranscription.text = if (prefs.language == "en")
                DutchPhonetics.transcribeEn(card.dutch)
            else
                DutchPhonetics.transcribeRu(card.dutch)
        }
    }

    private fun flipCard() {
        if (showingBack) return
        showingBack = true
        val card = cards[currentIndex]
        val flipAnim = AnimationUtils.loadAnimation(requireContext(), R.anim.flip_card)
        binding.cardView.startAnimation(flipAnim)
        _binding?.apply {
            tvCardBack.visibility = View.VISIBLE
            if (card.example.isNotBlank()) {
                tvExample.text = "📝 ${card.example}\n🇷🇺 ${card.exampleRu}"
                tvExample.visibility = View.VISIBLE
            }
            btnCorrect.visibility = View.VISIBLE
            btnWrong.visibility = View.VISIBLE
            btnFlip.visibility = View.GONE
        }
        // Произносим слово
        tts?.speak(card.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    private fun answer(correct: Boolean) {
        val card = cards[currentIndex]
        val (newBox, nextReview) = SpacedRepetition.next(card.box, correct)

        lifecycleScope.launch {
            val db = AppDatabase.get(requireContext())
            db.wordDao().updateProgress(
                id = card.id,
                box = newBox,
                nextReview = nextReview,
                correct = if (correct) 1 else 0,
                wrong = if (correct) 0 else 1
            )
            val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            db.progressDao().addProgress(today, words = 1, correct = if (correct) 1 else 0, wrong = if (correct) 0 else 1)
        }

        if (correct) sessionCorrect++ else sessionWrong++
        currentIndex++
        showCard()
    }

    private fun showFinished() {
        // Считаем урок завершённым
        val p = UserPrefs(requireContext())
        val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
        p.checkAndResetDailyLessons(today)
        p.totalLessons = p.totalLessons + 1
        p.lessonsToday = p.lessonsToday + 1

        _binding?.apply {
            cardView.visibility = View.GONE
            layoutFinished.visibility = View.VISIBLE
            tvFinishedStats.text = "✅ Правильно: $sessionCorrect\n❌ Неправильно: $sessionWrong"
        }
    }

    private fun setupButtons() {
        binding.btnFlip.setOnClickListener { flipCard() }
        binding.cardView.setOnClickListener { if (!showingBack) flipCard() }
        binding.btnCorrect.setOnClickListener { answer(true) }
        binding.btnWrong.setOnClickListener { answer(false) }
        binding.btnSpeak.setOnClickListener {
            val card = cards.getOrNull(currentIndex) ?: return@setOnClickListener
            tts?.speak(card.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
        }
        // Назад — вернуться к предыдущей карточке
        binding.btnPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showCard()
                tts?.speak(cards[currentIndex].dutch, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
        // Вперёд — пропустить карточку
        binding.btnSkip.setOnClickListener {
            if (currentIndex < cards.size - 1) {
                currentIndex++
                showCard()
                tts?.speak(cards[currentIndex].dutch, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
        binding.btnRepeat.setOnClickListener {
            sessionCorrect = 0
            sessionWrong = 0
            loadCards()
            binding.cardView.visibility = View.VISIBLE
            binding.layoutFinished.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        tts?.shutdown()
        _binding = null
    }
}
