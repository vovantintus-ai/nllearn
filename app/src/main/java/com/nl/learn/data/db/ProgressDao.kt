package com.nl.learn.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(progress: ProgressEntity)

    @Query("SELECT * FROM progress WHERE date = :date")
    suspend fun getByDate(date: String): ProgressEntity?

    @Query("SELECT * FROM progress ORDER BY date DESC LIMIT 30")
    fun observeRecent(): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM progress ORDER BY date DESC LIMIT 7")
    suspend fun getLast7Days(): List<ProgressEntity>

    @Query("SELECT * FROM progress ORDER BY date DESC LIMIT 30")
    suspend fun getLast30Days(): List<ProgressEntity>

    @Query("SELECT SUM(wordsStudied) FROM progress")
    suspend fun totalWordsStudied(): Int?

    @Query("SELECT COUNT(*) FROM progress WHERE wordsStudied > 0")
    suspend fun activeDaysCount(): Int?

    // Обновить сегодняшний прогресс
    @Query("DELETE FROM progress")
    suspend fun clearAll()

    @Query("""
        INSERT INTO progress (date, wordsStudied, correctAnswers, wrongAnswers, minutesStudied, exercisesDone)
        VALUES (:date, :words, :correct, :wrong, :minutes, :exercises)
        ON CONFLICT(date) DO UPDATE SET
            wordsStudied = wordsStudied + :words,
            correctAnswers = correctAnswers + :correct,
            wrongAnswers = wrongAnswers + :wrong,
            minutesStudied = minutesStudied + :minutes,
            exercisesDone = exercisesDone + :exercises
    """)
    suspend fun addProgress(date: String, words: Int = 0, correct: Int = 0, wrong: Int = 0, minutes: Int = 0, exercises: Int = 0)
}
