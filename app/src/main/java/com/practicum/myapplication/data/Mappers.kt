package com.practicum.myapplication.data

import com.practicum.myapplication.data.db.entity.PlaylistEntity
import com.practicum.myapplication.data.db.entity.PlaylistTrackEntity
import com.practicum.myapplication.data.db.entity.TrackEntity
import com.practicum.myapplication.data.dto.TrackDto
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.domain.model.Playlist

fun TrackDto.toTrack(isFavorite: Boolean = false): Track = Track(
    trackId = trackId,
    trackName = trackName,
    artistName = artistName,
    trackTimeMillis = trackTimeMillis,
    artworkUrl = artworkUrl,
    collectionName = collectionName,
    releaseDate = releaseDate,
    primaryGenreName = primaryGenreName,
    country = country,
    previewUrl = previewUrl,
    isFavorite = isFavorite
)

fun Track.toTrackEntity(): TrackEntity = TrackEntity(
    trackId = trackId,
    trackName = trackName,
    artistName = artistName,
    trackTimeMillis = trackTimeMillis,
    artworkUrl = artworkUrl,
    collectionName = collectionName,
    releaseDate = releaseDate,
    primaryGenreName = primaryGenreName,
    country = country,
    previewUrl = previewUrl,
    addedAt = System.currentTimeMillis()
)

fun TrackEntity.toTrack(): Track = Track(
    trackId = trackId,
    trackName = trackName,
    artistName = artistName,
    trackTimeMillis = trackTimeMillis,
    artworkUrl = artworkUrl,
    collectionName = collectionName,
    releaseDate = releaseDate,
    primaryGenreName = primaryGenreName,
    country = country,
    previewUrl = previewUrl,
    isFavorite = true
)

fun Track.toPlaylistTrackEntity(): PlaylistTrackEntity = PlaylistTrackEntity(
    trackId = trackId,
    trackName = trackName,
    artistName = artistName,
    trackTimeMillis = trackTimeMillis,
    artworkUrl = artworkUrl,
    collectionName = collectionName,
    releaseDate = releaseDate,
    primaryGenreName = primaryGenreName,
    country = country,
    previewUrl = previewUrl
)

fun PlaylistTrackEntity.toTrack(): Track = Track(
    trackId = trackId,
    trackName = trackName,
    artistName = artistName,
    trackTimeMillis = trackTimeMillis,
    artworkUrl = artworkUrl,
    collectionName = collectionName,
    releaseDate = releaseDate,
    primaryGenreName = primaryGenreName,
    country = country,
    previewUrl = previewUrl
)

fun PlaylistEntity.toPlaylist(): Playlist = Playlist(
    id = id,
    name = name,
    description = description,
    coverUri = coverUri,
    trackIds = trackIds,
    trackCount = trackCount
)
