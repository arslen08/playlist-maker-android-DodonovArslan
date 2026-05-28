package com.practicum.playlistmaker.domain.api

import com.practicum.playlistmaker.domain.models.Word

interface SearchHistoryRepository {
    suspend fun getHistoryRequests(): List<Word>
    fun addToHistory(word: Word)
}