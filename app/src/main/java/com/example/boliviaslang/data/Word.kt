package com.example.boliviaslang.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Represents a typical Bolivian word or expression.
 *
 * `term` has a case-insensitive UNIQUE index: the database itself now refuses to store
 * the same word twice (e.g. "Chala" and "chala" are treated as the same entry), so
 * duplicates can no longer happen regardless of where the insert comes from (seed data,
 * sync, or the in-app "Add word" screen).
 */
@Entity(
    tableName = "words",
    indices = [Index(value = ["term"], unique = true)]
)
data class Word(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(collate = ColumnInfo.NOCASE)
    val term: String,               // e.g. "Chala" (kept in Spanish, it's the term being learned)
    val meaning: String,             // Meaning, in English
    val region: String,              // Bolivian region where it's most used
    val category: String,            // e.g. "Object", "Food", "Expression"
    val exampleSentence: String,     // Example sentence, in Spanish
    val exampleTranslation: String,  // English translation of the example
    val funFact: String = "",        // Optional fun fact
    val isFavorite: Boolean = false,
    val timesReviewed: Int = 0       // For flashcard mode (simple spaced repetition)
)
