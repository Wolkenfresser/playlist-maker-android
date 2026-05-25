package com.practicum.myapplication.data.network

import java.text.SimpleDateFormat
import java.util.Locale

data class Track(
    val trackId: Long,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long,
    val artworkUrl: String,
    val collectionName: String,
    val releaseDate: String,
    val primaryGenreName: String,
    val country: String,
    val previewUrl: String,
    val isFavorite: Boolean = false
) {
    val trackTime: String
        get() = SimpleDateFormat("mm:ss", Locale.getDefault()).format(trackTimeMillis)

    val coverArtwork: String
        get() = if (artworkUrl.contains('/')) artworkUrl.replaceAfterLast('/', "512x512bb.jpg") else artworkUrl

    val releaseYear: String
        get() = if (releaseDate.length >= 4) releaseDate.substring(0, 4) else releaseDate
}
