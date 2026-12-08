package io.github.museakheeyyy.muse.shared.playback

import io.github.museakheeyyy.muse.shared.model.RepeatMode
import kotlinx.serialization.Serializable

@Serializable
internal data class QueuePlaybackState(
    @Serializable(with = StoredQueueSnapshotSerializer::class)
    val queue: MusicQueueSnapshot,
    val positionMs: Long = 0L,
    val repeatMode: RepeatMode = RepeatMode.OFF,
    val queueTitle: String? = null,
    val radioSeedSongId: String? = null,
    val radioPlaylistId: String? = null,
    val radioParams: String? = null,
    val radioQueueFinite: Boolean = queue.displayedItems.size > 1,
    val revision: String? = null,
    val wasPlaying: Boolean = false,
)

@Serializable
internal data class QueuePositionCheckpoint(
    val revision: String,
    val positionMs: Long,
    val currentIndex: Int,
    val repeatMode: RepeatMode,
    val wasPlaying: Boolean = false,
)
