package com.example.boliviaslang.data

import kotlinx.coroutines.flow.Flow

class WordRepository(private val wordDao: WordDao) {

    val allWords: Flow<List<Word>> = wordDao.getAllWords()
    val favoriteWords: Flow<List<Word>> = wordDao.getFavorites()

    fun search(query: String): Flow<List<Word>> = wordDao.searchWords(query)

    suspend fun toggleFavorite(word: Word) {
        wordDao.update(word.copy(isFavorite = !word.isFavorite))
    }

    suspend fun markReviewed(word: Word) {
        wordDao.update(word.copy(timesReviewed = word.timesReviewed + 1))
    }

    suspend fun addWord(word: Word): Boolean {
        val newId = wordDao.insertWord(word)
        return newId != -1L
    }

    /**
     * Compares the built-in sample words against what's already in the user's phone,
     * and inserts only the ones that are missing. This way, when we add more words to
     * the code and the user updates the app, new words show up automatically without
     * wiping their favorites or the words they added themselves.
     */
    suspend fun syncSampleWords(sampleWords: List<Word>) {
        val existingTerms = wordDao.getAllTerms().map { it.trim().lowercase() }.toSet()
        val missing = sampleWords.filter { it.term.trim().lowercase() !in existingTerms }
        if (missing.isNotEmpty()) {
            wordDao.insertAll(missing)
        }
    }
}
