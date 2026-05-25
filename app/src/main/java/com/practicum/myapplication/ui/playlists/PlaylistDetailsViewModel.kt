package com.practicum.myapplication.ui.playlists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.domain.Creator
import com.practicum.myapplication.domain.PlaylistRepository
import com.practicum.myapplication.domain.model.Playlist
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PlaylistDetailsState(
    val playlist: Playlist? = null,
    val tracks: List<Track> = emptyList()
)

class PlaylistDetailsViewModel(
    private val playlistId: Long,
    private val playlistRepository: PlaylistRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PlaylistDetailsState())
    val state = _state.asStateFlow()

    init {
        reload()
    }

    private fun reload() {
        viewModelScope.launch {
            val playlist = playlistRepository.getPlaylistById(playlistId)
            val tracks = playlistRepository.getPlaylistTracks(playlistId)
            _state.update { it.copy(playlist = playlist, tracks = tracks) }
        }
    }

    fun removeTrack(trackId: Long) {
        viewModelScope.launch {
            playlistRepository.removeTrackFromPlaylist(playlistId, trackId)
            reload()
        }
    }

    companion object {
        fun getViewModelFactory(playlistId: Long): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PlaylistDetailsViewModel(
                        playlistId,
                        Creator.getPlaylistRepository()
                    ) as T
                }
            }
    }
}
