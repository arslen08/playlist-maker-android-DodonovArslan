package com.practicum.playlistmaker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.practicum.playlistmaker.MyApplication
import com.practicum.playlistmaker.data.SearchHistoryRepositoryImpl
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.domain.models.Word
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class SearchViewModel(
    private val tracksRepository: TracksRepository,
    private val searchHistoryRepository: SearchHistoryRepositoryImpl,
    private val cacheTracks: (List<Track>) -> Unit,
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    private var lastQuery: String = ""

    init {
        viewModelScope.launch {
            _searchQuery
                .debounce(1000)
                .distinctUntilChanged()
                .collect { query ->
                    if (query.isNotEmpty()) {
                        performSearch(query)
                    }
                }
        }
    }

    fun updateQuery(query: String) {
        _searchQuery.value = query
    }

    private fun performSearch(request: String) {
        lastQuery = request
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _searchScreenState.update { SearchState.Searching }
                searchHistoryRepository.addToHistory(Word(word = request))
                val list = tracksRepository.searchTracks(expression = request)
                cacheTracks(list)
                if (list.isEmpty()) {
                    _searchScreenState.update { SearchState.Empty }
                } else {
                    _searchScreenState.update { SearchState.Success(foundList = list) }
                }
            } catch (e: Exception) {
                _searchScreenState.update { SearchState.Fail(e.message ?: "Ошибка сети") }
            }
        }
    }

    fun retry() {
        if (lastQuery.isNotEmpty()) performSearch(lastQuery)
    }

    fun clearSearch() {
        _searchScreenState.update { SearchState.Initial }
        _searchQuery.value = ""
        lastQuery = ""
    }

    suspend fun getHistoryList(): List<Word> = searchHistoryRepository.getHistoryRequests()

    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val myApp = this[APPLICATION_KEY] as MyApplication
                SearchViewModel(
                    tracksRepository = myApp.provideTracksRepository(),
                    searchHistoryRepository = SearchHistoryRepositoryImpl(myApp.searchHistoryPreferences),
                    cacheTracks = { tracks -> myApp.cacheTracks(tracks) }
                )
            }
        }
    }
}