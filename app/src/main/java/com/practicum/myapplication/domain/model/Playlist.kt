package com.practicum.myapplication.domain.model

data class Playlist(
    val id: Long = 0,
    val name: String,
    val description: String,
    val coverUri: String?,
    val trackIds: List<Long> = emptyList(),
    val trackCount: Int = 0
)
