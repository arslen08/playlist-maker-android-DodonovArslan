package com.practicum.playlistmaker

import android.app.Application
import com.practicum.playlistmaker.creator.Storage
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.data.player.TrackPlayerImpl
import com.practicum.playlistmaker.domain.api.TrackPlayer
import com.practicum.playlistmaker.domain.api.TracksRepository

class MyApplication : Application() {

    fun provideTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient(Storage()))
    }

    fun provideTrackPlayer(): TrackPlayer {
        return TrackPlayerImpl()
    }
}