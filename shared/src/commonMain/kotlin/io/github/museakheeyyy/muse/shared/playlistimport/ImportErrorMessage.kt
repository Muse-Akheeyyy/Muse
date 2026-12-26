package io.github.museakheeyyy.muse.shared.playlistimport

import io.github.museakheeyyy.muse.shared.generated.resources.Res
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_empty_input
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_empty_playlist
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_file_read_failed
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_generic
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_incomplete_source
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_local_files_require_local_playlist
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_no_library_matches
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_no_tracks_recognized
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_no_tracks_to_import
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_resolution_failed
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_search_limited
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_track_limit
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_unsupported_link
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_unsupported_playlist_entries
import io.github.museakheeyyy.muse.shared.generated.resources.import_error_youtube_dedicated_flow
import org.jetbrains.compose.resources.getString

/** Message for a failed import in the Android and desktop backup settings. */
suspend fun importErrorMessage(throwable: Throwable?): String {
    val key = (throwable as? ImportException)?.errorKey ?: (throwable?.cause as? ImportException)?.errorKey
    return when (key) {
        ImportErrorKey.EmptyInput -> getString(Res.string.import_error_empty_input)
        ImportErrorKey.YouTubeDedicatedFlow -> getString(Res.string.import_error_youtube_dedicated_flow)
        ImportErrorKey.InvalidYouTubeUrl -> getString(Res.string.import_error_empty_playlist)
        ImportErrorKey.NoTracksRecognized -> getString(Res.string.import_error_no_tracks_recognized)
        ImportErrorKey.NoTracksToImport -> getString(Res.string.import_error_no_tracks_to_import)
        ImportErrorKey.ResolutionFailed -> getString(Res.string.import_error_resolution_failed)
        ImportErrorKey.SearchLimited -> getString(Res.string.import_error_search_limited)
        ImportErrorKey.IncompleteSource -> getString(Res.string.import_error_incomplete_source)
        ImportErrorKey.NoLibraryMatches -> getString(Res.string.import_error_no_library_matches)
        ImportErrorKey.UnsupportedPlaylistEntries -> getString(Res.string.import_error_unsupported_playlist_entries)
        ImportErrorKey.LocalFilesRequireLocalPlaylist -> getString(Res.string.import_error_local_files_require_local_playlist)
        ImportErrorKey.FileReadFailed -> getString(Res.string.import_error_file_read_failed)
        ImportErrorKey.TooManyTracks -> getString(Res.string.import_error_track_limit, PlaylistImportManager.MAX_PLAYLIST_TRACKS)
        ImportErrorKey.Generic -> getString(Res.string.import_error_generic)
        null -> throwable?.message ?: getString(Res.string.import_error_unsupported_link)
    }
}
