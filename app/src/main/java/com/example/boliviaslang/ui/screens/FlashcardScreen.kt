package com.example.boliviaslang.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.boliviaslang.data.Word
import com.example.boliviaslang.ui.components.FlashcardComponent
import com.example.boliviaslang.ui.components.rememberSpeaker
import com.example.boliviaslang.viewmodel.WordViewModel

/** Picks a random word, avoiding an immediate repeat of [exclude] when possible. */
private fun pickRandom(words: List<Word>, exclude: Word?): Word {
    if (words.size <= 1) return words.first()
    var candidate: Word
    do {
        candidate = words.random()
    } while (candidate.id == exclude?.id)
    return candidate
}

@Composable
fun FlashcardScreen(viewModel: WordViewModel) {
    val allWords by viewModel.allWords.collectAsState()
    var currentWord by remember { mutableStateOf<Word?>(null) }
    var reviewedCount by remember { mutableIntStateOf(0) }
    val speak = rememberSpeaker()

    // Pick a first random word as soon as the words are loaded.
    LaunchedEffect(allWords) {
        if (currentWord == null && allWords.isNotEmpty()) {
            currentWord = allWords.random()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Flashcard Mode", style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "Tap the card to reveal the meaning, tap again for a new random word",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(24.dp))

        val word = currentWord
        if (word == null) {
            CircularProgressIndicator()
        } else {
            // Deck-of-cards visual: two faint, slightly rotated cards stacked behind the
            // active one, so it always reads as "a deck", not a single floating card.
            Box(contentAlignment = Alignment.Center) {
                Box(
                    Modifier
                        .fillMaxWidth(0.93f)
                        .height(342.dp)
                        .graphicsLayer { rotationZ = -6f; translationY = 16f }
                        .clip(MaterialTheme.shapes.extraLarge)
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                )
                Box(
                    Modifier
                        .fillMaxWidth(0.965f)
                        .height(351.dp)
                        .graphicsLayer { rotationZ = 4f; translationY = 9f }
                        .clip(MaterialTheme.shapes.extraLarge)
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
                )

                AnimatedContent(
                    targetState = word,
                    transitionSpec = {
                        (slideInHorizontally(tween(320)) { fullWidth -> fullWidth } +
                            fadeIn(tween(220)) + scaleIn(initialScale = 0.92f, animationSpec = tween(320)))
                            .togetherWith(
                                slideOutHorizontally(tween(320)) { fullWidth -> -fullWidth / 4 } +
                                    fadeOut(tween(180))
                            )
                    },
                    label = "flashcardDeckTransition"
                ) { animatedWord ->
                    FlashcardComponent(
                        word = animatedWord,
                        onPlaySound = { speak(animatedWord.exampleSentence) },
                        onAdvance = {
                            viewModel.markReviewed(animatedWord)
                            reviewedCount++
                            currentWord = pickRandom(allWords, animatedWord)
                        }
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            Text(
                text = "Cards seen this session: $reviewedCount",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
