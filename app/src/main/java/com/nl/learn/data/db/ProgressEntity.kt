package com.nl.learn.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Прогресс пользователя по дням.
 */
@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey val date: String, // "2026-04-04"
    val wordsStudied: Int = 0,
    val correctAnswers: Int = 0,
    val wrongAnswers: Int = 0,
    val minutesStudied: Int = 0,
    val exercisesDone: Int = 0
)
