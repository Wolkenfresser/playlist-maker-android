package com.practicum.myapplication.ui.playlists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.myapplication.data.storage.ImageStorage
import com.practicum.myapplication.domain.Creator
import com.practicum.myapplication.domain.PlaylistRepository
import kotlinx.coroutines.launch

class CreatePlaylistViewModel(
    private val playlistRepository: PlaylistRepository,
    private val imageStorage: ImageStorage
) : ViewModel() {

    fun createPlaylist(
        name: String,
        description: String,
        coverUri: String?,
        onCreated: () -> Unit
    ) {
        viewModelScope.launch {
            // Копируем обложку во внутреннее хранилище, чтобы она не пропадала
            // после перезапуска приложения (доступ к content:// uri теряется).
            val savedCover = coverUri?.let { imageStorage.saveCover(it) }
            playlistRepository.createPlaylist(name.trim(), description.trim(), savedCover)
            onCreated()
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return CreatePlaylistViewModel(
                        Creator.getPlaylistRepository(),
                        Creator.getImageStorage()
                    ) as T
                }
            }
    }
}
