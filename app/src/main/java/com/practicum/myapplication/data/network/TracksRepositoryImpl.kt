package com.practicum.myapplication.data.network

import com.practicum.myapplication.data.datastore.SearchHistoryStorage
import com.practicum.myapplication.data.db.dao.TrackDao
import com.practicum.myapplication.data.dto.TracksSearchRequest
import com.practicum.myapplication.data.dto.TracksSearchResponse
import com.practicum.myapplication.data.toTrack
import com.practicum.myapplication.data.toTrackEntity
import com.practicum.myapplication.domain.NetworkClient
import com.practicum.myapplication.domain.TracksRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.io.IOException

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    private val trackDao: TrackDao,
    private val searchHistoryStorage: SearchHistoryStorage
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != 200) {
            throw IOException("Network error: code ${response.resultCode}")
        }
        val favoriteIds = trackDao.getFavoriteIds().first().toSet()
        return (response as TracksSearchResponse).results.map {
            it.toTrack(isFavorite = favoriteIds.contains(it.trackId))
        }
    }

    override suspend fun getTrackById(trackId: Long): Track? {
        val dto = networkClient.getById(trackId) ?: return null
        val favoriteIds = trackDao.getFavoriteIds().first().toSet()
        return dto.toTrack(isFavorite = favoriteIds.contains(trackId))
    }

    override fun favorites(): Flow<List<Track>> =
        trackDao.getAll().map { list -> list.map { it.toTrack() } }

    override fun favoriteIds(): Flow<List<Long>> = trackDao.getFavoriteIds()

    override suspend fun addToFavorites(track: Track) {
        trackDao.insert(track.toTrackEntity())
    }

    override suspend fun removeFromFavorites(track: Track) {
        trackDao.deleteById(track.trackId)
    }

    override suspend fun addToHistory(trackId: Long) {
        searchHistoryStorage.addTrack(trackId)
    }

    override suspend fun getHistory(): List<Track> {
        val ids = searchHistoryStorage.getHistoryIds()
        val favoriteIds = trackDao.getFavoriteIds().first().toSet()
        val result = mutableListOf<Track>()
        for (id in ids) {
            networkClient.getById(id)
                ?.toTrack(isFavorite = favoriteIds.contains(id))
                ?.let { result.add(it) }
        }
        return result
    }

    override suspend fun clearHistory() {
        searchHistoryStorage.clear()
    }
}
