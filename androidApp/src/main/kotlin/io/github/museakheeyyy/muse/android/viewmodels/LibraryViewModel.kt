package io.github.museakheeyyy.muse.android.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.museakheeyyy.muse.shared.db.MusicDatabase
import io.github.museakheeyyy.muse.shared.model.PlaylistItem
import io.github.museakheeyyy.muse.shared.playlist.PlaylistPartiallyUpdatedException
import io.github.museakheeyyy.muse.shared.playlist.createStoredLocalPlaylist
import io.github.museakheeyyy.muse.shared.playlist.createStoredPlaylist
import io.github.museakheeyyy.muse.shared.playlist.deleteStoredPlaylist
import io.github.museakheeyyy.muse.shared.playlist.loadPlaylistDescription
import io.github.museakheeyyy.muse.shared.playlist.savePlaylistCover
import io.github.museakheeyyy.muse.shared.playlist.updateStoredPlaylist
import io.github.museakheeyyy.muse.shared.state.GlobalYouTubeRepository
import kotlinx.coroutines.launch
import java.io.File
import io.github.museakheeyyy.muse.shared.viewmodels.LibraryViewModel as SharedLibraryViewModel

class LibraryViewModel(
    private val database: MusicDatabase,
) : ViewModel() {
    val shared = SharedLibraryViewModel(viewModelScope, database)

    fun createPlaylist(
        name: String,
        local: Boolean,
        onResult: (Result<String>) -> Unit,
    ) {
        viewModelScope.launch {
            val result =
                if (local) {
                    createStoredLocalPlaylist(database, name).map { it.id }
                } else {
                    val repository = GlobalYouTubeRepository.instance
                    if (repository.canManagePlaylists()) {
                        createStoredPlaylist(database, repository, name)
                    } else {
                        Result.failure(IllegalStateException())
                    }
                }
            if (result.isSuccess) shared.refresh()
            onResult(result)
        }
    }

    suspend fun updatePlaylist(
        playlist: PlaylistItem,
        name: String,
        description: String,
    ): Result<Unit> {
        val result =
            updateStoredPlaylist(
                database = database,
                repository = GlobalYouTubeRepository.instance,
                id = playlist.id,
                currentName = playlist.title,
                currentDescription = playlist.description,
                name = name,
                description = description,
            )
        if (result.isSuccess || result.exceptionOrNull() is PlaylistPartiallyUpdatedException) shared.refresh()
        return result
    }

    suspend fun loadDescription(playlist: PlaylistItem): String? =
        loadPlaylistDescription(database, GlobalYouTubeRepository.instance, playlist)

    suspend fun saveCover(
        directory: File,
        playlist: PlaylistItem,
        image: ByteArray?,
        uploadToYouTube: Boolean,
    ): Result<Unit> =
        savePlaylistCover(database, GlobalYouTubeRepository.instance, directory, playlist, image, uploadToYouTube)
            .onSuccess { shared.refresh() }

    fun deletePlaylist(
        playlist: PlaylistItem,
        onResult: (Result<Unit>) -> Unit,
    ) = viewModelScope.launch {
        val result = deleteStoredPlaylist(database, GlobalYouTubeRepository.instance, playlist.id)
        if (result.isSuccess) {
            shared.onItemDeleted(playlist)
            shared.refresh(force = true)
        }
        onResult(result)
    }
}
