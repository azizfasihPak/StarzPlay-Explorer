package com.starplayexplorer.domain.repository

import com.starplayexplorer.domain.model.MediaItem

interface MediaRepository {
    suspend fun searchMulti(query: String): List<MediaItem>
    suspend fun getTrendingAllDay(): List<MediaItem>
}