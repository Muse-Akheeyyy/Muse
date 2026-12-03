package io.github.museakheeyyy.muse.android.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.museakheeyyy.muse.shared.db.MusicDatabase
import io.github.museakheeyyy.muse.shared.model.PlaylistItem
import io.github.museakheeyyy.muse.shared.playlist.createStoredLocalPlaylist
import io.github.museakheeyyy.muse.shared.playlist.createStoredPlaylist
import io.github.museakheeyyy.muse.shared.playlist.deleteStoredPlaylist
import io.github.museakheeyyy.muse.shared.playlist.renameStoredPlaylist
import io.github.museakheeyyy.muse.shared.state.GlobalYouTubeRepository
import kotlinx.coroutines.launch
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

    fun renamePlaylist(
        playlist: PlaylistItem,
        name: String,
        onResult: (Result<Unit>) -> Unit,
    ) {
        viewModelScope.launch {
            val result = renameStoredPlaylist(database, GlobalYouTubeRepository.instance, playlist.id, name)
            if (result.isSuccess) shared.refresh()
            onResult(result)
        }
    }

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
