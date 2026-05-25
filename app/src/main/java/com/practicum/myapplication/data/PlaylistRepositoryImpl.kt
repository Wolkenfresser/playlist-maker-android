package com.practicum.myapplication.data

import com.practicum.myapplication.data.db.dao.PlaylistDao
import com.practicum.myapplication.data.db.entity.PlaylistEntity
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.domain.PlaylistRepository
import com.practicum.myapplication.domain.model.Playlist
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaylistRepositoryImpl(
    private val playlistDao: PlaylistDao
) : PlaylistRepository {

    override fun getPlaylists(): Flow<List<Playlist>> =
        playlistDao.getPlaylists().map { list -> list.map { it.toPlaylist() } }

    override suspend fun getPlaylistById(id: Long): Playlist? =
        playlistDao.getPlaylistById(id)?.toPlaylist()

    override suspend fun createPlaylist(
        name: String,
        description: String,
        coverUri: String?
    ): Long {
        return playlistDao.insertPlaylist(
            PlaylistEntity(
                name = name,
                description = description,
                coverUri = coverUri,
                trackIds = emptyList(),
                trackCount = 0
            )
        )
    }

    override suspend fun addTrackToPlaylist(playlistId: Long, track: Track): Boolean {
        val entity = playlistDao.getPlaylistById(playlistId) ?: return false
        if (entity.trackIds.contains(track.trackId)) return false
        playlistDao.insertPlaylistTrack(track.toPlaylistTrackEntity())
        val newIds = listOf(track.trackId) + entity.trackIds
        playlistDao.updatePlaylist(
            entity.copy(trackIds = newIds, trackCount = newIds.size)
        )
        return true
    }

    override suspend fun removeTrackFromPlaylist(playlistId: Long, trackId: Long) {
        val entity = playlistDao.getPlaylistById(playlistId) ?: return
        if (!entity.trackIds.contains(trackId)) return
        val newIds = entity.trackIds.filterNot { it == trackId }
        playlistDao.updatePlaylist(
            entity.copy(trackIds = newIds, trackCount = newIds.size)
        )
        val stillUsed = playlistDao.getAllPlaylistsOnce()
            .any { it.trackIds.contains(trackId) }
        if (!stillUsed) {
            playlistDao.deletePlaylistTrack(trackId)
        }
    }

    override suspend fun getPlaylistTracks(playlistId: Long): List<Track> {
        val entity = playlistDao.getPlaylistById(playlistId) ?: return emptyList()
        if (entity.trackIds.isEmpty()) return emptyList()
        val tracks = playlistDao.getTracksByIds(entity.trackIds).associateBy { it.trackId }
        return entity.trackIds.mapNotNull { tracks[it]?.toTrack() }
    }
}
