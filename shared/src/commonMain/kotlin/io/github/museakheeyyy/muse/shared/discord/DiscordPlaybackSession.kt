package io.github.museakheeyyy.muse.shared.discord

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private val mutableDiscordSettingsVisible = MutableStateFlow(false)
internal val discordSettingsVisible: StateFlow<Boolean> = mutableDiscordSettingsVisible.asStateFlow()

internal fun setDiscordSettingsVisible(visible: Boolean) {
    mutableDiscordSettingsVisible.value = visible
}

internal data class DiscordPlaybackUpdate(
    val keepConnected: Boolean,
    val songId: String?,
    val activity: DiscordActivity?,
    val isPlaying: Boolean = false,
    val isLoading: Boolean = false,
)
