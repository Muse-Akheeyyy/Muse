package io.github.museakheeyyy.muse.shared.storage

import io.github.museakheeyyy.muse.shared.db.entities.CachedAudioEntity
import io.github.museakheeyyy.muse.shared.db.entities.KIND_DOWNLOAD
import io.ktor.http.URLProtocol
import io.ktor.http.Url
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable

private val unsafeFileIdRegex = Regex("[^A-Za-z0-9._-]")

internal const val IOS_QUARANTINED_DOWNLOAD_LOCATION = "IOS_APPLICATION_SUPPORT_QUARANTINED"

internal fun isQuarantinedDownload(entry: CachedAudioEntity): Boolean =
    entry.kind == KIND_DOWNLOAD && entry.cacheLocation == IOS_QUARANTINED_DOWNLOAD_LOCATION

internal fun isAvailableDownload(entry: CachedAudioEntity): Boolean = entry.kind == KIND_DOWNLOAD && !isQuarantinedDownload(entry)

internal fun isAvailableCachedAudio(entry: CachedAudioEntity): Boolean = !isQuarantinedDownload(entry)

internal fun shouldRetainAudioFile(
    entry: CachedAudioEntity,
    fileIsValid: Boolean,
): Boolean = isQuarantinedDownload(entry) || fileIsValid

internal suspend fun <T> replaceAudioAfterCommit(
    previousPath: String?,
    commit: suspend () -> Pair<String, T>,
    deleteFile: (String) -> Unit,
): T =
    withContext(NonCancellable) {
        val (publishedPath, result) = commit()
        if (previousPath != null && previousPath != publishedPath) deleteFile(previousPath)
        result
    }

internal fun canWriteAudioChunk(
    writtenBytes: Long,
    chunkBytes: Long,
    availableBytes: Long,
    reservedBytes: Long,
): Boolean {
    if (writtenBytes < 0L || chunkBytes <= 0L || availableBytes < 0L || reservedBytes < 0L) return false
    val writableBytes = (availableBytes - reservedBytes).coerceAtLeast(0L)
    return writtenBytes <= writableBytes && chunkBytes <= writableBytes - writtenBytes
}

internal fun isCompleteAudioDownload(
    downloadedBytes: Long,
    expectedBytes: Long?,
): Boolean = downloadedBytes >= MINIMUM_AUDIO_BYTES && (expectedBytes == null || expectedBytes == downloadedBytes)

internal fun isTrustedAudioDownloadUrl(value: String): Boolean {
    val url = runCatching { Url(value) }.getOrNull() ?: return false
    return url.protocol == URLProtocol.HTTPS && url.port == 443 && url.user == null && url.password == null &&
        (
            url.host == "googlevideo.com" || url.host.endsWith(".googlevideo.com") ||
                url.host == "youtube.com" || url.host.endsWith(".youtube.com")
        ) &&
        url.encodedPath == "/videoplayback"
}

internal fun canFollowAudioDownloadRedirect(
    redirectCount: Int,
    targetUrl: String,
): Boolean = redirectCount in 0 until MAX_AUDIO_DOWNLOAD_REDIRECTS && isTrustedAudioDownloadUrl(targetUrl)

@Serializable
internal enum class AudioDownloadState {
    QUEUED,
    RUNNING,
    PAUSED,
    FAILED,
    COMPLETED,
    CANCELLED,
}

internal const val MAX_AUDIO_DOWNLOAD_REDIRECTS = 5
internal const val MINIMUM_AUDIO_BYTES = 1_024L
