package io.github.museakheeyyy.muse.shared.settings

import io.github.museakheeyyy.muse.shared.ui.navigation.Screen

private val libraryStartupTabs = setOf("LIBRARY", "SONGS", "TRACKS", "FAVORITES", "DOWNLOADS", "ARTISTS", "ALBUMS", "PLAYLISTS", "PODCASTS")

fun defaultOpenTabRoot(current: String): String =
    when (current) {
        "SEARCH" -> "SEARCH"
        in libraryStartupTabs -> "LIBRARY"
        else -> "HOME"
    }

fun defaultOpenTabScreen(current: String): Screen =
    when (current) {
        "FAVORITES" -> {
            Screen.AutoPlaylist("liked")
        }

        "DOWNLOADS" -> {
            Screen.AutoPlaylist("downloaded")
        }

        "MYSTERIOUS" -> {
            Screen.EasterEgg
        }

        else -> {
            when (defaultOpenTabRoot(current)) {
                "SEARCH" -> Screen.Search
                "LIBRARY" -> Screen.Library
                else -> Screen.Home
            }
        }
    }

fun normalizeDefaultOpenTab(
    current: String,
    showHome: Boolean,
    showSearch: Boolean,
    showLibrary: Boolean,
    hidePodcasts: Boolean = false,
): String {
    val tab = current.takeUnless { it == "SONGS" || (it == "PODCASTS" && hidePodcasts) } ?: "LIBRARY"
    val currentCategory =
        when (tab) {
            "HOME" -> 0
            "SEARCH" -> 1
            in libraryStartupTabs -> 2
            else -> -1
        }
    val visible = listOf(showHome, showSearch, showLibrary)
    if (currentCategory in visible.indices && visible[currentCategory]) return tab

    repeat(visible.size) { offset ->
        val index = (currentCategory + offset + 1).mod(visible.size)
        if (visible[index]) {
            return when (index) {
                0 -> "HOME"
                1 -> "SEARCH"
                else -> "LIBRARY"
            }
        }
    }
    return "MYSTERIOUS"
}

fun Settings.updateDefaultOpenTab(tab: String) {
    if (defaultOpenTab != tab) {
        defaultOpenTab = tab
        libraryFilter = LibraryFilterType.DEFAULT
    }
}

fun Settings.initialLibraryFilter(): LibraryFilterType =
    when (libraryFilter) {
        LibraryFilterType.DEFAULT -> {
            when (defaultOpenTab) {
                "TRACKS" -> LibraryFilterType.TRACKS
                "ARTISTS" -> LibraryFilterType.ARTISTS
                "ALBUMS" -> LibraryFilterType.ALBUMS
                "PLAYLISTS" -> LibraryFilterType.PLAYLISTS
                "PODCASTS" -> if (hidePodcasts) LibraryFilterType.ALL else LibraryFilterType.PODCASTS
                else -> LibraryFilterType.ALL
            }
        }

        else -> {
            libraryFilter
        }
    }
