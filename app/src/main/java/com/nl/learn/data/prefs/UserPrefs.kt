package com.nl.learn.data.prefs

import android.content.Context

/**
 * Настройки пользователя и прогресс.
 */
class UserPrefs(context: Context) {

    private val prefs = context.getSharedPreferences("nl_learn_prefs", Context.MODE_PRIVATE)

    // Стрик (дней подряд занятий)
    var streak: Int
        get() = prefs.getInt("streak", 0)
        set(v) = prefs.edit().putInt("streak", v).apply()

    var lastStudyDate: String
        get() = prefs.getString("last_study_date", "") ?: ""
        set(v) = prefs.edit().putString("last_study_date", v).apply()

    // Напоминание
    var reminderEnabled: Boolean
        get() = prefs.getBoolean("reminder_enabled", true)
        set(v) = prefs.edit().putBoolean("reminder_enabled", v).apply()

    var reminderHour: Int
        get() = prefs.getInt("reminder_hour", 19)
        set(v) = prefs.edit().putInt("reminder_hour", v).apply()

    var reminderMinute: Int
        get() = prefs.getInt("reminder_minute", 0)
        set(v) = prefs.edit().putInt("reminder_minute", v).apply()

    // Цель — слов в день
    var dailyGoal: Int
        get() = prefs.getInt("daily_goal", 10)
        set(v) = prefs.edit().putInt("daily_goal", v).apply()

    // Онбординг
    var onboardingDone: Boolean
        get() = prefs.getBoolean("onboarding_done", false)
        set(v) = prefs.edit().putBoolean("onboarding_done", v).apply()

    // База слов загружена
    var wordsLoaded: Boolean
        get() = prefs.getBoolean("words_loaded", false)
        set(v) = prefs.edit().putBoolean("words_loaded", v).apply()

    // Звуковые эффекты
    var soundEnabled: Boolean
        get() = prefs.getBoolean("sound_enabled", true)
        set(v) = prefs.edit().putBoolean("sound_enabled", v).apply()

    // TTS скорость
    var ttsSpeechRate: Float
        get() = prefs.getFloat("tts_rate", 0.85f)
        set(v) = prefs.edit().putFloat("tts_rate", v).apply()

    // Язык интерфейса: "ru" или "en"
    var language: String
        get() = prefs.getString("language", "ru") ?: "ru"
        set(v) = prefs.edit().putString("language", v).apply()

    // Счётчик уроков (всего)
    var totalLessons: Int
        get() = prefs.getInt("total_lessons", 0)
        set(v) = prefs.edit().putInt("total_lessons", v).apply()

    // Уроков сегодня
    var lessonsToday: Int
        get() = prefs.getInt("lessons_today", 0)
        set(v) = prefs.edit().putInt("lessons_today", v).apply()

    // Дата для сброса lessonsToday
    var lessonsTodayDate: String
        get() = prefs.getString("lessons_today_date", "") ?: ""
        set(v) = prefs.edit().putString("lessons_today_date", v).apply()

    fun checkAndResetDailyLessons(today: String) {
        if (lessonsTodayDate != today) {
            lessonsToday = 0
            lessonsTodayDate = today
        }
    }
}
