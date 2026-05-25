package com.practicum.playlistmaker

import android.app.Application
import com.practicum.playlistmaker.creator.Storage
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.data.db.DatabaseMock
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.domain.api.TracksRepository

class MyApplication : Application() {

    val database: DatabaseMock by lazy { DatabaseMock() }

    fun provideTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(
            networkClient = RetrofitNetworkClient(Storage()),
            database = database
        )
    }
}