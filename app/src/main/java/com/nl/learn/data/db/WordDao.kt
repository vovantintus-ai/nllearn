package com.nl.learn.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(words: List<WordEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(word: WordEntity)

    @Update
    suspend fun update(word: WordEntity)

    // Все слова
    @Query("SELECT * FROM words ORDER BY topic, dutch")
    fun observeAll(): Flow<List<WordEntity>>

    // По теме
    @Query("SELECT * FROM words WHERE topic = :topic ORDER BY dutch")
    fun observeByTopic(topic: String): Flow<List<WordEntity>>

    // По теме (suspend для разовых запросов)
    @Query("SELECT * FROM words WHERE topic = :topic ORDER BY dutch")
    suspend fun getByTopic(topic: String): List<WordEntity>

    // Для повторения сейчас (box < 5 и время пришло)
    @Query("SELECT * FROM words WHERE box < 5 AND nextReview <= :now ORDER BY box ASC, nextReview ASC LIMIT :limit")
    suspend fun getDueForReview(now: Long, limit: Int = 20): List<WordEntity>

    // Новые слова (ещё не изучались)
    @Query("SELECT * FROM words WHERE box = 0 AND (:topic = '' OR topic = :topic) ORDER BY RANDOM() LIMIT :limit")
    suspend fun getNewWords(topic: String = "", limit: Int = 10): List<WordEntity>

    // Для карточек — смешанные (новые + на повторение)
    @Query("SELECT * FROM words WHERE (box = 0 OR nextReview <= :now) AND (:topic = '' OR topic = :topic) LIMIT :limit")
    suspend fun getFlashcards(now: Long, topic: String = "", limit: Int = 20): List<WordEntity>

    // Поиск
    @Query("SELECT * FROM words WHERE dutch LIKE '%' || :q || '%' OR russian LIKE '%' || :q || '%' LIMIT 50")
    suspend fun search(q: String): List<WordEntity>

    // Все темы
    @Query("SELECT DISTINCT topic FROM words ORDER BY topic")
    suspend fun getTopics(): List<String>

    // Статистика
    @Query("SELECT COUNT(*) FROM words")
    suspend fun totalCount(): Int

    @Query("SELECT COUNT(*) FROM words WHERE box >= 3")
    suspend fun learnedCount(): Int

    @Query("SELECT COUNT(*) FROM words WHERE box = 0")
    suspend fun newCount(): Int

    // Избранное
    @Query("SELECT * FROM words WHERE isFavorite = 1")
    fun observeFavorites(): Flow<List<WordEntity>>

    @Query("UPDATE words SET isFavorite = :fav WHERE id = :id")
    suspend fun setFavorite(id: Long, fav: Boolean)

    // Обновить прогресс после ответа
    @Query("UPDATE words SET box = :box, nextReview = :nextReview, timesCorrect = timesCorrect + :correct, timesWrong = timesWrong + :wrong WHERE id = :id")
    suspend fun updateProgress(id: Long, box: Int, nextReview: Long, correct: Int, wrong: Int)

    @Query("SELECT COUNT(*) FROM words WHERE topic = :topic")
    suspend fun countByTopic(topic: String): Int

    // Сброс прогресса (box → 0, nextReview → 0)
    @Query("UPDATE words SET box = 0, nextReview = 0, timesCorrect = 0, timesWrong = 0")
    suspend fun resetAllProgress()
}
