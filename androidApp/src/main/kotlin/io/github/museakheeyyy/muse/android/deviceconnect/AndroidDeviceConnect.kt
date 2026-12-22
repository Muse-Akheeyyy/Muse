/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package io.github.museakheeyyy.muse.android.deviceconnect

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.media3.common.Player
import io.github.museakheeyyy.muse.android.listentogether.AndroidListenTogetherManager
import io.github.museakheeyyy.muse.shared.deviceconnect.DcPlaybackAction
import io.github.museakheeyyy.muse.shared.deviceconnect.DcPlaybackCommand
import io.github.museakheeyyy.muse.shared.deviceconnect.DcPlaybackSnapshot
import io.github.museakheeyyy.muse.shared.deviceconnect.DcRepeatMode
import io.github.museakheeyyy.muse.shared.deviceconnect.DeviceConnectDeviceType
import io.github.museakheeyyy.muse.shared.deviceconnect.DeviceConnectManager
import io.github.museakheeyyy.muse.shared.deviceconnect.isDeviceConnectShareable
import io.github.museakheeyyy.muse.shared.model.SongItem
import io.github.museakheeyyy.muse.shared.playback.MusicQueueSnapshot

object AndroidDeviceConnect {
    val manager = DeviceConnectManager(localDeviceType = DeviceConnectDeviceType.ANDROID_PHONE)

    fun intercept(
        command: DcPlaybackCommand,
        expectedQueue: MusicQueueSnapshot? = null,
        requireActiveSession: Boolean = false,
    ): Boolean =
        manager.remote.intercept(command, expectedQueue = expectedQueue, requireActiveSession = requireActiveSession) ||
            (AndroidListenTogetherManager.isGuestPlaybackLocked && command.action != DcPlaybackAction.VOLUME)

    // A relative skip must never start playback on a paired default device.
    internal fun interceptPreviousEpisode(
        index: Int,
        queue: MusicQueueSnapshot,
    ): Boolean {
        val remote = manager.remote
        val session = remote.state.value.sessionId ?: return false
        return remote.intercept(
            DcPlaybackCommand(DcPlaybackAction.SELECT, index = index, expectedTrackRevision = remote.trackRevision),
            expectedSessionId = session,
            expectedQueue = queue,
        )
    }

    internal fun requiredLocalNetworkPermission(): String? = deviceConnectLocalNetworkPermission(Build.VERSION.SDK_INT)

    internal fun canUseLocalNetwork(context: Context): Boolean =
        requiredLocalNetworkPermission()?.let { permission ->
            ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
        } ?: true
}

@SuppressLint("InlinedApi")
internal fun deviceConnectLocalNetworkPermission(sdkInt: Int): String? =
    if (sdkInt >= Build.VERSION_CODES.CINNAMON_BUN) Manifest.permission.ACCESS_LOCAL_NETWORK else null

internal fun Int.toDeviceConnectRepeatMode(): DcRepeatMode =
    when (this) {
        Player.REPEAT_MODE_ONE -> DcRepeatMode.ONE
        Player.REPEAT_MODE_ALL -> DcRepeatMode.ALL
        else -> DcRepeatMode.OFF
    }

internal fun DcRepeatMode.toPlayerRepeatMode(): Int =
    when (this) {
        DcRepeatMode.ONE -> Player.REPEAT_MODE_ONE
        DcRepeatMode.ALL -> Player.REPEAT_MODE_ALL
        DcRepeatMode.OFF -> Player.REPEAT_MODE_OFF
    }

internal fun requiresDeviceConnectTrackReload(
    currentSongId: String?,
    currentResourceId: String?,
    previousQueue: MusicQueueSnapshot,
    snapshot: DcPlaybackSnapshot,
    appliedSessionId: String?,
    appliedTrackRevision: Long?,
    targetLoaded: Boolean = true,
): Boolean {
    val targetId =
        snapshot.playback.queue.displayedItems
            .getOrNull(snapshot.playback.queue.currentIndex)
            ?.id
    return !targetLoaded || currentResourceId == null || currentResourceId != targetId || currentSongId != targetId ||
        (appliedSessionId == snapshot.sessionId && appliedTrackRevision != snapshot.trackRevision) ||
        (
            appliedSessionId == null && previousQueue.displayedItems == snapshot.playback.queue.displayedItems &&
                previousQueue.currentIndex != snapshot.playback.queue.currentIndex
        )
}

internal fun canUseDeviceConnectTrack(
    song: SongItem,
    isFollowing: Boolean,
    requiresReload: Boolean,
): Boolean = song.isDeviceConnectShareable || (!isFollowing && !requiresReload)
