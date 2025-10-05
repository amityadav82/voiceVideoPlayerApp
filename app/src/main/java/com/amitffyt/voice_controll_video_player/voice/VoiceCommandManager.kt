//package com.amitffyt.voice_controll_video_player.voice
//
//
//import android.content.Context
//import android.os.Bundle
//import android.os.Handler
//import android.os.Looper
//import android.speech.RecognitionListener
//import android.speech.RecognizerIntent
//import android.speech.SpeechRecognizer
//import java.util.Locale
//
//class VoiceCommandManager(
//    private val context: Context,
//    private val onCommand: (String) -> Unit
//) {
//
//    private val speechRecognizer: SpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
//    private val intent = android.content.Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
//        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
//        putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
//        putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
//        putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
//        putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)  // reduce CPU load
//    }
//
//    private val handler = Handler(Looper.getMainLooper())
//
//    init {
//        speechRecognizer.setRecognitionListener(object : RecognitionListener {
//            override fun onReadyForSpeech(params: Bundle?) {}
//            override fun onBeginningOfSpeech() {}
//            override fun onRmsChanged(rmsdB: Float) {}
//            override fun onBufferReceived(buffer: ByteArray?) {}
//            override fun onEndOfSpeech() {}
//
//            override fun onError(error: Int) {
//                // Restart listening after small delay
//                handler.postDelayed({ startListening() }, 500)
//            }
//
//            override fun onResults(results: Bundle?) {
//                results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
//                    ?.firstOrNull()
//                    ?.let {
//                        onCommand(it.lowercase(Locale.getDefault()))
//                    }
//                // Restart listening immediately after getting results
//                handler.postDelayed({ startListening() }, 300)
//            }
//
//            override fun onPartialResults(partialResults: Bundle?) {
//                // Optional: detect partial speech and trigger commands faster
//                partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
//                    ?.firstOrNull()
//                    ?.let {
//                        onCommand(it.lowercase(Locale.getDefault()))
//                    }
//            }
//
//            override fun onEvent(eventType: Int, params: Bundle?) {}
//        })
//    }
//
//    fun startListening() {
//        try {
//            speechRecognizer.startListening(intent)
//        } catch (e: Exception) {
//            // In case startListening fails, retry after small delay
//            handler.postDelayed({ startListening() }, 500)
//        }
//    }
//
//    fun stopListening() {
//        speechRecognizer.stopListening()
//        speechRecognizer.cancel()
//    }
//
//    fun release() {
//        speechRecognizer.destroy()
//    }
//}
