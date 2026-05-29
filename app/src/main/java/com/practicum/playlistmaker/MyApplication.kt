package com.practicum.playlistmaker

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.data.database.AppDatabase
import com.practicum.playlistmaker.data.network.RetrofitNetworkClient
import com.practicum.playlistmaker.data.preferences.SearchHistoryPreferences
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "search_history")

class MyApplication : Application() {

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "playlists_maker"
        )
            .addMigrations(AppDatabase.MIGRATION_1_2)  // добавляем миграцию
            .build()
    }

    val searchHistoryPreferences: SearchHistoryPreferences by lazy {
        SearchHistoryPreferences(dataStore)
    }

    val searchedTracksCache = mutableMapOf<Long, Track>()

    fun cacheTracks(tracks: List<Track>) {
        tracks.forEach { searchedTracksCache[it.id] = it }
    }

    fun getCachedTrack(id: Long): Track? = searchedTracksCache[id]

    fun provideTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(
            networkClient = RetrofitNetworkClient(),
            database = database
        )
    }
}