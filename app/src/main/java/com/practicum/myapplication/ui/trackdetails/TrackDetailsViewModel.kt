package com.practicum.myapplication.ui.trackdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.domain.Creator
import com.practicum.myapplication.domain.PlaylistRepository
import com.practicum.myapplication.domain.TracksRepository
import com.practicum.myapplication.domain.model.Playlist
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TrackDetailsState(
    val track: Track? = null,
    val playlists: List<Playlist> = emptyList()
)

class TrackDetailsViewModel(
    private val trackId: Long,
    private val tracksRepository: TracksRepository,
    private val playlistRepository: PlaylistRepository
) : ViewModel() {

    private val _state = MutableStateFlow(TrackDetailsState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val track = tracksRepository.getTrackById(trackId)
            _state.update { it.copy(track = track) }
        }
        viewModelScope.launch {
            playlistRepository.getPlaylists().collect { list ->
                _state.update { it.copy(playlists = list) }
            }
        }
    }

    fun toggleFavorite() {
        val track = _state.value.track ?: return
        viewModelScope.launch {
            if (track.isFavorite) {
                tracksRepository.removeFromFavorites(track)
            } else {
                tracksRepository.addToFavorites(track)
            }
            _state.update { it.copy(track = track.copy(isFavorite = !track.isFavorite)) }
        }
    }

    fun addToPlaylist(playlist: Playlist, onResult: (Boolean, String) -> Unit) {
        val track = _state.value.track ?: return
        viewModelScope.launch {
            val added = playlistRepository.addTrackToPlaylist(playlist.id, track)
            onResult(added, playlist.name)
        }
    }

    companion object {
        fun getViewModelFactory(trackId: Long): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TrackDetailsViewModel(
                        trackId,
                        Creator.getTracksRepository(),
                        Creator.getPlaylistRepository()
                    ) as T
                }
            }
    }
}
