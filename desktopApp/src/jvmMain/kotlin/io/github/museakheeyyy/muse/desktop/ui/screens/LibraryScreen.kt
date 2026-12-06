/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */
@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package io.github.museakheeyyy.muse.desktop.ui.screens

import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.clickable
import androidx.compose.foundation.defaultScrollbarStyle
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.DropdownMenuGroup
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.museakheeyyy.muse.desktop.state.app.AppState
import io.github.museakheeyyy.muse.desktop.state.app.UiState
import io.github.museakheeyyy.muse.desktop.state.content.ArtistState
import io.github.museakheeyyy.muse.desktop.state.content.HomeState
import io.github.museakheeyyy.muse.desktop.state.content.LibraryContentState
import io.github.museakheeyyy.muse.desktop.state.content.LibraryState
import io.github.museakheeyyy.muse.desktop.state.content.PlaylistAlbumState
import io.github.museakheeyyy.muse.desktop.state.content.PodcastState
import io.github.museakheeyyy.muse.desktop.state.playback.PlayerState
import io.github.museakheeyyy.muse.desktop.ui.components.AlbumContextMenu
import io.github.museakheeyyy.muse.desktop.ui.components.ArtistContextMenu
import io.github.museakheeyyy.muse.desktop.ui.components.EpisodeContextMenu
import io.github.museakheeyyy.muse.desktop.ui.components.LibraryItemContextMenu
import io.github.museakheeyyy.muse.desktop.ui.components.PlaylistContextMenu
import io.github.museakheeyyy.muse.desktop.ui.components.PodcastContextMenu
import io.github.museakheeyyy.muse.desktop.ui.components.SongContextMenu
import io.github.museakheeyyy.muse.shared.db.isHistoryPlaylistId
import io.github.museakheeyyy.muse.shared.generated.resources.Res
import io.github.museakheeyyy.muse.shared.generated.resources.action_cannot_be_undone
import io.github.museakheeyyy.muse.shared.generated.resources.artist
import io.github.museakheeyyy.muse.shared.generated.resources.artists
import io.github.museakheeyyy.muse.shared.generated.resources.cancel
import io.github.museakheeyyy.muse.shared.generated.resources.close
import io.github.museakheeyyy.muse.shared.generated.resources.create_playlist
import io.github.museakheeyyy.muse.shared.generated.resources.create_playlist_dialog_title
import io.github.museakheeyyy.muse.shared.generated.resources.delete
import io.github.museakheeyyy.muse.shared.generated.resources.delete_playlist_confirm
import io.github.museakheeyyy.muse.shared.generated.resources.error_occurred
import io.github.museakheeyyy.muse.shared.generated.resources.grid_view
import io.github.museakheeyyy.muse.shared.generated.resources.hidden_items_count
import io.github.museakheeyyy.muse.shared.generated.resources.hidden_library_items
import io.github.museakheeyyy.muse.shared.generated.resources.import_playlist
import io.github.museakheeyyy.muse.shared.generated.resources.library_empty
import io.github.museakheeyyy.muse.shared.generated.resources.library_sort_updated
import io.github.museakheeyyy.muse.shared.generated.resources.list_view
import io.github.museakheeyyy.muse.shared.generated.resources.loading
import io.github.museakheeyyy.muse.shared.generated.resources.new_playlist
import io.github.museakheeyyy.muse.shared.generated.resources.playlist_create_action
import io.github.museakheeyyy.muse.shared.generated.resources.playlist_name
import io.github.museakheeyyy.muse.shared.generated.resources.playlist_rename_action
import io.github.museakheeyyy.muse.shared.generated.resources.remove_from_library
import io.github.museakheeyyy.muse.shared.generated.resources.rename_playlist_dialog_title
import io.github.museakheeyyy.muse.shared.generated.resources.restore
import io.github.museakheeyyy.muse.shared.generated.resources.sort_options
import io.github.museakheeyyy.muse.shared.model.AlbumItem
import io.github.museakheeyyy.muse.shared.model.ArtistItem
import io.github.museakheeyyy.muse.shared.model.EpisodeItem
import io.github.museakheeyyy.muse.shared.model.PlaylistItem
import io.github.museakheeyyy.muse.shared.model.PodcastItem
import io.github.museakheeyyy.muse.shared.model.SongItem
import io.github.museakheeyyy.muse.shared.model.UserPlaylist
import io.github.museakheeyyy.muse.shared.model.YTItem
import io.github.museakheeyyy.muse.shared.model.toSongItem
import io.github.museakheeyyy.muse.shared.settings.HiddenLibraryItems
import io.github.museakheeyyy.muse.shared.settings.LibraryFilterType
import io.github.museakheeyyy.muse.shared.settings.LibraryViewType
import io.github.museakheeyyy.muse.shared.settings.Settings
import io.github.museakheeyyy.muse.shared.settings.initialLibraryFilter
import io.github.museakheeyyy.muse.shared.state.AlbumLikeState
import io.github.museakheeyyy.muse.shared.ui.components.AlertDialog
import io.github.museakheeyyy.muse.shared.ui.components.FabMenuPopup
import io.github.museakheeyyy.muse.shared.ui.components.LibraryItemContainer
import io.github.museakheeyyy.muse.shared.ui.components.PlaylistDeleteConfirmation
import io.github.museakheeyyy.muse.shared.ui.components.PopupContent
import io.github.museakheeyyy.muse.shared.ui.components.PopupVisibility
import io.github.museakheeyyy.muse.shared.ui.components.ScrollingAddButton
import io.github.museakheeyyy.muse.shared.ui.components.images.AsyncImage
import io.github.museakheeyyy.muse.shared.ui.components.rememberScrollingFabState
import io.github.museakheeyyy.muse.shared.ui.icons.MetrolistIcons
import io.github.museakheeyyy.muse.shared.ui.menu.cursorContextMenu
import io.github.museakheeyyy.muse.shared.ui.menu.groupedMenuItemShapes
import io.github.museakheeyyy.muse.shared.ui.menu.rememberCursorContextMenuState
import io.github.museakheeyyy.muse.shared.ui.menu.toggleAlbumInLibrary
import io.github.museakheeyyy.muse.shared.ui.navigation.navigationPopupSource
import io.github.museakheeyyy.muse.shared.ui.screens.LibraryAutoPlaylist
import io.github.museakheeyyy.muse.shared.ui.screens.LibraryContent
import io.github.museakheeyyy.muse.shared.ui.screens.LibraryContentText
import io.github.museakheeyyy.muse.shared.ui.screens.LibraryFilter
import io.github.museakheeyyy.muse.shared.ui.screens.libraryAutoPlaylists
import io.github.museakheeyyy.muse.shared.ui.screens.libraryContentText
import io.github.museakheeyyy.muse.shared.ui.screens.rememberLibrarySearchScrollState
import io.github.museakheeyyy.muse.shared.ui.theme.MdSpacing
import io.github.museakheeyyy.muse.shared.ui.utils.verticalScrollWithDrag
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

@Composable
fun LibraryScreen(
    sections: Map<String, List<YTItem>>,
    colorScheme: ColorScheme,
    libraryGridState: LazyGridState,
    onScrollStateChange: (LazyGridState) -> Unit,
) {
    var selectedFilter by
        remember {
            mutableStateOf(
                when (Settings.shared.initialLibraryFilter()) {
                    LibraryFilterType.DEFAULT,
                    LibraryFilterType.ALL,
                    -> null

                    LibraryFilterType.TRACKS -> LibraryFilter.TRACKS

                    LibraryFilterType.PLAYLISTS -> LibraryFilter.PLAYLISTS

                    LibraryFilterType.ARTISTS -> LibraryFilter.ARTISTS

                    LibraryFilterType.ALBUMS -> LibraryFilter.ALBUMS

                    LibraryFilterType.PODCASTS -> LibraryFilter.PODCASTS
                },
            )
        }
    val gridFilter = selectedFilter?.let { LibraryFilterType.valueOf(it.name) } ?: LibraryFilterType.ALL
    val isGridView = Settings.shared.libraryGridView(gridFilter, LibraryState.libraryViewType == LibraryViewType.GRID)
    var manualOrder by remember { mutableStateOf(Settings.shared.libraryManualOrder) }
    var searchQuery by remember { mutableStateOf("") }
    val activeLibraryGridState = rememberLibrarySearchScrollState(searchQuery, libraryGridState)
    SideEffect { onScrollStateChange(activeLibraryGridState) }
    var isSearchOpen by remember { mutableStateOf(false) }
    val hiddenItemVersion by HiddenLibraryItems.version.collectAsState()
    var showCreateDialog by remember { mutableStateOf(false) }
    LaunchedEffect(UiState.createPlaylistRequested) {
        if (UiState.createPlaylistRequested) {
            showCreateDialog = true
            UiState.createPlaylistRequested = false
        }
    }
    var showNewPlaylistMenu by remember { mutableStateOf(false) }
    var createName by remember { mutableStateOf("") }
    var createDraftRevision by remember { mutableLongStateOf(0L) }
    val renameDialog = remember { PlaylistRenameDialogState() }
    val deleteConfirmationScope = rememberCoroutineScope()
    val deleteConfirmation = remember { PlaylistDeleteConfirmation(deleteConfirmationScope) }
    var showHiddenItems by remember { mutableStateOf(false) }
    val hiddenItemKeys = remember(hiddenItemVersion) { HiddenLibraryItems.keys() }
    val hiddenItems = remember(hiddenItemVersion) { HiddenLibraryItems.all() }
    val autoPlaylists = libraryAutoPlaylists()
    val items = remember(sections) { sections.values.flatten() }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            LibraryContent(
                presentation = LibraryContentState.presentation,
                text = libraryContentText(),
                items = items,
                albumItems = LibraryContentState.libraryAlbums,
                autoPlaylists = autoPlaylists,
                hiddenItemKeys = hiddenItemKeys,
                isLoading = LibraryContentState.isLibraryLoading,
                error = LibraryContentState.libraryError,
                onRetry = { LibraryContentState.fetchLibraryData(force = true) },
                isGridView = isGridView,
                selectedFilter = selectedFilter,
                manualOrder = manualOrder,
                topPadding = MdSpacing.sm,
                useGridItemSize = false,
                onFilterChange = {
                    selectedFilter = it
                    Settings.shared.libraryFilter =
                        when (it) {
                            null -> LibraryFilterType.ALL
                            LibraryFilter.TRACKS -> LibraryFilterType.TRACKS
                            LibraryFilter.PLAYLISTS -> LibraryFilterType.PLAYLISTS
                            LibraryFilter.ARTISTS -> LibraryFilterType.ARTISTS
                            LibraryFilter.ALBUMS -> LibraryFilterType.ALBUMS
                            LibraryFilter.PODCASTS -> LibraryFilterType.PODCASTS
                        }
                },
                onGridViewChange = {
                    Settings.shared.setLibraryGridView(gridFilter, it)
                },
                onManualOrderChange = {
                    manualOrder = it
                    Settings.shared.libraryManualOrder = it
                },
                onItemClick = ::openLibraryItem,
                onPlaySongs = { songs, index -> PlayerState.playTrack(songs[index], songs) },
                currentSongId = PlayerState.currentTrack?.id,
                isPlaying = PlayerState.isPlaying,
                onAutoPlaylistClick = LibraryState::navigateToAutoPlaylist,
                onPlayAlbum = { album -> PlaylistAlbumState.playAlbum(album.id) },
                searchQuery = searchQuery,
                isSearchOpen = isSearchOpen,
                onSearchQueryChange = {
                    searchQuery = it
                    LibraryContentState.updateLibrarySearchQuery(it)
                },
                onSearchToggle = {
                    isSearchOpen = !isSearchOpen
                    if (!isSearchOpen) {
                        searchQuery = ""
                        LibraryContentState.updateLibrarySearchQuery("")
                    }
                },
                contentMatchedSongs = LibraryContentState.contentMatchedSongs,
                contentSearchHasMore = LibraryContentState.contentSearchHasMore.collectAsState().value,
                onLoadMoreContentMatches = LibraryContentState::loadMoreContentMatches,
                onSearchDescendingChange = LibraryContentState::setSearchDescending,
                scrollState = activeLibraryGridState,
                itemContainer = { hiddenItem, item, isGridView, onClick, itemContent ->
                    val playlist = item as? PlaylistItem
                    val contextMenu = rememberCursorContextMenuState()
                    val pinnedId = playlist?.id ?: "auto:${hiddenItem.id}"
                    LibraryItemContainer(
                        isGridView = isGridView,
                        onMenuClick = contextMenu::open,
                        modifier = Modifier.cursorContextMenu(contextMenu).clickable(onClick = onClick),
                    ) {
                        itemContent()
                    }
                    val hideFromLibrary = {
                        HiddenLibraryItems.hide(hiddenItem)
                        Unit
                    }
                    when (item) {
                        null -> {
                            val autoPlaylist = autoPlaylists.firstOrNull { it.type == hiddenItem.id }
                            if (autoPlaylist != null) {
                                PlaylistContextMenu(
                                    playlist =
                                        PlaylistItem(
                                            id = "auto:${autoPlaylist.type}",
                                            title = autoPlaylist.title,
                                            thumbnail = null,
                                            author = autoPlaylist.subtitle,
                                        ),
                                    fallbackIcon = autoPlaylist.icon,
                                    expanded = contextMenu.expanded,
                                    offset = contextMenu.offset,
                                    onHideFromLibrary = hideFromLibrary,
                                    onDismiss = contextMenu::dismiss,
                                )
                            }
                        }

                        is SongItem -> {
                            SongContextMenu(
                                song = item,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                onHideFromLibrary = hideFromLibrary,
                                onDismiss = contextMenu::dismiss,
                            )
                        }

                        is EpisodeItem -> {
                            EpisodeContextMenu(
                                episode = item,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                onHideFromLibrary = hideFromLibrary,
                                onDismiss = contextMenu::dismiss,
                            )
                        }

                        is AlbumItem -> {
                            val isFavorite by remember(item.id) { AlbumLikeState.albumLiked(item.id) }.collectAsState(false)
                            AlbumContextMenu(
                                album = item,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                isFavorite = isFavorite,
                                onFavorite = {
                                    AppState.scope.launch {
                                        toggleAlbumInLibrary(item, isFavorite) {
                                            AppState.scope.launch {
                                                AppState.snackbarHostState.showSnackbar(getString(Res.string.error_occurred))
                                            }
                                        }
                                    }
                                },
                                onHideFromLibrary = hideFromLibrary,
                                pinnedId = pinnedId,
                                onDismiss = contextMenu::dismiss,
                            )
                        }

                        is ArtistItem -> {
                            ArtistContextMenu(
                                artist = item,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                onHideFromLibrary = hideFromLibrary,
                                pinnedId = pinnedId,
                                onDismiss = contextMenu::dismiss,
                            )
                        }

                        is PlaylistItem -> {
                            val isHistoryPlaylist = isHistoryPlaylistId(item.id)
                            PlaylistContextMenu(
                                playlist = item,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                onHideFromLibrary = hideFromLibrary.takeUnless { isHistoryPlaylist },
                                pinnedId = pinnedId,
                                onRename =
                                    item.takeIf { it.isEditable }?.let {
                                        {
                                            renameDialog.open(it)
                                        }
                                    },
                                onDelete =
                                    {
                                        deleteConfirmation.open(item)
                                    }.takeUnless { isHistoryPlaylist },
                                onDismiss = contextMenu::dismiss,
                            )
                        }

                        is PodcastItem -> {
                            PodcastContextMenu(
                                podcast = item,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                onRemoveFromLibrary = hideFromLibrary,
                                pinnedId = pinnedId,
                                onDismiss = contextMenu::dismiss,
                            )
                        }

                        else -> {
                            LibraryItemContextMenu(
                                playlist = playlist,
                                pinnedId = pinnedId,
                                expanded = contextMenu.expanded,
                                offset = contextMenu.offset,
                                onDismiss = contextMenu::dismiss,
                                onHide = hideFromLibrary,
                            )
                        }
                    }
                },
            )
        }
        VerticalScrollbar(
            adapter = rememberScrollbarAdapter(activeLibraryGridState),
            modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight().padding(vertical = 8.dp, horizontal = 4.dp),
            style =
                defaultScrollbarStyle().copy(
                    minimalHeight = 32.dp,
                    unhoverColor = colorScheme.onSurfaceVariant.copy(alpha = 0.65f),
                    hoverColor = colorScheme.onSurfaceVariant,
                ),
        )
        ScrollingAddButton(
            label = stringResource(Res.string.new_playlist),
            onClick = { showNewPlaylistMenu = true },
            state = rememberScrollingFabState(activeLibraryGridState),
            modifier = Modifier.align(Alignment.BottomEnd).padding(end = 16.dp, bottom = 16.dp),
        ) {
            FabMenuPopup(
                expanded = showNewPlaylistMenu,
                onDismissRequest = { showNewPlaylistMenu = false },
            ) {
                DropdownMenuGroup(shapes = MenuDefaults.groupShape(0, 1)) {
                    DropdownMenuItem(
                        modifier = Modifier.navigationPopupSource(),
                        text = { Text(stringResource(Res.string.create_playlist)) },
                        shape = groupedMenuItemShapes(0, 2).shape,
                        onClick = {
                            showNewPlaylistMenu = false
                            showCreateDialog = true
                        },
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(Res.string.import_playlist)) },
                        shape = groupedMenuItemShapes(1, 2).shape,
                        onClick = {
                            showNewPlaylistMenu = false
                            UiState.openPlaylistImportRequested = true
                            UiState.showSettings = true
                        },
                    )
                }
            }
        }
        if (hiddenItems.isNotEmpty()) {
            FilledTonalButton(
                onClick = { showHiddenItems = true },
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
                shapes = ButtonDefaults.shapes(),
            ) {
                Text(stringResource(Res.string.hidden_items_count, hiddenItems.size))
            }
        }
    }

    PopupVisibility(visible = showHiddenItems) {
        AlertDialog(
            onDismissRequest = { showHiddenItems = false },
            title = { Text(stringResource(Res.string.hidden_library_items)) },
            text = {
                Column(Modifier.heightIn(max = 420.dp).verticalScrollWithDrag(rememberScrollState())) {
                    hiddenItems.forEach { item ->
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(item.title, modifier = Modifier.weight(1f))
                            TextButton(
                                onClick = {
                                    HiddenLibraryItems.restore(item.key)
                                    if (hiddenItems.size == 1) showHiddenItems = false
                                },
                                shapes = ButtonDefaults.shapes(),
                            ) { Text(stringResource(Res.string.restore)) }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { showHiddenItems = false },
                    shapes = ButtonDefaults.shapes(),
                ) { Text(stringResource(Res.string.close)) }
            },
        )
    }

    PopupVisibility(visible = showCreateDialog) {
        PlaylistNameDialog(
            title = stringResource(Res.string.create_playlist_dialog_title),
            confirmActionLabel = stringResource(Res.string.playlist_create_action),
            value = createName,
            onValueChange = {
                createName = it
                createDraftRevision++
            },
            onDismiss = { showCreateDialog = false },
        ) {
            val name = createName
            val revision = ++createDraftRevision
            showCreateDialog = false
            createName = ""
            LibraryContentState.createPlaylist(name) { result ->
                result
                    .onSuccess { PlaylistAlbumState.fetchPlaylistData(it) }
                    .onFailure {
                        if (createDraftRevision == revision) createName = name
                        AppState.scope.launch {
                            AppState.snackbarHostState.showSnackbar(getString(Res.string.error_occurred))
                        }
                    }
            }
        }
    }
    PopupContent(renameDialog.playlist) {
        PlaylistNameDialog(
            title = stringResource(Res.string.rename_playlist_dialog_title),
            confirmActionLabel = stringResource(Res.string.playlist_rename_action),
            value = renameDialog.name,
            onValueChange = { renameDialog.name = it },
            onDismiss = renameDialog::dismiss,
            isSaving = renameDialog.isSaving,
            error = if (renameDialog.failed) stringResource(Res.string.error_occurred) else null,
        ) {
            renameDialog.submit(LibraryContentState::renamePlaylist)
        }
    }
    deleteConfirmation.request?.let { request ->
        val playlist = request.playlist
        val deletesPlaylist = playlist.isLocal || playlist.isEditable
        val cancelFocusRequester = remember { FocusRequester() }
        LaunchedEffect(playlist.id) { cancelFocusRequester.requestFocus() }
        AlertDialog(
            onDismissRequest = { deleteConfirmation.dismiss(request) },
            title = {
                Text(
                    if (deletesPlaylist) stringResource(Res.string.delete_playlist_confirm) else playlist.title,
                )
            },
            text = {
                Column {
                    Text(
                        stringResource(
                            if (deletesPlaylist) Res.string.action_cannot_be_undone else Res.string.remove_from_library,
                        ),
                    )
                    if (deleteConfirmation.failed) {
                        Text(stringResource(Res.string.error_occurred), color = colorScheme.error)
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = !deleteConfirmation.isSubmitting(request),
                    onClick = { deleteConfirmation.confirm(request, LibraryContentState::deletePlaylist) },
                    colors = ButtonDefaults.buttonColors(containerColor = colorScheme.error),
                    shapes = ButtonDefaults.shapes(),
                ) {
                    Text(stringResource(if (deletesPlaylist) Res.string.delete else Res.string.remove_from_library))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { deleteConfirmation.dismiss(request) },
                    modifier = Modifier.focusRequester(cancelFocusRequester),
                    shapes = ButtonDefaults.shapes(),
                ) { Text(stringResource(Res.string.cancel)) }
            },
        )
    }
}

private fun openLibraryItem(item: YTItem) {
    when (item) {
        is SongItem -> {
            PlayerState.playTrack(item)
        }

        is EpisodeItem -> {
            PlayerState.playTrack(item.toSongItem())
        }

        is PlaylistItem -> {
            PlaylistAlbumState.fetchPlaylistData(item.id, item.thumbnail)
        }

        is AlbumItem -> {
            val id = item.id
            PlaylistAlbumState.selectedAlbumIdSetter = id
            PlaylistAlbumState.fetchAlbumData(id)
        }

        is ArtistItem -> {
            ArtistState.fetchArtistData(item)
        }

        is PodcastItem -> {
            PodcastState.fetch(item.id)
        }

        else -> {}
    }
}

@Composable
internal fun PlaylistNameDialog(
    title: String,
    confirmActionLabel: String,
    value: String,
    onValueChange: (String) -> Unit,
    onDismiss: () -> Unit,
    isSaving: Boolean = false,
    error: String? = null,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(
                value,
                onValueChange,
                enabled = !isSaving,
                label = { Text(stringResource(Res.string.playlist_name)) },
                singleLine = true,
                isError = error != null,
                supportingText = if (error != null) ({ Text(error) }) else null,
            )
        },
        confirmButton = {
            TextButton(enabled = !isSaving && value.isNotBlank(), onClick = onConfirm, shapes = ButtonDefaults.shapes()) {
                Text(confirmActionLabel)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss, shapes = ButtonDefaults.shapes()) { Text(stringResource(Res.string.cancel)) } },
    )
}
