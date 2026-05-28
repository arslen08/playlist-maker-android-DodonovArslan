package com.practicum.playlistmaker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.practicum.playlistmaker.data.database.dao.PlaylistsDao
import com.practicum.playlistmaker.data.database.dao.TracksDao
import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.data.database.entity.TrackEntity

@Database(
    entities = [
        TrackEntity::class,
        PlaylistEntity::class,
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tracksDao(): TracksDao
    abstract fun playlistsDao(): PlaylistsDao
}