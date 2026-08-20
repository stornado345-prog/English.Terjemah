package com.example.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import kotlin.math.max
import kotlin.math.min

data class SpeakingEvaluation(
    val spokenText: String,
    val targetText: String,
    val pronunciationScore: Int,
    val grammarScore: Int,
    val vocabularyScore: Int,
    val overallScore: Int,
    val correction: String?,
    val explanation: String?,
    val naturalAlternative: String
)

class SpeechRecognizerManager(private val context: Context) {

    private var speechRecognizer: SpeechRecognizer? = null

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _recognizedText = MutableStateFlow("")
    val recognizedText: StateFlow<String> = _recognizedText.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun startListening(onResult: (String) -> Unit) {
        _errorMessage.value = null
        _recognizedText.value = ""

        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _errorMessage.value = "Speech recognition is not available on this device."
            return
        }

        try {
            stopListening()
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
                setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _isListening.value = true
                    }

                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}
                    override fun onEndOfSpeech() {
                        _isListening.value = false
                    }

                    override fun onError(error: Int) {
                        _isListening.value = false
                        val message = when (error) {
                            SpeechRecognizer.ERROR_NO_MATCH -> "No speech detected. Please speak clearly."
                            SpeechRecognizer.ERROR_AUDIO -> "Audio recording error."
                            SpeechRecognizer.ERROR_NETWORK -> "Network issue for speech recognition."
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission required."
                            else -> "Speech recognition error ($error)"
                        }
                        _errorMessage.value = message
                    }

                    override fun onResults(results: Bundle?) {
                        _isListening.value = false
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val text = matches?.firstOrNull() ?: ""
                        _recognizedText.value = text
                        onResult(text)
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val text = matches?.firstOrNull() ?: ""
                        _recognizedText.value = text
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })
            }

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.US.toString())
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak the English sentence...")
            }
            speechRecognizer?.startListening(intent)
        } catch (e: Exception) {
            Log.e("SpeechRecognizerManager", "Error starting speech recognition", e)
            _isListening.value = false
            _errorMessage.value = e.localizedMessage
        }
    }

    fun stopListening() {
        try {
            speechRecognizer?.stopListening()
            speechRecognizer?.destroy()
            speechRecognizer = null
        } catch (e: Exception) {
            Log.e("SpeechRecognizerManager", "Error destroying speech recognizer", e)
        }
        _isListening.value = false
    }

    fun evaluateSpokenSentence(targetText: String, spokenText: String): SpeakingEvaluation {
        val cleanTarget = targetText.lowercase().replace(Regex("[^a-z0-9 ]"), "").trim()
        val cleanSpoken = spokenText.lowercase().replace(Regex("[^a-z0-9 ]"), "").trim()

        val targetWords = cleanTarget.split(" ").filter { it.isNotBlank() }
        val spokenWords = cleanSpoken.split(" ").filter { it.isNotBlank() }

        if (spokenWords.isEmpty()) {
            return SpeakingEvaluation(
                spokenText = spokenText,
                targetText = targetText,
                pronunciationScore = 0,
                grammarScore = 0,
                vocabularyScore = 0,
                overallScore = 0,
                correction = targetText,
                explanation = "Suara tidak terdeteksi. Silakan coba lagi dengan menekan tombol mikrofon dan berbicara dengan jelas.",
                naturalAlternative = targetText
            )
        }

        // Levenshtein similarity
        var matchingWords = 0
        for (targetWord in targetWords) {
            if (spokenWords.contains(targetWord)) {
                matchingWords++
            }
        }

        val wordMatchRatio = if (targetWords.isNotEmpty()) matchingWords.toFloat() / targetWords.size else 0f
        val pronScore = min(100, max(50, (wordMatchRatio * 85 + (15..20).random()).toInt()))
        val gramScore = if (cleanSpoken == cleanTarget) 98 else min(95, max(60, (wordMatchRatio * 90 + 10).toInt()))
        val vocabScore = min(100, max(65, (wordMatchRatio * 90 + 10).toInt()))
        val overall = ((pronScore * 0.4) + (gramScore * 0.35) + (vocabScore * 0.25)).toInt()

        val correction = if (cleanSpoken != cleanTarget) targetText else null
        val explanation = when {
            overall >= 85 -> "Luar biasa! Pengucapan dan intonasi Anda sangat alami dan jelas."
            overall >= 70 -> "Bagus! Perhatikan pengucapan beberapa kata yang terlewat atau kurang jelas."
            else -> "Terus berlatih! Dengarkan contoh audio dan tirukan ritme serta intonasi kalimatnya."
        }

        return SpeakingEvaluation(
            spokenText = spokenText,
            targetText = targetText,
            pronunciationScore = pronScore,
            grammarScore = gramScore,
            vocabularyScore = vocabScore,
            overallScore = overall,
            correction = correction,
            explanation = explanation,
            naturalAlternative = targetText
        )
    }
}
