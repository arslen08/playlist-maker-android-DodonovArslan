package com.practicum.playlistmaker.domain.api

import com.practicum.playlistmaker.domain.models.Playlist
import kotlinx.coroutines.flow.Flow

interface PlaylistsRepository {
    fun getAllPlaylists(): Flow<List<Playlist>>
    fun getPlaylist(playlistId: Long): Flow<Playlist?>
    suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String? = null)
    suspend fun deletePlaylistById(id: Long)
}