package com.starplayexplorer.domain.usecase

import com.starplayexplorer.network.NetworkMonitor
import javax.inject.Inject

class IsInternetAvailableUseCase @Inject constructor(
    private val networkMonitor: NetworkMonitor
) {
    operator fun invoke(): Boolean = networkMonitor.isInternetAvailable()
}