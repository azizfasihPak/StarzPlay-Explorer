package com.starplayexplorer.data.remote.datasource

import com.starplayexplorer.data.remote.api.TmdbApiService
import com.starplayexplorer.data.remote.dto.SearchResponseDto
import javax.inject.Inject


class RemoteDataSourceImpl @Inject constructor(
    private val apiService: TmdbApiService
) : RemoteDataSource {

    override suspend fun searchMulti(query: String): SearchResponseDto {
        return apiService.searchMulti(query = query)
    }

    override suspend fun getTrendingAllDay(): SearchResponseDto {
        return apiService.getTrendingAllDay()
    }
}