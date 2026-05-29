package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.data.database.toPlaylist
import com.practicum.playlistmaker.data.database.toTrack
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.models.Playlist
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

class PlaylistsRepositoryImpl(
    database: AppDatabase,
) : PlaylistsRepository {

    private val playlistsDao = database.playlistsDao()
    private val tracksDao = database.tracksDao()

    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return combine(
            playlistsDao.getAllPlaylists(),
            tracksDao.getFavoriteTracks() // триггер для пересчёта
        ) { playlists, _ ->
            playlists.map { playlistEntity ->
                val count = runBlocking(Dispatchers.IO) {
                    tracksDao.getTracksCountByPlaylist(playlistEntity.id)
                }
                playlistEntity.toPlaylist().copy(tracksCount = count)
            }
        }.flowOn(Dispatchers.IO)
    }

    override fun getPlaylist(playlistId: Long): Flow<Playlist?> {
        return combine(
            playlistsDao.getPlaylistById(playlistId),
            tracksDao.getTracksByPlaylist(playlistId)
        ) { entity, trackEntities ->
            entity?.toPlaylist(tracks = trackEntities.map { it.toTrack() })?.copy(
                tracksCount = trackEntities.size
            )
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun addNewPlaylist(name: String, description: String, coverImageUri: String?) {
        playlistsDao.insertPlaylist(
            PlaylistEntity(name = name, description = description, coverImageUri = coverImageUri)
        )
    }

    override suspend fun deletePlaylistById(id: Long) {
        playlistsDao.deletePlaylistById(id)
    }
}