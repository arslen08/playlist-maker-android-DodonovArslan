package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.db.DatabaseMock
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import com.practicum.playlistmaker.domain.models.Word

class SearchHistoryRepositoryImpl(
    private val database: DatabaseMock
) : SearchHistoryRepository {

    override fun getHistoryRequests(): List<Word> {
        return database.getHistoryRequests()
    }

    override fun addToHistory(word: Word) {
        database.addToHistory(word)
    }
}