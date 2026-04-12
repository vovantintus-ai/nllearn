package com.nl.learn.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentSettingsBinding
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private lateinit var prefs: UserPrefs

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = UserPrefs(requireContext())
        loadSettings()
        setupListeners()
    }

    private fun s(ru: String, en: String) = if (prefs.language == "en") en else ru

    private fun loadSettings() {
        _binding?.apply {
            // Language
            val isEn = prefs.language == "en"
            btnLangRu.isSelected = !isEn
            btnLangEn.isSelected = isEn
            updateLangButtons(!isEn)

            // Daily goal
            seekerDailyGoal.value = prefs.dailyGoal.toFloat()
            tvDailyGoalValue.text = "${prefs.dailyGoal}"

            // TTS speed
            seekerTtsSpeed.value = (prefs.ttsSpeechRate * 100).toInt().toFloat()
            tvTtsSpeedValue.text = "${(prefs.ttsSpeechRate * 100).toInt()}%"

            // Titles
            tvSettingsTitle.text = s("Настройки", "Settings")
            tvLangLabel.text = s("Язык интерфейса", "Interface language")
            tvGoalLabel.text = s("Цель в день (слов)", "Daily goal (words)")
            tvSpeedLabel.text = s("Скорость TTS", "TTS speed")
            btnResetProgress.text = s("⚠️ Сбросить прогресс", "⚠️ Reset progress")
        }
    }

    private fun updateLangButtons(isRu: Boolean) {
        _binding?.apply {
            btnLangRu.alpha = if (isRu) 1f else 0.5f
            btnLangEn.alpha = if (isRu) 0.5f else 1f
        }
    }

    private fun setupListeners() {
        binding.btnLangRu.setOnClickListener {
            prefs.language = "ru"
            updateLangButtons(true)
            restartApp()
        }

        binding.btnLangEn.setOnClickListener {
            prefs.language = "en"
            updateLangButtons(false)
            restartApp()
        }

        binding.seekerDailyGoal.addOnChangeListener { _, value, fromUser ->
            if (fromUser) {
                prefs.dailyGoal = value.toInt()
                binding.tvDailyGoalValue.text = "${value.toInt()}"
            }
        }

        binding.seekerTtsSpeed.addOnChangeListener { _, value, fromUser ->
            if (fromUser) {
                prefs.ttsSpeechRate = value / 100f
                binding.tvTtsSpeedValue.text = "${value.toInt()}%"
            }
        }

        binding.btnResetProgress.setOnClickListener {
            val msg = s("Сбросить весь прогресс? Слова останутся, но прогресс обучения обнулится.",
                        "Reset all progress? Words remain but learning progress will be cleared.")
            AlertDialog.Builder(requireContext())
                .setTitle(s("Подтверждение", "Confirm"))
                .setMessage(msg)
                .setPositiveButton(s("Сбросить", "Reset")) { _, _ ->
                    lifecycleScope.launch {
                        val db = AppDatabase.get(requireContext())
                        db.wordDao().resetAllProgress()
                        db.progressDao().clearAll()
                        prefs.streak = 0
                    }
                }
                .setNegativeButton(s("Отмена", "Cancel"), null)
                .show()
        }
    }

    private fun restartApp() {
        activity?.recreate()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
