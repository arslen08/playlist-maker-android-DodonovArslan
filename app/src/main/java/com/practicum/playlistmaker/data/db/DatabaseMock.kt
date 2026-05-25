package com.practicum.playlistmaker.data.db

import com.practicum.playlistmaker.domain.models.Playlist
import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.domain.models.Word
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DatabaseMock {

    private val historyList = mutableListOf<Word>()
    private val playlists = mutableListOf<Playlist>()
    private val tracks = mutableListOf<Track>()

    // Кеш последних найденных треков (для передачи в TrackDetails)
    private val searchedTracks = mutableMapOf<Long, Track>()

    // ------------------ История поиска ------------------

    fun getHistoryRequests(): List<Word> = historyList.toList()

    fun addToHistory(word: Word) {
        val existing = historyList.find { it.word == word.word }
        if (existing != null) {
            existing.count++
            historyList.remove(existing)
            historyList.add(0, existing)
        } else {
            historyList.add(0, word)
        }
        while (historyList.size > 10) {
            historyList.removeAt(historyList.size - 1)
        }
    }

    // ------------------ Кеш найденных треков ------------------

    fun cacheSearchedTracks(list: List<Track>) {
        list.forEach { searchedTracks[it.id] = it }
    }

    fun getCachedTrack(id: Long): Track? {
        // Сначала ищем в треках, сохранённых в БД (там актуальное состояние favorite/playlistId)
        return tracks.find { it.id == id } ?: searchedTracks[id]
    }

    // ------------------ Плейлисты ------------------

    fun getAllPlaylists(): Flow<List<Playlist>> = flow {
        delay(300)
        val result = playlists.map { playlist ->
            val playlistTracks = tracks.filter { it.playlistId == playlist.id }
            playlist.copy(tracks = playlistTracks)
        }
        emit(result)
    }

    fun getPlaylist(id: Long): Flow<Playlist?> = flow {
        emit(playlists.find { it.id == id })
    }

    fun addNewPlaylist(name: String, description: String) {
        playlists.add(
            Playlist(
                id = playlists.size.toLong() + 1,
                name = name,
                description = description,
                tracks = emptyList()
            )
        )
    }

    fun deletePlaylistById(playlistId: Long) {
        playlists.removeAll { it.id == playlistId }
    }

    // ------------------ Треки ------------------

    fun insertTrack(track: Track) {
        tracks.removeAll { it.id == track.id }
        tracks.add(track)
        // Обновим и в кеше
        searchedTracks[track.id] = track
    }

    fun getTrackByNameAndArtist(track: Track): Flow<Track?> = flow {
        emit(tracks.find { it.trackName == track.trackName && it.artistName == track.artistName })
    }

    fun getFavoriteTracks(): Flow<List<Track>> = flow {
        delay(200)
        emit(tracks.filter { it.favorite })
    }

    fun deleteTracksByPlaylistId(playlistId: Long) {
        tracks.removeAll { it.playlistId == playlistId }
    }

    fun deleteTrackFromPlaylist(trackId: Long) {
        tracks.removeAll { it.id == trackId }
    }
}