package com.practicum.playlistmaker.data.dto

data class ITunesSearchResponse(
    val resultCount: Int,
    val results: List<ITunesTrackDto>
) : BaseResponse()