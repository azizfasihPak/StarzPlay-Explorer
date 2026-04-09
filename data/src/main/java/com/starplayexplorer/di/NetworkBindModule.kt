package com.starplayexplorer.di

import com.starplayexplorer.network.NetworkMonitor
import com.starplayexplorer.network.NetworkMonitorImp
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkBindModule {

    @Binds
    @Singleton
    abstract fun bindNetworkMonitor(
        networkMonitorImp: NetworkMonitorImp
    ): NetworkMonitor
}