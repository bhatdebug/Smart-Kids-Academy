package com.example.data.audio

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class SoundAndVoiceEngine(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private val scope = CoroutineScope(Dispatchers.Default)

    var voiceEnabled: Boolean = true
    var soundEffectsEnabled: Boolean = true
    var slowSpeech: Boolean = false

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext, this)
        }
    }

    override fun onInit(status: Int) {
        ttsReady = status == TextToSpeech.SUCCESS
        if (ttsReady) {
            tts?.language = Locale.US
            tts?.setPitch(1.08f)
        }
    }

    fun speak(text: String, languageTag: String = "en-US") {
        if (!voiceEnabled || text.isBlank() || !ttsReady) return
        val engine = tts ?: return
        runCatching {
            val requestedLocale = Locale.forLanguageTag(languageTag)
            val avail = engine.isLanguageAvailable(requestedLocale)
            if (avail >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = requestedLocale
            } else {
                engine.language = Locale.US
            }
            engine.setSpeechRate(if (slowSpeech) 0.72f else 0.94f)
            engine.setPitch(if (languageTag.startsWith("en")) 1.08f else 1.0f)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ska_${System.currentTimeMillis()}")
        }
    }

    fun stopSpeaking() {
        runCatching { tts?.stop() }
    }

    fun playCorrectChime() {
        if (!soundEffectsEnabled) return
        scope.launch {
            playToneSequence(
                listOf(
                    ToneGenerator.TONE_PROP_ACK to 90,
                    ToneGenerator.TONE_PROP_BEEP2 to 140
                )
            )
        }
    }

    fun playWrongBoop() {
        if (!soundEffectsEnabled) return
        scope.launch {
            playToneSequence(
                listOf(ToneGenerator.TONE_PROP_NACK to 160)
            )
        }
    }

    fun playTapPop() {
        if (!soundEffectsEnabled) return
        scope.launch {
            playToneSequence(
                listOf(ToneGenerator.TONE_PROP_BEEP to 45)
            )
        }
    }

    fun playCelebrationFanfare() {
        if (!soundEffectsEnabled) return
        scope.launch {
            playToneSequence(
                listOf(
                    ToneGenerator.TONE_DTMF_1 to 90,
                    ToneGenerator.TONE_DTMF_5 to 90,
                    ToneGenerator.TONE_DTMF_9 to 180
                )
            )
        }
    }

    private suspend fun playToneSequence(sequence: List<Pair<Int, Int>>) {
        var tg: ToneGenerator? = null
        try {
            tg = ToneGenerator(AudioManager.STREAM_MUSIC, 65)
            for ((tone, durationMs) in sequence) {
                tg.startTone(tone, durationMs)
                delay(durationMs + 30L)
            }
        } catch (_: Throwable) {
            // Audio device unavailable in headless/emulated audio environments
        } finally {
            runCatching { tg?.release() }
        }
    }

    fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
            tts = null
            ttsReady = false
        }
    }
}
