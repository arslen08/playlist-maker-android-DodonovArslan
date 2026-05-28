package com.practicum.playlistmaker.data.network

import com.practicum.playlistmaker.data.dto.ITunesSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ITunesApiService {
    @GET("search")
    suspend fun searchTracks(
        @Query("term") term: String,
        @Query("entity") entity: String = "song"
    ): ITunesSearchResponse
}