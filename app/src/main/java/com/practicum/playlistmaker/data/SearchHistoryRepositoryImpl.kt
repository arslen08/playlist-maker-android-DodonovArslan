package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.preferences.SearchHistoryPreferences
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import com.practicum.playlistmaker.domain.models.Word

class SearchHistoryRepositoryImpl(
    private val preferences: SearchHistoryPreferences,
) : SearchHistoryRepository {

    override suspend fun getHistoryRequests(): List<Word> {
        return preferences.getEntries().map { Word(word = it) }
    }

    override fun addToHistory(word: Word) {
        preferences.addEntry(word.word)
    }
}