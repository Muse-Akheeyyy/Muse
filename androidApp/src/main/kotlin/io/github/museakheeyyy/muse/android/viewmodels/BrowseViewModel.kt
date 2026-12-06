package io.github.museakheeyyy.muse.android.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.museakheeyyy.muse.shared.viewmodels.BrowseViewModel as SharedBrowseViewModel

class BrowseViewModel(
    browseId: String,
    params: String?,
    title: String?,
    artistId: String?,
) : ViewModel() {
    val shared = SharedBrowseViewModel(browseId, params, title, viewModelScope, artistId = artistId)
}
