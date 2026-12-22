package io.github.museakheeyyy.muse.shared.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import io.github.museakheeyyy.muse.shared.generated.resources.Res
import io.github.museakheeyyy.muse.shared.generated.resources.album
import io.github.museakheeyyy.muse.shared.generated.resources.albums
import io.github.museakheeyyy.muse.shared.generated.resources.artist
import io.github.museakheeyyy.muse.shared.generated.resources.artist_play_all
import io.github.museakheeyyy.muse.shared.generated.resources.artists
import io.github.museakheeyyy.muse.shared.generated.resources.back
import io.github.museakheeyyy.muse.shared.generated.resources.browse
import io.github.museakheeyyy.muse.shared.generated.resources.cached_playlist
import io.github.museakheeyyy.muse.shared.generated.resources.cancel
import io.github.museakheeyyy.muse.shared.generated.resources.clear
import io.github.museakheeyyy.muse.shared.generated.resources.clear_recent_from_searches_question
import io.github.museakheeyyy.muse.shared.generated.resources.clear_recent_searches_question
import io.github.museakheeyyy.muse.shared.generated.resources.clear_search_history
import io.github.museakheeyyy.muse.shared.generated.resources.clear_section
import io.github.museakheeyyy.muse.shared.generated.resources.collection_sort_most_played
import io.github.museakheeyyy.muse.shared.generated.resources.delete
import io.github.museakheeyyy.muse.shared.generated.resources.delete_all_recent_from_searches_question
import io.github.museakheeyyy.muse.shared.generated.resources.delete_all_recent_searches_question
import io.github.museakheeyyy.muse.shared.generated.resources.duration
import io.github.museakheeyyy.muse.shared.generated.resources.episode
import io.github.museakheeyyy.muse.shared.generated.resources.file_size
import io.github.museakheeyyy.muse.shared.generated.resources.filter_all
import io.github.museakheeyyy.muse.shared.generated.resources.filter_community_playlists
import io.github.museakheeyyy.muse.shared.generated.resources.filter_downloaded
import io.github.museakheeyyy.muse.shared.generated.resources.filter_episodes
import io.github.museakheeyyy.muse.shared.generated.resources.filter_featured_playlists
import io.github.museakheeyyy.muse.shared.generated.resources.filter_videos
import io.github.museakheeyyy.muse.shared.generated.resources.forgotten_favorites
import io.github.museakheeyyy.muse.shared.generated.resources.grid_view
import io.github.museakheeyyy.muse.shared.generated.resources.history_sort_listening_time
import io.github.museakheeyyy.muse.shared.generated.resources.home_unavailable
import io.github.museakheeyyy.muse.shared.generated.resources.keep_listening
import io.github.museakheeyyy.muse.shared.generated.resources.library_cached_songs
import io.github.museakheeyyy.muse.shared.generated.resources.library_empty
import io.github.museakheeyyy.muse.shared.generated.resources.library_favorite_songs
import io.github.museakheeyyy.muse.shared.generated.resources.library_offline_songs
import io.github.museakheeyyy.muse.shared.generated.resources.library_sort_updated
import io.github.museakheeyyy.muse.shared.generated.resources.library_top_songs
import io.github.museakheeyyy.muse.shared.generated.resources.library_uploaded_songs
import io.github.museakheeyyy.muse.shared.generated.resources.liked
import io.github.museakheeyyy.muse.shared.generated.resources.list_view
import io.github.museakheeyyy.muse.shared.generated.resources.loading
import io.github.museakheeyyy.muse.shared.generated.resources.manual
import io.github.museakheeyyy.muse.shared.generated.resources.mix
import io.github.museakheeyyy.muse.shared.generated.resources.monthly_audience_short
import io.github.museakheeyyy.muse.shared.generated.resources.mood_and_genres
import io.github.museakheeyyy.muse.shared.generated.resources.more_options
import io.github.museakheeyyy.muse.shared.generated.resources.most_viewed_videos
import io.github.museakheeyyy.muse.shared.generated.resources.my_top_100
import io.github.museakheeyyy.muse.shared.generated.resources.n_track
import io.github.museakheeyyy.muse.shared.generated.resources.new_label
import io.github.museakheeyyy.muse.shared.generated.resources.new_releases
import io.github.museakheeyyy.muse.shared.generated.resources.other_versions
import io.github.museakheeyyy.muse.shared.generated.resources.play
import io.github.museakheeyyy.muse.shared.generated.resources.playlist
import io.github.museakheeyyy.muse.shared.generated.resources.playlist_lock
import io.github.museakheeyyy.muse.shared.generated.resources.playlist_order_original
import io.github.museakheeyyy.muse.shared.generated.resources.playlist_reorder
import io.github.museakheeyyy.muse.shared.generated.resources.playlists
import io.github.museakheeyyy.muse.shared.generated.resources.podcast
import io.github.museakheeyyy.muse.shared.generated.resources.podcasts
import io.github.museakheeyyy.muse.shared.generated.resources.podcasts_for_you
import io.github.museakheeyyy.muse.shared.generated.resources.profiles
import io.github.museakheeyyy.muse.shared.generated.resources.quick_picks
import io.github.museakheeyyy.muse.shared.generated.resources.recap
import io.github.museakheeyyy.muse.shared.generated.resources.recent_from_searches
import io.github.museakheeyyy.muse.shared.generated.resources.recent_searches
import io.github.museakheeyyy.muse.shared.generated.resources.recently_played
import io.github.museakheeyyy.muse.shared.generated.resources.recognize_music
import io.github.museakheeyyy.muse.shared.generated.resources.recommended
import io.github.museakheeyyy.muse.shared.generated.resources.remove_from_recent_question
import io.github.museakheeyyy.muse.shared.generated.resources.remove_recent_search_action
import io.github.museakheeyyy.muse.shared.generated.resources.remove_recent_search_description
import io.github.museakheeyyy.muse.shared.generated.resources.remove_recent_search_item_action
import io.github.museakheeyyy.muse.shared.generated.resources.remove_recent_search_item_description
import io.github.museakheeyyy.muse.shared.generated.resources.remove_recent_search_question
import io.github.museakheeyyy.muse.shared.generated.resources.retry
import io.github.museakheeyyy.muse.shared.generated.resources.save
import io.github.museakheeyyy.muse.shared.generated.resources.search
import io.github.museakheeyyy.muse.shared.generated.resources.search_library
import io.github.museakheeyyy.muse.shared.generated.resources.search_no_results
import io.github.museakheeyyy.muse.shared.generated.resources.search_songs_artists_podcasts
import io.github.museakheeyyy.muse.shared.generated.resources.show_less
import io.github.museakheeyyy.muse.shared.generated.resources.show_more
import io.github.museakheeyyy.muse.shared.generated.resources.shuffle
import io.github.museakheeyyy.muse.shared.generated.resources.similar_to
import io.github.museakheeyyy.muse.shared.generated.resources.song_count
import io.github.museakheeyyy.muse.shared.generated.resources.songs
import io.github.museakheeyyy.muse.shared.generated.resources.sort_by_create_date
import io.github.museakheeyyy.muse.shared.generated.resources.sort_by_name
import io.github.museakheeyyy.muse.shared.generated.resources.sort_by_year
import io.github.museakheeyyy.muse.shared.generated.resources.sort_options
import io.github.museakheeyyy.muse.shared.generated.resources.speed_dial
import io.github.museakheeyyy.muse.shared.generated.resources.start_typing_to_search_music
import io.github.museakheeyyy.muse.shared.generated.resources.stored_search_songs
import io.github.museakheeyyy.muse.shared.generated.resources.stored_sort_last_used
import io.github.museakheeyyy.muse.shared.generated.resources.suggestions
import io.github.museakheeyyy.muse.shared.generated.resources.title
import io.github.museakheeyyy.muse.shared.generated.resources.top_results
import io.github.museakheeyyy.muse.shared.generated.resources.track
import io.github.museakheeyyy.muse.shared.generated.resources.tracks
import io.github.museakheeyyy.muse.shared.generated.resources.uploaded_playlist_name
import io.github.museakheeyyy.muse.shared.generated.resources.use_search_text
import io.github.museakheeyyy.muse.shared.generated.resources.use_suggestion
import io.github.museakheeyyy.muse.shared.generated.resources.verified_artists
import io.github.museakheeyyy.muse.shared.generated.resources.voice_search
import io.github.museakheeyyy.muse.shared.model.BuiltinPlaylist
import io.github.museakheeyyy.muse.shared.model.CollectionSort
import io.github.museakheeyyy.muse.shared.model.PlaylistSongSort
import io.github.museakheeyyy.muse.shared.settings.HiddenLibraryItem
import io.github.museakheeyyy.muse.shared.settings.HiddenLibraryItemType
import io.github.museakheeyyy.muse.shared.settings.Settings
import io.github.museakheeyyy.muse.shared.ui.components.CollectionFilterBarText
import io.github.museakheeyyy.muse.shared.ui.components.PlaylistOrderControlsText
import io.github.museakheeyyy.muse.shared.ui.icons.MetrolistIcons
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun albumContentText() =
    AlbumContentText(
        play = stringResource(Res.string.artist_play_all),
        shuffle = stringResource(Res.string.shuffle),
        songs = stringResource(Res.string.songs),
        otherVersions = stringResource(Res.string.other_versions),
        showMore = stringResource(Res.string.show_more),
        showLess = stringResource(Res.string.show_less),
    )

@Composable
fun homeContentText() =
    HomeContentText(
        moodsAndGenres = stringResource(Res.string.mood_and_genres),
        speedDial = stringResource(Res.string.speed_dial),
        newReleases = stringResource(Res.string.new_releases),
        similarTo = stringResource(Res.string.similar_to),
        podcastsForYou = stringResource(Res.string.podcasts_for_you),
        charts = stringResource(Res.string.most_viewed_videos),
        albumCharts = stringResource(Res.string.albums),
        editorialPlaylists = stringResource(Res.string.filter_featured_playlists),
        recapPlaylists = stringResource(Res.string.recap),
        shuffle = stringResource(Res.string.shuffle),
        playAll = stringResource(Res.string.play),
        keepListening = stringResource(Res.string.keep_listening),
        quickPicks = stringResource(Res.string.quick_picks),
        forgottenFavorites = stringResource(Res.string.forgotten_favorites),
        loading = stringResource(Res.string.loading),
        tryAgain = stringResource(Res.string.retry),
        homeUnavailable = stringResource(Res.string.home_unavailable),
    )

@Composable
fun libraryContentText() =
    LibraryContentText(
        filterLabels =
            mapOf(
                LibraryFilter.TRACKS to stringResource(Res.string.tracks),
                LibraryFilter.PLAYLISTS to stringResource(Res.string.playlists),
                LibraryFilter.ARTISTS to stringResource(Res.string.artists),
                LibraryFilter.ALBUMS to stringResource(Res.string.albums),
                LibraryFilter.PODCASTS to stringResource(Res.string.podcasts),
                LibraryFilter.DOWNLOADED to stringResource(Res.string.filter_downloaded),
                LibraryFilter.LIKED to stringResource(Res.string.liked),
            ),
        sortLabels =
            mapOf(
                LibrarySortType.DOWNLOADED to stringResource(Res.string.filter_downloaded),
                LibrarySortType.RECENTLY_ADDED to stringResource(Res.string.sort_by_create_date),
                LibrarySortType.NAME to stringResource(Res.string.sort_by_name),
                LibrarySortType.LAST_UPDATED to stringResource(Res.string.library_sort_updated),
                LibrarySortType.ARTIST to stringResource(Res.string.artist),
                LibrarySortType.YEAR to stringResource(Res.string.sort_by_year),
                LibrarySortType.SONG_COUNT to stringResource(Res.string.songs),
                LibrarySortType.LENGTH to stringResource(Res.string.duration),
                LibrarySortType.PLAYTIME to stringResource(Res.string.history_sort_listening_time),
                LibrarySortType.MOST_PLAYED to stringResource(Res.string.collection_sort_most_played),
                LibrarySortType.LAST_USED to stringResource(Res.string.stored_sort_last_used),
                LibrarySortType.RECENTLY_PLAYED to stringResource(Res.string.recently_played),
                LibrarySortType.MANUAL to stringResource(Res.string.manual),
            ),
        empty = stringResource(Res.string.library_empty),
        sortOptions = stringResource(Res.string.sort_options),
        grid = stringResource(Res.string.grid_view),
        list = stringResource(Res.string.list_view),
        artist = stringResource(Res.string.artist),
        loading = stringResource(Res.string.loading),
        search = stringResource(Res.string.search),
        searchPlaceholder = stringResource(Res.string.search_library),
        searchNoResults = stringResource(Res.string.search_no_results),
    )

@Composable
private fun libraryAutoPlaylistLabels(type: String): Pair<String, String>? {
    val resources =
        when (type) {
            "liked" -> Res.string.liked to Res.string.library_favorite_songs
            "downloaded" -> Res.string.filter_downloaded to Res.string.library_offline_songs
            "top100" -> Res.string.my_top_100 to Res.string.library_top_songs
            "cached" -> Res.string.cached_playlist to Res.string.library_cached_songs
            "uploaded" -> Res.string.uploaded_playlist_name to Res.string.library_uploaded_songs
            else -> return null
        }
    return stringResource(resources.first) to stringResource(resources.second)
}

@Composable
fun localizedHiddenLibraryItem(item: HiddenLibraryItem): HiddenLibraryItem =
    when (item.type) {
        HiddenLibraryItemType.AUTO -> {
            val labels = libraryAutoPlaylistLabels(item.id)
            val title = labels?.first ?: BuiltinPlaylist.fromId(item.id)?.let { stringResource(it.title) } ?: item.title
            item.copy(title = title, subtitle = labels?.second ?: item.subtitle)
        }

        HiddenLibraryItemType.PLAYLIST -> {
            val builtin = BuiltinPlaylist.fromId(item.id)
            if (builtin != null) item.copy(title = stringResource(builtin.title)) else item
        }

        else -> {
            item
        }
    }

@Composable
fun libraryAutoPlaylists(hasNewUploads: Boolean = false): List<LibraryAutoPlaylist> {
    val newLabel = stringResource(Res.string.new_label)
    val playlists =
        buildList {
            if (Settings.shared.showLikedPlaylist) {
                val (title, subtitle) = checkNotNull(libraryAutoPlaylistLabels("liked"))
                add(
                    LibraryAutoPlaylist(
                        "liked",
                        title,
                        subtitle,
                        MetrolistIcons.Rounded.FavoriteBorder,
                    ),
                )
            }
            if (Settings.shared.showDownloadedPlaylist) {
                val (title, subtitle) = checkNotNull(libraryAutoPlaylistLabels("downloaded"))
                add(
                    LibraryAutoPlaylist(
                        "downloaded",
                        title,
                        subtitle,
                        MetrolistIcons.Outlined.Download,
                    ),
                )
            }
            if (Settings.shared.showTopPlaylist) {
                val (title, subtitle) = checkNotNull(libraryAutoPlaylistLabels("top100"))
                add(
                    LibraryAutoPlaylist(
                        "top100",
                        title,
                        subtitle,
                        MetrolistIcons.AutoMirrored.Outlined.TrendingUp,
                    ),
                )
            }
            if (Settings.shared.showCachedPlaylist) {
                val (title, subtitle) = checkNotNull(libraryAutoPlaylistLabels("cached"))
                add(
                    LibraryAutoPlaylist(
                        "cached",
                        title,
                        subtitle,
                        MetrolistIcons.Outlined.Cached,
                    ),
                )
            }
            if (Settings.shared.showUploadedPlaylist) {
                val (title, subtitle) = checkNotNull(libraryAutoPlaylistLabels("uploaded"))
                add(
                    LibraryAutoPlaylist(
                        "uploaded",
                        title,
                        subtitle,
                        MetrolistIcons.Outlined.CloudUpload,
                        badge = newLabel.takeIf { hasNewUploads },
                    ),
                )
            }
        }
    return remember(playlists) { playlists }
}

@Composable
fun collectionFilterBarText(
    includeClear: Boolean = false,
    includeManual: Boolean = false,
) = CollectionFilterBarText(
    searchLabel = stringResource(Res.string.stored_search_songs),
    sortLabels =
        buildMap {
            put(CollectionSort.NEWEST, stringResource(Res.string.sort_by_create_date))
            put(CollectionSort.TITLE, stringResource(Res.string.title))
            put(CollectionSort.ARTIST, stringResource(Res.string.artist))
            put(CollectionSort.DURATION, stringResource(Res.string.duration))
            put(CollectionSort.SIZE, stringResource(Res.string.file_size))
            put(CollectionSort.LAST_USED, stringResource(Res.string.stored_sort_last_used))
            put(CollectionSort.MOST_PLAYED, stringResource(Res.string.collection_sort_most_played))
            if (includeManual) {
                put(CollectionSort.MANUAL, stringResource(Res.string.manual))
            }
        },
    sortOptions = stringResource(Res.string.sort_options),
    clear = stringResource(Res.string.clear).takeIf { includeClear },
    reorder = if (includeManual) stringResource(Res.string.playlist_reorder) else "",
    lock = if (includeManual) stringResource(Res.string.playlist_lock) else "",
)

@Composable
fun playlistContentText(useTrackCount: Boolean = false) =
    PlaylistContentText(
        play = stringResource(Res.string.artist_play_all),
        shuffle = stringResource(Res.string.shuffle),
        songCount = { count ->
            pluralStringResource(if (useTrackCount) Res.plurals.n_track else Res.plurals.song_count, count, count)
        },
        suggestions = stringResource(Res.string.suggestions),
    )

@Composable
fun playlistOrderControlsText() =
    PlaylistOrderControlsText(
        sortLabels =
            mapOf(
                PlaylistSongSort.ORIGINAL to stringResource(Res.string.playlist_order_original),
                PlaylistSongSort.DATE_ADDED to stringResource(Res.string.sort_by_create_date),
                PlaylistSongSort.TITLE to stringResource(Res.string.title),
                PlaylistSongSort.ARTIST to stringResource(Res.string.artist),
                PlaylistSongSort.ALBUM to stringResource(Res.string.album),
                PlaylistSongSort.DURATION to stringResource(Res.string.duration),
                PlaylistSongSort.YEAR to stringResource(Res.string.sort_by_year),
                PlaylistSongSort.MOST_PLAYED to stringResource(Res.string.collection_sort_most_played),
                PlaylistSongSort.LAST_USED to stringResource(Res.string.stored_sort_last_used),
                PlaylistSongSort.LISTENING_TIME to stringResource(Res.string.history_sort_listening_time),
            ),
        sortOptions = stringResource(Res.string.sort_options),
        reorder = stringResource(Res.string.playlist_reorder),
        lock = stringResource(Res.string.playlist_lock),
    )

@Composable
fun searchContentText() =
    SearchContentText(
        search = stringResource(Res.string.search),
        suggestions = stringResource(Res.string.suggestions),
        recommended = stringResource(Res.string.recommended),
        recentSearches = stringResource(Res.string.recent_searches),
        recentFromSearches = stringResource(Res.string.recent_from_searches),
        clear = stringResource(Res.string.clear),
        clearHistory = stringResource(Res.string.clear_search_history),
        useSearchText = stringResource(Res.string.use_search_text),
        startTypingToSearch = stringResource(Res.string.start_typing_to_search_music),
        noResultsFound = stringResource(Res.string.search_no_results),
        filterAll = stringResource(Res.string.filter_all),
        filterSongs = stringResource(Res.string.tracks),
        filterAlbums = stringResource(Res.string.albums),
        filterArtists = stringResource(Res.string.artists),
        filterPlaylists = stringResource(Res.string.playlists),
        filterVideos = stringResource(Res.string.filter_videos),
        filterPodcasts = stringResource(Res.string.podcasts),
        browse = stringResource(Res.string.browse),
        verifiedArtists = stringResource(Res.string.verified_artists),
        filterEpisodes = stringResource(Res.string.filter_episodes),
        filterFeaturedPlaylists = stringResource(Res.string.filter_featured_playlists),
        filterCommunityPlaylists = stringResource(Res.string.filter_community_playlists),
        filterProfiles = stringResource(Res.string.profiles),
        topResults = stringResource(Res.string.top_results),
        moreOptions = stringResource(Res.string.more_options),
        clearSection = { title -> stringResource(Res.string.clear_section, title) },
        removeRecentSearchQuestion = stringResource(Res.string.remove_recent_search_question),
        removeRecentSearchDescription = { item -> stringResource(Res.string.remove_recent_search_description, item) },
        removeFromRecentQuestion = stringResource(Res.string.remove_from_recent_question),
        removeRecentItemDescription = { title -> stringResource(Res.string.remove_recent_search_item_description, title) },
        clearRecentSearchesQuestion = stringResource(Res.string.clear_recent_searches_question),
        deleteAllRecentSearchesQuestion = stringResource(Res.string.delete_all_recent_searches_question),
        clearRecentFromSearchesQuestion = stringResource(Res.string.clear_recent_from_searches_question),
        deleteAllRecentFromSearchesQuestion = stringResource(Res.string.delete_all_recent_from_searches_question),
        removeRecentSearchAction = stringResource(Res.string.remove_recent_search_action),
        removeRecentSearchItemAction = stringResource(Res.string.remove_recent_search_item_action),
        delete = stringResource(Res.string.delete),
        cancel = stringResource(Res.string.cancel),
        useSuggestion = stringResource(Res.string.use_suggestion),
        shuffle = stringResource(Res.string.shuffle),
        mix = stringResource(Res.string.mix),
        track = stringResource(Res.string.track),
        album = stringResource(Res.string.album),
        artist = stringResource(Res.string.artist),
        playlist = stringResource(Res.string.playlist),
        podcast = stringResource(Res.string.podcast),
        episode = stringResource(Res.string.episode),
        monthlyAudienceShort = stringResource(Res.string.monthly_audience_short),
        play = stringResource(Res.string.play),
        save = stringResource(Res.string.save),
    )

@Composable
fun searchScreenText() =
    SearchScreenText(
        contentText = searchContentText(),
        searchPlaceholder = stringResource(Res.string.search_songs_artists_podcasts),
        back = stringResource(Res.string.back),
        clear = stringResource(Res.string.clear),
        microphoneContentDescription =
            stringResource(
                if (Settings.shared.voiceSearchEnabled) Res.string.voice_search else Res.string.recognize_music,
            ),
    )
