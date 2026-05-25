package com.practicum.myapplication.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.domain.Creator
import com.practicum.myapplication.domain.TracksRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SearchViewModel(
    private val tracksRepository: TracksRepository
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    private val _history = MutableStateFlow<List<Track>>(emptyList())
    val history = _history.asStateFlow()

    private var lastQuery: String = ""

    init {
        loadHistory()
    }

    fun loadHistory() {
        viewModelScope.launch {
            _history.value = tracksRepository.getHistory()
        }
    }

    fun search(whatSearch: String) {
        if (whatSearch.isBlank()) return
        lastQuery = whatSearch
        viewModelScope.launch {
            try {
                _searchScreenState.update { SearchState.Searching }
                val list = tracksRepository.searchTracks(expression = whatSearch)
                _searchScreenState.update { SearchState.Success(list = list) }
            } catch (e: Exception) {
                _searchScreenState.update { SearchState.Fail(e.message.toString()) }
            }
        }
    }

    fun retry() {
        if (lastQuery.isNotBlank()) search(lastQuery)
    }

    fun onTrackOpened(trackId: Long) {
        viewModelScope.launch {
            tracksRepository.addToHistory(trackId)
            loadHistory()
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            tracksRepository.clearHistory()
            _history.value = emptyList()
        }
    }

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return SearchViewModel(Creator.getTracksRepository()) as T
                }
            }
    }
}
