package com.starplayexplorer.data.remote.api

import com.starplayexplorer.ApiEndpoints
import com.starplayexplorer.data.remote.dto.SearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query
import com.starzplay.data.BuildConfig

interface TmdbApiService {

    @GET(ApiEndpoints.SEARCH_API)
    suspend fun searchMulti(
        @Query("query") query: String,
        @Query("api_key") apiKey: String = BuildConfig.TMDB_API_KEY
    ): SearchResponseDto

    @GET(ApiEndpoints.TRENDING_API) /// Use trending data api to show by default data on screen
    suspend fun getTrendingAllDay(
        @Query("api_key") apiKey: String = BuildConfig.TMDB_API_KEY
    ): SearchResponseDto
}