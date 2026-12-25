package io.github.museakheeyyy.muse.shared.ui.menu

import io.github.museakheeyyy.muse.shared.api.playlistSongs
import io.github.museakheeyyy.muse.shared.model.AlbumItem
import io.github.museakheeyyy.muse.shared.model.ArtistItem
import io.github.museakheeyyy.muse.shared.model.EpisodeItem
import io.github.museakheeyyy.muse.shared.model.PlaylistItem
import io.github.museakheeyyy.muse.shared.model.PodcastItem
import io.github.museakheeyyy.muse.shared.model.SongItem
import io.github.museakheeyyy.muse.shared.model.YTItem
import io.github.museakheeyyy.muse.shared.model.toSongItem
import io.github.museakheeyyy.muse.shared.state.AlbumLikeState
import io.github.museakheeyyy.muse.shared.state.AlbumLikeToggleAlreadyInProgressException
import io.github.museakheeyyy.muse.shared.state.GlobalYouTubeRepository
import kotlinx.coroutines.CancellationException

suspend fun loadMediaItemSongs(item: YTItem): List<SongItem> {
    val repository = GlobalYouTubeRepository.instance
    return when (item) {
        is SongItem -> {
            listOf(item)
        }

        is EpisodeItem -> {
            listOf(item.toSongItem())
        }

        is AlbumItem -> {
            repository.getAlbum(item.id)?.songs.orEmpty()
        }

        is ArtistItem -> {
            repository.getArtistSongs(item.id)
        }

        is PlaylistItem -> {
            repository.getPlaylist(item.id, useLocalCache = true).playlistSongs()
        }

        is PodcastItem -> {
            // Every page, so playback covers the whole podcast and can start from its first episode.
            buildList {
                repository.getPodcastPages(item.id).collect { page -> page.episodes.mapTo(this) { it.toSongItem(page.podcast.title) } }
            }
        }

        else -> {
            emptyList()
        }
    }
}

/** Adds [album] to the library or removes it; [onError] runs when the change fails. */
suspend fun toggleAlbumInLibrary(
    album: AlbumItem,
    inLibrary: Boolean,
    onError: () -> Unit,
) {
    val songs =
        try {
            // Removal keeps the stored album row, so only adding needs the tracklist.
            if (inLibrary) emptyList() else GlobalYouTubeRepository.instance.getAlbum(album.id)?.songs
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            null
        }
    if (songs == null) {
        onError()
        return
    }
    AlbumLikeState.toggleAlbumLike(album, songs) { result ->
        if (result.isFailure && result.exceptionOrNull() !is AlbumLikeToggleAlreadyInProgressException) onError()
    }
}
