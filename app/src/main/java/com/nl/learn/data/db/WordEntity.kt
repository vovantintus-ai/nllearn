package com.nl.learn.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Слово для изучения.
 * dutch = нидерландское слово
 * russian = перевод на русский
 * example = пример предложения на нидерландском
 * exampleRu = перевод примера
 * topic = тема (магазин, дом, работа и т.д.)
 * level = уровень (A0, A1, A2)
 */
@Entity(tableName = "words")
data class WordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dutch: String,
    val russian: String,
    val example: String = "",
    val exampleRu: String = "",
    val topic: String = "general",
    val level: String = "A1",
    val pronunciation: String = "", // фонетика
    // Прогресс изучения (spaced repetition)
    val box: Int = 0,           // 0=новое, 1-5=уровень знания
    val nextReview: Long = 0,   // timestamp следующего повторения
    val timesCorrect: Int = 0,
    val timesWrong: Int = 0,
    val isFavorite: Boolean = false
)
