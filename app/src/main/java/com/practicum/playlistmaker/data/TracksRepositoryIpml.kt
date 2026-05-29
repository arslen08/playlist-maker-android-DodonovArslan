package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.database.toEntity
import com.practicum.playlistmaker.data.database.toTrack
import com.practicum.playlistmaker.data.dto.TrackDto
import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.data.dto.TracksSearchResponse
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    database: AppDatabase,
) : TracksRepository {

    private val dao = database.tracksDao()

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode == 200) {
            return (response as TracksSearchResponse).results
                .filter { it.trackName != null && it.artistName != null }
                .map { mapToTrack(it) }
        } else {
            throw java.io.IOException(response.errorMessage.ifEmpty { "Server error: ${response.resultCode}" })
        }
    }

    override suspend fun getAllTracks(): List<Track> = emptyList()

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return dao.getTrackByNameAndArtist(track.trackName, track.artistName)
            .map { it?.toTrack() }
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return dao.getFavoriteTracks().map { list -> list.map { it.toTrack() } }
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        dao.insertTrack(track.copy(playlistId = playlistId).toEntity())
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        dao.insertTrack(track.copy(playlistId = 0).toEntity())
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        dao.insertTrack(track.copy(favorite = isFavorite).toEntity())
    }

    // Подтянуть актуальное состояние трека из БД (favorite/playlistId)
    suspend fun getStoredTrackById(id: Long): Track? {
        return dao.getTrackById(id)?.toTrack()
    }

    private fun mapToTrack(dto: TrackDto): Track {
        val trackTime = SimpleDateFormat("mm:ss", Locale.getDefault())
            .format(dto.trackTimeMillis)
        return Track(
            id = dto.id,
            trackName = dto.trackName ?: "",
            artistName = dto.artistName ?: "",
            trackTime = trackTime,
            image = dto.image ?: "",
            previewUrl = dto.previewUrl ?: "",
            favorite = false,
            playlistId = 0
        )
    }
}