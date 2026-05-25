package com.practicum.myapplication.domain

import com.practicum.myapplication.data.network.Track
import kotlinx.coroutines.flow.Flow

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
    suspend fun getTrackById(trackId: Long): Track?

    fun favorites(): Flow<List<Track>>
    fun favoriteIds(): Flow<List<Long>>
    suspend fun addToFavorites(track: Track)
    suspend fun removeFromFavorites(track: Track)

    suspend fun addToHistory(trackId: Long)
    suspend fun getHistory(): List<Track>
    suspend fun clearHistory()
}
