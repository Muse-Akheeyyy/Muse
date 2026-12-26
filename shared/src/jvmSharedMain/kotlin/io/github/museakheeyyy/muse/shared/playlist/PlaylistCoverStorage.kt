package io.github.museakheeyyy.muse.shared.playlist

import io.github.museakheeyyy.muse.shared.api.YouTubeRepository
import io.github.museakheeyyy.muse.shared.db.MusicDatabase
import io.github.museakheeyyy.muse.shared.model.PlaylistItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import java.io.File

/** Stores [image] as the cover of [playlist], or removes its custom cover when [image] is null. */
suspend fun savePlaylistCover(
    database: MusicDatabase,
    repository: YouTubeRepository,
    directory: File,
    playlist: PlaylistItem,
    image: ByteArray?,
    uploadToYouTube: Boolean,
): Result<Unit> =
    playlistMutation {
        // A cancelled save could delete a file that the database already refers to.
        withContext(NonCancellable + Dispatchers.IO) {
            val previousCover = database.dao().findPlaylistEntity(playlist.id)?.customThumbnailUrl ?: playlist.customThumbnail
            if (image == null) {
                val _ = removeStoredPlaylistCover(database, repository, playlist.id, playlist, uploadToYouTube).getOrThrow()
            } else if (uploadToYouTube) {
                val _ = uploadStoredPlaylistCover(database, repository, playlist.id, image, playlist).getOrThrow()
            } else {
                directory.mkdirs()
                var created: File? = File(directory, "${playlist.id}_${System.currentTimeMillis()}.jpg")
                try {
                    created!!.writeBytes(image)
                    setStoredPlaylistCover(database, playlist.id, created.absolutePath, playlist).getOrThrow()
                    created = null
                } finally {
                    created?.delete()
                }
            }
            previousCover?.let(::File)?.takeIf { it.parentFile == directory }?.delete()
        }
    }
