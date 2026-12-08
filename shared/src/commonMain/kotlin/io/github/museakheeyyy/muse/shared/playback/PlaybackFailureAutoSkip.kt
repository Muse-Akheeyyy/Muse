package io.github.museakheeyyy.muse.shared.playback

fun shouldSkipAfterPlaybackFailure(
    autoSkipNextOnError: Boolean,
    wantsPlayback: Boolean,
    networkConnected: Boolean,
    repeatOne: Boolean,
    category: PlaybackFailureCategory,
    originalCategory: PlaybackFailureCategory = category,
): Boolean =
    autoSkipNextOnError && wantsPlayback && networkConnected && !repeatOne &&
        !PlaybackNetworkRecovery.handles(category) && !PlaybackNetworkRecovery.handles(originalCategory)
