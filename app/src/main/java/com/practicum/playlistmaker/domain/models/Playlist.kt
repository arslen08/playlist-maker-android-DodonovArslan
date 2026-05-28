package com.practicum.playlistmaker.domain.models

data class Playlist(
    val id: Long = 0,
    val name: String,
    val description: String,
    val coverImageUri: String? = null,  // URI обложки плейлиста
    val tracks: List<Track> = emptyList(),
)