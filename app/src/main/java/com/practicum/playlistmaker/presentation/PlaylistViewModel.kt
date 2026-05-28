package com.practicum.playlistmaker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlistmaker.MyApplication
import com.practicum.playlistmaker.data.PlaylistsRepositoryImpl
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.domain.api.PlaylistsRepository
import com.practicum.playlistmaker.domain.models.Playlist
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlaylistViewModel(
    private val playlistsRepository: PlaylistsRepository,
    private val tracksRepository: TracksRepositoryImpl,
    private val playlistId: Long,
) : ViewModel() {

    private val _playlist = MutableStateFlow<Playlist?>(null)
    val playlist = _playlist.asStateFlow()

    init {
        viewModelScope.launch {
            playlistsRepository.getPlaylist(playlistId).collect { pl ->
                _playlist.value = pl
            }
        }
    }

    fun removeTrackFromPlaylist(track: Track) {
        viewModelScope.launch(Dispatchers.IO) {
            tracksRepository.deleteTrackFromPlaylist(track)
        }
    }

    companion object {
        fun getViewModelFactory(playlistId: Long): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val myApp = this[APPLICATION_KEY] as MyApplication
                PlaylistViewModel(
                    playlistsRepository = PlaylistsRepositoryImpl(myApp.database),
                    tracksRepository = TracksRepositoryImpl(
                        networkClient = com.practicum.playlistmaker.data.network.RetrofitNetworkClient(),
                        database = myApp.database
                    ),
                    playlistId = playlistId
                )
            }
        }
    }
}