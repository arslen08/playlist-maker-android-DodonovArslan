package com.practicum.playlistmaker.domain.models

data class Track(
    val id: Long,
    val trackName: String,
    val artistName: String,
    val trackTime: String,
    val image: String,
    val previewUrl: String = "",
    var favorite: Boolean = false,
    var playlistId: Long = 0,
)