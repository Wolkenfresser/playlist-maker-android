package com.practicum.myapplication.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.domain.Creator
import com.practicum.myapplication.domain.TracksRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val tracksRepository: TracksRepository
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<Track>>(emptyList())
    val favorites = _favorites.asStateFlow()

    init {
        viewModelScope.launch {
            tracksRepository.favorites().collect { _favorites.value = it }
        }
    }

    fun removeFromFavorites(track: Track) {
        viewModelScope.launch {
            tracksRepository.removeFromFavorites(track)
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return FavoritesViewModel(Creator.getTracksRepository()) as T
                }
            }
    }
}
