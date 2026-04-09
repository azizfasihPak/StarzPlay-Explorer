package com.starplayexplorer.ui.main

sealed interface MainIntent {
    object LoadInitialTrending : MainIntent
    data class OnSearchQueryChanged(val query: String) : MainIntent
    object ClearSearch : MainIntent
}