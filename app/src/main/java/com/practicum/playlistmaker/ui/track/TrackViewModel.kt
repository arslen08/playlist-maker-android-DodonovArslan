package com.practicum.playlistmaker.ui.track

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlistmaker.MyApplication
import com.practicum.playlistmaker.domain.api.TrackPlayer
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.TrackModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TrackViewModel(
    private val trackId: String,
    private val tracksRepository: TracksRepository,
    private val trackPlayer: TrackPlayer,
) : ViewModel() {

    private val _trackScreenState = MutableStateFlow<TrackScreenState>(TrackScreenState.Loading)
    val trackScreenState: StateFlow<TrackScreenState> = _trackScreenState.asStateFlow()

    private val _playerStatusState = MutableStateFlow(PlayerStatus.Initial)
    val playerStatusState: StateFlow<PlayerStatus> = _playerStatusState.asStateFlow()

    init {
        Log.d("TEST", "init!: $trackId")

        viewModelScope.launch {
            // Заглушка загрузки данных трека (в будущем — через репозиторий)
            delay(2000)
            val mockTrack = TrackModel(
                id = trackId,
                name = "Bohemian Rhapsody",
                author = "Queen",
                pictureUrl = "https://upload.wikimedia.org/wikipedia/en/4/4d/Queen_A_Night_At_The_Opera.png"
            )
            _trackScreenState.value = TrackScreenState.Content(mockTrack)
        }
    }

    private fun getCurrentPlayStatus(): PlayerStatus = _playerStatusState.value

    fun play() {
        trackPlayer.play(
            trackId = trackId,
            statusObserver = object : TrackPlayer.StatusObserver {
                override fun onProgress(progress: Float) {
                    _playerStatusState.value = getCurrentPlayStatus().copy(progress = progress)
                }

                override fun onStop() {
                    _playerStatusState.value = getCurrentPlayStatus().copy(isPlaying = false)
                }

                override fun onPlay() {
                    _playerStatusState.value = getCurrentPlayStatus().copy(isPlaying = true)
                }
            },
        )
    }

    fun pause() {
        trackPlayer.pause(trackId)
    }

    fun seek(position: Float) {
        trackPlayer.seek(trackId, position)
    }

    override fun onCleared() {
        trackPlayer.release(trackId)
    }

    companion object {
        fun getViewModelFactory(trackId: String): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val myApp = this[APPLICATION_KEY] as MyApplication
                val tracksRepository = myApp.provideTracksRepository()
                val trackPlayer = myApp.provideTrackPlayer()

                TrackViewModel(
                    trackId,
                    tracksRepository,
                    trackPlayer,
                )
            }
        }
    }
}