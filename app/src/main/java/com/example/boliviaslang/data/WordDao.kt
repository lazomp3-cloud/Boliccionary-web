package com.example.boliviaslang.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {

    @Query("SELECT * FROM words ORDER BY term ASC")
    fun getAllWords(): Flow<List<Word>>

    // Predictive search: filters by term or meaning as the user types.
    @Query(
        """SELECT * FROM words 
           WHERE term LIKE '%' || :query || '%' 
              OR meaning LIKE '%' || :query || '%' 
           ORDER BY term ASC"""
    )
    fun searchWords(query: String): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE isFavorite = 1 ORDER BY term ASC")
    fun getFavorites(): Flow<List<Word>>

    @Query("SELECT * FROM words WHERE id = :id")
    suspend fun getWordById(id: Int): Word?

    // IGNORE (instead of REPLACE): if a word with the same term (case-insensitive)
    // already exists, the insert is silently skipped rather than duplicating or
    // overwriting the existing row's favorite/review state.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(words: List<Word>): List<Long>

    // Returns -1 if the word was a duplicate and got ignored, or the new row id otherwise.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertWord(word: Word): Long

    @Update
    suspend fun update(word: Word)

    @Query("SELECT COUNT(*) FROM words")
    suspend fun count(): Int

    @Query("SELECT term FROM words")
    suspend fun getAllTerms(): List<String>
}
