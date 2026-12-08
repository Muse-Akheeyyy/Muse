package io.github.museakheeyyy.muse.shared.youtube.playback

interface PageBoundPoTokenJavaScriptRuntime {
    val available: Boolean

    suspend fun evaluate(script: String): String

    suspend fun reset()
}
