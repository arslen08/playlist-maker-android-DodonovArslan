package com.practicum.playlistmaker

import com.practicum.playlistmaker.creator.Storage
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.data.db.DatabaseMock
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.domain.api.TracksRepository

// Creator оставлен для обратной совместимости. Не использовать с DatabaseMock здесь,
// потому что это создаст новую базу. Везде, где нужна общая база — берите через MyApplication.
object Creator {

    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(
            networkClient = RetrofitNetworkClient(Storage()),
            database = DatabaseMock() // отдельная локальная база — для legacy-вызовов
        )
    }
}