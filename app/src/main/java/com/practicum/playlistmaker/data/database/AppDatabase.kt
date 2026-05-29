package com.practicum.playlistmaker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.practicum.playlistmaker.data.database.dao.PlaylistsDao
import com.practicum.playlistmaker.data.database.dao.TracksDao
import com.practicum.playlistmaker.data.database.entity.PlaylistEntity
import com.practicum.playlistmaker.data.database.entity.TrackEntity

@Database(
    entities = [
        TrackEntity::class,
        PlaylistEntity::class,
    ],
    version = 2,  // увеличили версию
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tracksDao(): TracksDao
    abstract fun playlistsDao(): PlaylistsDao

    companion object {
        // Миграция с версии 1 на 2: добавляем колонку coverImageUri
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE playlists ADD COLUMN coverImageUri TEXT DEFAULT NULL")
            }
        }
    }
}