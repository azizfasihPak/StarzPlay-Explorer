package com.starplayexplorer.di

import com.starplayexplorer.data.remote.datasource.RemoteDataSource
import com.starplayexplorer.data.remote.datasource.RemoteDataSourceImpl
import com.starplayexplorer.domain.repository.MediaRepository
import com.starplayexplorer.data.repository.MediaRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRemoteDataSource(
        impl: RemoteDataSourceImpl
    ): RemoteDataSource

    @Binds
    @Singleton
    abstract fun bindMediaRepository(
        impl: MediaRepositoryImpl
    ): MediaRepository
}