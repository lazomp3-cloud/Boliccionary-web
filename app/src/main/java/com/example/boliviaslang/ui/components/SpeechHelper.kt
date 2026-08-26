package com.example.boliviaslang.ui.components

import android.speech.tts.TextToSpeech
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

/**
 * Provides a lambda to read any text aloud (the example sentences), using Android's
 * native Text-to-Speech engine. No audio files required.
 *
 * Many devices don't ship with a Bolivia-specific Spanish voice pack (es-BO), which used
 * to make speech silently fail. This now tries es-BO first, then falls back to generic
 * Spanish (es), then to the device's default voice — so it always speaks something.
 */
@Composable
fun rememberSpeaker(): (String) -> Unit {
    val context = LocalContext.current
    val ttsRef = remember { mutableStateOf<TextToSpeech?>(null) }
    var isReady by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        lateinit var tts: TextToSpeech
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val bolivianResult = tts.setLanguage(Locale("es", "BO"))
                val usable = bolivianResult != TextToSpeech.LANG_MISSING_DATA &&
                    bolivianResult != TextToSpeech.LANG_NOT_SUPPORTED
                if (!usable) {
                    val genericSpanishResult = tts.setLanguage(Locale("es"))
                    val genericUsable = genericSpanishResult != TextToSpeech.LANG_MISSING_DATA &&
                        genericSpanishResult != TextToSpeech.LANG_NOT_SUPPORTED
                    if (!genericUsable) {
                        // Last resort: leave whatever default voice the engine already has.
                        tts.language = Locale.getDefault()
                    }
                }
                isReady = true
            }
        }
        ttsRef.value = tts
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    return { text ->
        if (isReady && text.isNotBlank()) {
            ttsRef.value?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "utterance_${text.hashCode()}")
        }
    }
}
