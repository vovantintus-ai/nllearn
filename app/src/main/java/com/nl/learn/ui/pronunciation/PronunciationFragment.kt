package com.nl.learn.ui.pronunciation

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nl.learn.R
import com.nl.learn.core.DutchPhonetics
import com.nl.learn.core.PronunciationCoach
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.db.WordEntity
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentPronunciationBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class PronunciationFragment : Fragment() {

    private var _binding: FragmentPronunciationBinding? = null
    private val binding get() = _binding!!
    private var tts: TextToSpeech? = null
    private var speechRecognizer: SpeechRecognizer? = null
    private lateinit var prefs: UserPrefs

    private var words: List<WordEntity> = emptyList()
    private var currentIndex = 0
    private var isListening = false
    private var attempts = 0

    private val requestMicPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startListening()
        else Toast.makeText(requireContext(), s("Нужен доступ к микрофону", "Microphone permission required"), Toast.LENGTH_SHORT).show()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPronunciationBinding.inflate(inflater, container, false)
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

        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(requireContext())
        speechRecognizer?.setRecognitionListener(createListener())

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
            showWord()
        }
    }

    private fun showWord() {
        if (words.isEmpty()) return
        attempts = 0
        val word = words[currentIndex]
        val isEn = prefs.language == "en"

        _binding?.apply {
            tvDutchWord.text = word.dutch
            tvRussianWord.text = word.russian
            tvTranscription.text = if (isEn) DutchPhonetics.transcribeEn(word.dutch)
                                   else DutchPhonetics.transcribeRu(word.dutch)
            tvProgress.text = "${currentIndex + 1} / ${words.size}"
            tvAttempts.text = ""
            tvAttempts.visibility = View.GONE

            // Скрываем блок фидбека
            cardFeedback.visibility = View.GONE
            tvFeedbackScore.text = ""
            tvFeedbackMessage.text = ""
            tvFeedbackDiff.text = ""
            tvFeedbackDiff.visibility = View.GONE
            layoutTips.removeAllViews()

            btnSpeak.isEnabled = true
            btnSpeak.text = "🎤 ${s("Говори!", "Speak!")}"
            btnSpeak.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.accent)
            progressBar.visibility = View.GONE

            // Навигация
            btnPrev.isEnabled = currentIndex > 0
            btnPrev.alpha = if (currentIndex > 0) 1f else 0.4f
            btnNext.text = if (currentIndex < words.size - 1) s("Вперёд ▶", "Next ▶") else s("↩ Сначала", "↩ Restart")
        }
    }

    private fun setupButtons() {
        // 🔊 Послушать (нормальная скорость)
        binding.btnListen.setOnClickListener {
            val word = words.getOrNull(currentIndex) ?: return@setOnClickListener
            tts?.setSpeechRate(prefs.ttsSpeechRate)
            tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
        }

        // 🐢 Послушать медленно
        binding.btnListenSlow.setOnClickListener {
            val word = words.getOrNull(currentIndex) ?: return@setOnClickListener
            tts?.setSpeechRate(0.5f)
            tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
        }

        // 🎤 Говори / Стоп
        binding.btnSpeak.setOnClickListener {
            if (isListening) stopListening()
            else checkMicAndListen()
        }

        // ◀ Назад
        binding.btnPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showWord()
                speakWord()
            }
        }

        // Вперёд ▶
        binding.btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % words.size
            showWord()
        }

        // 🔀 Перемешать
        binding.btnShuffle.setOnClickListener {
            words = words.shuffled()
            currentIndex = 0
            showWord()
        }
    }

    private fun speakWord() {
        val word = words.getOrNull(currentIndex) ?: return
        tts?.setSpeechRate(prefs.ttsSpeechRate)
        tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    private fun checkMicAndListen() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.RECORD_AUDIO)
            == PackageManager.PERMISSION_GRANTED) {
            startListening()
        } else {
            requestMicPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    private fun startListening() {
        isListening = true
        attempts++
        _binding?.apply {
            btnSpeak.text = "⏹ ${s("Стоп", "Stop")}"
            btnSpeak.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.wrong_red)
            progressBar.visibility = View.VISIBLE
            cardFeedback.visibility = View.GONE
            tvAttempts.text = s("Попытка $attempts", "Attempt $attempts")
            tvAttempts.visibility = View.VISIBLE
        }

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "nl-NL")
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "nl-NL")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
        }

        try {
            speechRecognizer?.startListening(intent)
        } catch (e: Exception) {
            onError(s("Ошибка распознавания", "Recognition error"))
        }
    }

    private fun stopListening() {
        speechRecognizer?.stopListening()
        isListening = false
        _binding?.apply {
            progressBar.visibility = View.GONE
            btnSpeak.text = "🎤 ${s("Говори!", "Speak!")}"
            btnSpeak.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.accent)
        }
    }

    private fun showFeedback(heard: String) {
        val word = words.getOrNull(currentIndex) ?: return
        val isEn = prefs.language == "en"
        val feedback = PronunciationCoach.analyze(heard, word.dutch, isEn)

        _binding?.apply {
            cardFeedback.visibility = View.VISIBLE

            // Кнопка всегда доступна — пользователь сам решает когда идти дальше
            btnSpeak.isEnabled = true
            btnSpeak.text = "🎤 ${s("Ещё раз", "Try again")}"
            btnSpeak.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.accent)

            // Оценка
            val scoreColor = when {
                feedback.score >= 90 -> ContextCompat.getColor(requireContext(), R.color.correct_green)
                feedback.score >= 55 -> ContextCompat.getColor(requireContext(), R.color.accent)
                else -> ContextCompat.getColor(requireContext(), R.color.wrong_red)
            }
            tvFeedbackScore.text = "${feedback.scoreEmoji} ${feedback.score}%"
            tvFeedbackScore.setTextColor(scoreColor)
            tvFeedbackMessage.text = feedback.mainMessage

            // Diff — что слышу vs что надо
            if (!feedback.isPerfect && heard.isNotBlank()) {
                val (heardSpan, targetSpan) = PronunciationCoach.buildColoredDiff(heard, word.dutch)
                tvFeedbackDiff.text = ""
                tvFeedbackDiff.append(s("🎤 ", "🎤 "))
                tvFeedbackDiff.append(heardSpan)
                tvFeedbackDiff.append("\n${s("✅ ", "✅ ")}")
                tvFeedbackDiff.append(targetSpan)
                tvFeedbackDiff.visibility = View.VISIBLE
            } else {
                tvFeedbackDiff.visibility = View.GONE
            }

            // Подсказки по произношению
            layoutTips.removeAllViews()
            feedback.tips.forEach { tip ->
                val tv = android.widget.TextView(requireContext()).apply {
                    text = tip
                    textSize = 13f
                    setTextColor(ContextCompat.getColor(requireContext(), R.color.on_surface_variant))
                    setPadding(0, 6, 0, 6)
                }
                layoutTips.addView(tv)
            }

            // Подсказка: куда нажать дальше
            if (feedback.isPerfect) {
                val hint = android.widget.TextView(requireContext()).apply {
                    text = s("✨ Отлично! Нажми ▶ чтобы продолжить", "✨ Perfect! Press ▶ to continue")
                    textSize = 13f
                    setTextColor(ContextCompat.getColor(requireContext(), R.color.correct_green))
                    setPadding(0, 8, 0, 0)
                }
                layoutTips.addView(hint)
            }
        }

        // TTS: произносим правильно (медленно) если ошиблись
        if (!feedback.isPerfect) {
            lifecycleScope.launch {
                delay(800)
                tts?.setSpeechRate(0.6f)
                tts?.speak(word.dutch, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    private fun onError(msg: String) {
        isListening = false
        _binding?.apply {
            progressBar.visibility = View.GONE
            btnSpeak.text = "🎤 ${s("Говори!", "Speak!")}"
            btnSpeak.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.accent)
            cardFeedback.visibility = View.VISIBLE
            tvFeedbackScore.text = "⚠️"
            tvFeedbackMessage.text = msg
            tvFeedbackDiff.visibility = View.GONE
            layoutTips.removeAllViews()
        }
    }

    private fun createListener() = object : RecognitionListener {
        override fun onReadyForSpeech(p: Bundle?) {}
        override fun onBeginningOfSpeech() {}
        override fun onRmsChanged(r: Float) {}
        override fun onBufferReceived(b: ByteArray?) {}
        override fun onEndOfSpeech() {
            isListening = false
            _binding?.progressBar?.visibility = View.GONE
        }

        override fun onError(error: Int) {
            isListening = false
            val msg = when (error) {
                SpeechRecognizer.ERROR_NO_MATCH ->
                    s("Не распознано. Говори чётче и громче!", "Not recognized. Speak clearer and louder!")
                SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                    s("Тишина. Нажми кнопку и сразу говори!", "Silence detected. Press and speak immediately!")
                SpeechRecognizer.ERROR_NETWORK ->
                    s("Нет интернета. Распознавание речи требует сеть.", "No internet. Speech recognition needs network.")
                SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
                    s("Микрофон занят. Подожди секунду.", "Microphone busy. Wait a moment.")
                else ->
                    s("Ошибка $error. Попробуй ещё.", "Error $error. Try again.")
            }
            onError(msg)
        }

        override fun onResults(results: Bundle?) {
            isListening = false
            _binding?.progressBar?.visibility = View.GONE
            val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            val best = matches?.firstOrNull() ?: ""
            if (best.isNotBlank()) {
                showFeedback(best)
            } else {
                onError(s("Ничего не распознано. Попробуй ещё!", "Nothing recognized. Try again!"))
            }
        }

        override fun onPartialResults(partial: Bundle?) {
            val p = partial?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
            if (!p.isNullOrBlank()) {
                _binding?.tvFeedbackMessage?.text = s("Слышу: $p", "Hearing: $p")
                _binding?.cardFeedback?.visibility = View.VISIBLE
            }
        }

        override fun onEvent(e: Int, p: Bundle?) {}
    }

    override fun onDestroyView() {
        super.onDestroyView()
        speechRecognizer?.destroy()
        tts?.shutdown()
        _binding = null
    }
}
