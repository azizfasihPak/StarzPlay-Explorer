package com.starplayexplorer.domain.usecase

import com.starplayexplorer.domain.model.MediaItem
import com.starplayexplorer.domain.repository.MediaRepository
import javax.inject.Inject

class GetTrendingAllDayUseCase @Inject constructor(
    private val repository: MediaRepository
) {
    suspend operator fun invoke(): List<MediaItem> {
        return repository.getTrendingAllDay()
    }
}