package com.starplayexplorer.data.remote.datasource

import com.starplayexplorer.data.remote.dto.SearchResponseDto

interface RemoteDataSource {
    suspend fun searchMulti(query: String): SearchResponseDto
    suspend fun getTrendingAllDay(): SearchResponseDto
}