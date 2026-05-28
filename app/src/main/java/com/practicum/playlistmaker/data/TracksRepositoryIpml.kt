package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.db.DatabaseMock
import com.practicum.playlistmaker.data.dto.ITunesSearchResponse
import com.practicum.playlistmaker.data.dto.ITunesTrackDto
import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow

class TracksRepositoryImpl(
    private val networkClient: NetworkClient,
    private val database: DatabaseMock,
) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        return if (response.resultCode == 200 && response is ITunesSearchResponse) {
            response.results.mapNotNull { mapToTrack(it) }
        } else {
            emptyList()
        }
    }

    override suspend fun getAllTracks(): List<Track> {
        return searchTracks("")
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

    private fun mapToTrack(dto: ITunesTrackDto): Track? {
        val trackName = dto.trackName ?: return null
        val artistName = dto.artistName ?: return null
        val trackTimeMillis = dto.trackTimeMillis ?: 0
        val seconds = trackTimeMillis / 1000
        val minutes = seconds / 60
        val trackTime = "%02d:%02d".format(minutes, seconds % 60)
        return Track(
            id = dto.id,
            trackName = trackName,
            artistName = artistName,
            trackTime = trackTime,
            image = dto.artworkUrl100 ?: "",
            favorite = false,
            playlistId = 0
        )
    }
}