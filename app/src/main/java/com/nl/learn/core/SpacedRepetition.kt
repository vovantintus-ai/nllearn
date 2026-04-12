package com.nl.learn.core

/**
 * Алгоритм интервального повторения (Leitner box system).
 * Box 0 = новое слово
 * Box 1 = повторить через 1 день
 * Box 2 = повторить через 3 дня
 * Box 3 = повторить через 7 дней
 * Box 4 = повторить через 14 дней
 * Box 5 = выучено (повторить через 30 дней)
 */
object SpacedRepetition {

    private val INTERVALS_DAYS = intArrayOf(0, 1, 3, 7, 14, 30)

    /**
     * Вычисляет следующий box и время повторения.
     * @param currentBox текущий box (0-5)
     * @param wasCorrect был ли ответ правильным
     * @return Pair(новый box, timestamp следующего повторения)
     */
    fun next(currentBox: Int, wasCorrect: Boolean): Pair<Int, Long> {
        val newBox = if (wasCorrect) {
            minOf(currentBox + 1, 5)
        } else {
            maxOf(currentBox - 1, 0)
        }
        val daysUntilNext = INTERVALS_DAYS[newBox]
        val nextReview = System.currentTimeMillis() + daysUntilNext * 24 * 3600 * 1000L
        return Pair(newBox, nextReview)
    }

    /**
     * Слово готово к повторению сейчас?
     */
    fun isDue(box: Int, nextReview: Long): Boolean {
        if (box >= 5) return false // выучено
        return System.currentTimeMillis() >= nextReview
    }

    /**
     * Описание уровня знания
     */
    fun levelName(box: Int): String = when (box) {
        0 -> "Новое"
        1 -> "Изучается"
        2 -> "Знакомо"
        3 -> "Хорошо знаю"
        4 -> "Почти выучено"
        5 -> "Выучено ✓"
        else -> "Неизвестно"
    }

    /**
     * Процент выученности (0-100)
     */
    fun progressPercent(box: Int): Int = (box * 100) / 5
}
