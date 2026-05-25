package com.practicum.playlistmaker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlistmaker.MyApplication
import com.practicum.playlistmaker.data.PlaylistsRepositoryImpl
import com.practicum.playlistmaker.data.db.DatabaseMock
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Playlist
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class TrackDetailsViewModel(
    private val trackId: Long,
    private val tracksRepository: TracksRepository,
    private val playlistsRepository: PlaylistsRepository,
    private val database: DatabaseMock,
) : ViewModel() {

    private val _track = MutableStateFlow<Track?>(null)
    val track = _track.asStateFlow()

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists = _playlists.asStateFlow()

    init {
        // Подтягиваем трек из кеша
        _track.value = database.getCachedTrack(trackId)

        // Подгружаем список плейлистов
        viewModelScope.launch {
            playlistsRepository.getAllPlaylists().collect { list ->
                _playlists.value = list
            }
        }
    }

    fun toggleFavorite() {
        val current = _track.value ?: return
        val newStatus = !current.favorite
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.updateTrackFavoriteStatus(current, newStatus)
            // Обновим локальный стейт
            _track.value = current.copy(favorite = newStatus)
        }
    }

    fun addToPlaylist(playlistId: Long) {
        val current = _track.value ?: return
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.insertTrackToPlaylist(current, playlistId)
            _track.value = current.copy(playlistId = playlistId)
            // Обновим список плейлистов чтобы количество треков пересчиталось
            _playlists.value = playlistsRepository.getAllPlaylists().first()
        }
    }

    companion object {
        fun getViewModelFactory(trackId: Long): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val myApp = this[APPLICATION_KEY] as MyApplication
                TrackDetailsViewModel(
                    trackId = trackId,
                    tracksRepository = myApp.provideTracksRepository(),
                    playlistsRepository = PlaylistsRepositoryImpl(myApp.database),
                    database = myApp.database
                )
            }
        }
    }
}