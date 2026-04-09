package com.starplayexplorer.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.starplayexplorer.domain.usecase.GetTrendingAllDayUseCase
import com.starplayexplorer.domain.usecase.IsInternetAvailableUseCase
import com.starplayexplorer.domain.usecase.SearchMediaUseCase
import com.starplayexplorer.domain.model.MediaCarousel
import com.starplayexplorer.domain.model.MediaItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val searchMediaUseCase: SearchMediaUseCase,
    private val getTrendingAllDayUseCase: GetTrendingAllDayUseCase,
    private val isInternetAvailableUseCase: IsInternetAvailableUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<MainUiState>(MainUiState.Idle)
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null
    var currentQuery: String = ""

    init {
        /// Use trending data to show by default data on screen
        onIntent(MainIntent.LoadInitialTrending)
    }

    fun onIntent(intent: MainIntent) {
        when (intent) {
           is MainIntent.LoadInitialTrending -> {
                loadTrending()
            }

            is MainIntent.OnSearchQueryChanged -> {
                val query = intent.query.trim()
                // If query is same as current — rotation case, ignoring
                if (query == currentQuery) return
                currentQuery = query

                searchJob?.cancel()
                searchJob = viewModelScope.launch {
                    delay(350L)
                    if (query.length >= 2) search(query)
                }
            }

            is MainIntent.ClearSearch -> {
               searchJob?.cancel()
               currentQuery = ""
               loadTrending()
            }
        }
    }

    private fun loadTrending() {
        viewModelScope.launch {
            if (!isInternetAvailableUseCase()) {
                _uiState.value = MainUiState.NoInternet
                return@launch
            }

            _uiState.value = MainUiState.Loading

            runCatching {
                getTrendingAllDayUseCase()
            }.onSuccess { items ->
                _uiState.value = MainUiState.TrendingLoaded(
                    carousels = items.toCarousels()
                )
            }.onFailure { throwable ->
                _uiState.value = MainUiState.Error(
                    message = throwable.message.orEmpty()
                )
            }
        }
    }

    private fun search(query: String) {
        viewModelScope.launch {
            if (!isInternetAvailableUseCase()) {
                _uiState.value = MainUiState.NoInternet
                return@launch
            }

            _uiState.value = MainUiState.Loading

            runCatching {
                searchMediaUseCase(query)
            }.onSuccess { items ->
                _uiState.value = MainUiState.SearchLoaded(
                    query = query,
                    carousels = items.toCarousels()
                )
            }.onFailure { throwable ->
                _uiState.value = MainUiState.Error(
                    message = throwable.message.orEmpty()
                )
            }
        }
    }

    private fun List<MediaItem>.toCarousels(): List<MediaCarousel> {
        return groupBy { it.mediaType }
            .toSortedMap()
            .map { (mediaType, items) ->
                MediaCarousel(
                    mediaType = mediaType,
                    items = items
                )
            }
    }
}