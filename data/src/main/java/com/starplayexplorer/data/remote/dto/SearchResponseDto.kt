package com.starplayexplorer.data.remote.dto

data class SearchResponseDto(
    val page: Int?,
    val results: List<MediaDto>?,
    val total_pages: Int?,
    val total_results: Int?
)