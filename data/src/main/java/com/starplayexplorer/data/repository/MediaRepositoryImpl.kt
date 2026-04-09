package com.starplayexplorer.data.repository

import com.starplayexplorer.data.remote.mapper.toMediaItem
import com.starplayexplorer.domain.model.MediaItem
import com.starplayexplorer.data.remote.datasource.RemoteDataSource
import com.starplayexplorer.domain.repository.MediaRepository
import javax.inject.Inject


class MediaRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : MediaRepository {

    override suspend fun searchMulti(query: String): List<MediaItem> {
        return remoteDataSource
            .searchMulti(query)
            .results   // get the results
            .orEmpty()  // set empty list if null
            .map { it.toMediaItem() } // map the dto into domain
    }

    override suspend fun getTrendingAllDay(): List<MediaItem> {
        return remoteDataSource
            .getTrendingAllDay()
            .results
            .orEmpty()
            .map { it.toMediaItem() }
    }
}