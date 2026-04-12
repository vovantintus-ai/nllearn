package com.nl.learn.ui.progress

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nl.learn.R
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.FragmentProgressBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class ProgressFragment : Fragment() {

    private var _binding: FragmentProgressBinding? = null
    private val binding get() = _binding!!
    private lateinit var prefs: UserPrefs

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = UserPrefs(requireContext())
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        prefs.checkAndResetDailyLessons(today)
        loadProgress()
    }

    private fun s(ru: String, en: String) = if (prefs.language == "en") en else ru

    private fun loadProgress() {
        val db = AppDatabase.get(requireContext())

        lifecycleScope.launch {
            val total = db.wordDao().totalCount()
            val learned = db.wordDao().learnedCount()
            val newWords = db.wordDao().newCount()
            val activeDays = db.progressDao().activeDaysCount() ?: 0
            val totalStudied = db.progressDao().totalWordsStudied() ?: 0
            val last7 = db.progressDao().getLast7Days()

            val correctTotal = last7.sumOf { it.correctAnswers }
            val wrongTotal = last7.sumOf { it.wrongAnswers }
            val accuracy = if (correctTotal + wrongTotal > 0) {
                (correctTotal * 100) / (correctTotal + wrongTotal)
            } else 0

            _binding?.apply {
                tvStreak.text = "${s("🔥 Серия:", "🔥 Streak:")} ${prefs.streak} ${s("дней", "days")}"
                tvActiveDays.text = "${s("📅 Активных дней:", "📅 Active days:")} $activeDays"
                tvTotalWords.text = "${s("📚 Всего слов:", "📚 Total words:")} $total"
                tvLearned.text = "${s("✅ Выучено:", "✅ Learned:")} $learned"
                tvInProgress.text = "${s("🔄 Изучается:", "🔄 In progress:")} ${total - learned - newWords}"
                tvNew.text = "${s("🆕 Новых:", "🆕 New:")} $newWords"
                tvTotalStudied.text = "${s("👁 Изучено раз:", "👁 Total studied:")} $totalStudied"
                tvAccuracy.text = "${s("🎯 Точность (7 дней):", "🎯 Accuracy (7d):")} $accuracy%"
                progressLearned.max = total.coerceAtLeast(1)
                progressLearned.progress = learned

                // Уроки
                tvLessonsTotal.text = "${s("🎓 Уроков всего:", "🎓 Total lessons:")} ${prefs.totalLessons}"
                tvLessonsToday.text = "${s("📖 Уроков сегодня:", "📖 Today's lessons:")} ${prefs.lessonsToday}"

                // Уровень A
                tvCurrentLevel.text = when {
                    learned < 100 -> s("🏆 Уровень: A0 (начинающий)", "🏆 Level: A0 (beginner)")
                    learned < 300 -> s("🏆 Уровень: A1 (элементарный)", "🏆 Level: A1 (elementary)")
                    learned < 600 -> s("🏆 Уровень: A2 — цель inburgering!", "🏆 Level: A2 — inburgering goal!")
                    else -> s("🏆 Уровень: B1+ (продвинутый)", "🏆 Level: B1+ (advanced)")
                }

                // Последние 7 дней
                val sb = StringBuilder()
                last7.reversed().forEach { p ->
                    sb.append("${p.date}: ${p.wordsStudied} ${s("слов", "words")}, ${p.correctAnswers}✅ ${p.wrongAnswers}❌\n")
                }
                tvLast7Days.text = if (sb.isNotEmpty()) sb.toString().trimEnd() else s("Нет данных за 7 дней", "No data for 7 days")
            }

            // Строим календарь
            buildCalendar(db)
        }
    }

    private suspend fun buildCalendar(db: AppDatabase) {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val today = sdf.format(Date())

        // Получаем все даты с прогрессом
        val last30 = db.progressDao().getLast30Days()
        val studiedDates = last30.map { it.date }.toSet()

        val cal = Calendar.getInstance()
        // Идём назад на 5 недель
        cal.add(Calendar.DAY_OF_YEAR, -(cal.get(Calendar.DAY_OF_WEEK) - Calendar.MONDAY + 35))

        _binding?.calendarGrid?.removeAllViews()

        // Заголовки дней
        val dayNames = if (prefs.language == "en")
            listOf("Mo", "Tu", "We", "Th", "Fr", "Sa", "Su")
        else
            listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")

        dayNames.forEach { name ->
            _binding?.calendarGrid?.addView(makeDayLabel(name))
        }

        // 5 недель = 35 дней
        repeat(35) {
            val dateStr = sdf.format(cal.time)
            val isFuture = dateStr > today
            val isToday = dateStr == today
            val studied = studiedDates.contains(dateStr)
            val dayNum = cal.get(Calendar.DAY_OF_MONTH)

            _binding?.calendarGrid?.addView(makeDayCell(dayNum, studied, isToday, isFuture))
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }
    }

    private fun makeDayLabel(text: String): TextView {
        return TextView(requireContext()).apply {
            this.text = text
            textSize = 11f
            gravity = Gravity.CENTER
            setTextColor(ContextCompat.getColor(requireContext(), R.color.on_surface_variant))
            val size = dpToPx(36)
            layoutParams = LinearLayout.LayoutParams(size, size)
        }
    }

    private fun makeDayCell(day: Int, studied: Boolean, isToday: Boolean, isFuture: Boolean): TextView {
        val size = dpToPx(36)
        val tv = TextView(requireContext()).apply {
            text = "$day"
            textSize = 12f
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(size, size).apply {
                setMargins(2, 2, 2, 2)
            }
        }

        val circle = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
        }

        when {
            isToday -> {
                circle.setColor(ContextCompat.getColor(requireContext(), R.color.accent))
                tv.setTextColor(Color.WHITE)
                tv.setTypeface(null, android.graphics.Typeface.BOLD)
            }
            isFuture -> {
                circle.setColor(Color.TRANSPARENT)
                tv.setTextColor(ContextCompat.getColor(requireContext(), R.color.surface_variant))
            }
            studied -> {
                circle.setColor(Color.parseColor("#1B5E20"))  // correct_green dark
                tv.setTextColor(Color.WHITE)
            }
            else -> {
                circle.setColor(Color.parseColor("#B71C1C"))  // wrong_red dark
                tv.setTextColor(Color.parseColor("#EF9A9A"))
            }
        }

        tv.background = circle
        return tv
    }

    private fun dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
