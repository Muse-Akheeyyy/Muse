package io.github.museakheeyyy.muse.android.playback

import io.github.museakheeyyy.muse.shared.model.SongItem
import io.github.museakheeyyy.muse.shared.playback.PlaybackErrorContext
import io.github.museakheeyyy.muse.shared.playback.SentryPlaybackErrorReporter
import io.github.museakheeyyy.muse.shared.utils.isCrashReportingAvailable
import io.github.museakheeyyy.muse.shared.youtube.playback.PlaybackResource

internal object PlaybackErrorReporter {
    private var lastPlaybackBreadcrumbKey: String? = null

    fun setActivePlayback(
        song: SongItem,
        resource: PlaybackResource,
    ) {
        if (!isCrashReportingAvailable()) return
        val breadcrumbKey = "${song.id}:${resource.clientName}:${resource.profileId}:${resource.itag}"
        val recordBreadcrumb = lastPlaybackBreadcrumbKey != breadcrumbKey
        lastPlaybackBreadcrumbKey = breadcrumbKey
        SentryPlaybackErrorReporter.setActivePlayback(song, resource, recordBreadcrumb)
    }

    fun clearActivePlayback() {
        lastPlaybackBreadcrumbKey = null
        if (!isCrashReportingAvailable()) return
        SentryPlaybackErrorReporter.clearActivePlayback()
    }

    fun report(
        error: Throwable,
        context: PlaybackErrorContext,
    ) {
        if (!isCrashReportingAvailable()) return
        SentryPlaybackErrorReporter.report(
            error,
            context,
            tags =
                buildMap {
                    // The shared reporter cannot read the HTTP status and stuck-player errors that Media3 wraps.
                    put("playback.category", error.media3PlaybackFailureCategory().name)
                    context.sourceName?.let { put("playback.source", it) }
                    context.retryCount?.let { put("playback.retry_count", it.toString()) }
                },
        )
    }
}
