package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.data.database.toPlaylist
import com.practicum.playlistmaker.data.database.toTrack
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.models.Playlist
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class PlaylistsRepositoryImpl(
    database: AppDatabase,
) : PlaylistsRepository {

    private val playlistsDao = database.playlistsDao()
    private val tracksDao = database.tracksDao()

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        // Комбинируем плейлисты и все треки, чтобы пересчитать содержимое
        return combine(
            playlistsDao.getAllPlaylists(),
            tracksDao.getFavoriteTracks() // триггер для пересчёта (можно любой Flow)
        ) { playlists, _ ->
            playlists.map { it.toPlaylist() }
        }
    }

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return combine(
            playlistsDao.getPlaylistById(playlistId),
            tracksDao.getTracksByPlaylist(playlistId)
        ) { entity, trackEntities ->
            entity?.toPlaylist(tracks = trackEntities.map { it.toTrack() })
        }
    }

    override suspend fun addNewPlaylist(name: String, description: String) {
        playlistsDao.insertPlaylist(
            PlaylistEntity(name = name, description = description)
        )
    }

    override suspend fun deletePlaylistById(id: Long) {
        playlistsDao.deletePlaylistById(id)
    }
}