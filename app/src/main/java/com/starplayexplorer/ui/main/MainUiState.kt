package com.starplayexplorer.ui.main

import com.starplayexplorer.domain.model.MediaCarousel


sealed interface MainUiState {
    object Idle : MainUiState
    data object Loading : MainUiState

    data class TrendingLoaded(
        val carousels: List<MediaCarousel>
    ) : MainUiState

    data class SearchLoaded(
        val query: String,
        val carousels: List<MediaCarousel>
    ) : MainUiState

    data class Error(
        val message: String
    ) : MainUiState

    object NoInternet : MainUiState

}