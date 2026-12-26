package io.github.museakheeyyy.muse.shared.ui.menu

import androidx.compose.runtime.Composable
import io.github.museakheeyyy.muse.shared.playback.automix.Automix
import io.github.museakheeyyy.muse.shared.settings.MixedPlaylists
import io.github.museakheeyyy.muse.shared.ui.components.PlayerMenuAction
import io.github.museakheeyyy.muse.shared.ui.components.mixingTitle
import io.github.museakheeyyy.muse.shared.ui.icons.MetrolistIcons

/** The playlist menu's "Mix" switch, empty where transitions cannot run; it stays open on click so the switch animates. */
@Composable
fun mixingMenuActions(playlistId: String): List<PlayerMenuAction> {
    if (!Automix.isSupported) return emptyList()
    val mixed = MixedPlaylists.isMixed(playlistId)
    return listOf(
        PlayerMenuAction(
            icon = MetrolistIcons.Outlined.Tune,
            title = mixingTitle(),
            selected = mixed,
            onClick = { MixedPlaylists.setMixed(playlistId, !mixed) },
        ),
    )
}
