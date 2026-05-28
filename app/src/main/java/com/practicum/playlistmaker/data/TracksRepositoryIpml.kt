package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.db.DatabaseMock
import com.practicum.playlistmaker.data.dto.TrackDto
import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.data.dto.TracksSearchResponse
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    private val database: DatabaseMock,
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode == 200) {
            return (response as TracksSearchResponse).results
                .filter { it.trackName != null && it.artistName != null }
                .map { mapToTrack(it) }
        } else {
            // Пробрасываем ошибку, чтобы ViewModel показал плейсхолдер ошибки
            throw java.io.IOException(response.errorMessage.ifEmpty { "Server error: ${response.resultCode}" })
        }
    }

    override suspend fun getAllTracks(): List<Track> {
        return emptyList()
    }

    override fun getTrackByNameAndArtist(track: Track): Flow<Track?> {
        return database.getTrackByNameAndArtist(track)
    }

    override fun getFavoriteTracks(): Flow<List<Track>> {
        return database.getFavoriteTracks()
    }

    override suspend fun insertTrackToPlaylist(track: Track, playlistId: Long) {
        database.insertTrack(track.copy(playlistId = playlistId))
    }

    override suspend fun deleteTrackFromPlaylist(track: Track) {
        database.insertTrack(track.copy(playlistId = 0))
    }

    override suspend fun updateTrackFavoriteStatus(track: Track, isFavorite: Boolean) {
        database.insertTrack(track.copy(favorite = isFavorite))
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