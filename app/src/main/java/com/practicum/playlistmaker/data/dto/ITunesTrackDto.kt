package com.practicum.playlistmaker.data.dto

import com.google.gson.annotations.SerializedName

data class ITunesTrackDto(
    @SerializedName("trackId") val id: Long,
    @SerializedName("trackName") val trackName: String?,
    @SerializedName("artistName") val artistName: String?,
    @SerializedName("trackTimeMillis") val trackTimeMillis: Int?,
    @SerializedName("artworkUrl100") val artworkUrl100: String?,
)