package com.starplayexplorer.data.remote.dto


data class MediaDto(
    val id: Int?,
    val media_type: String?,

    // Common
    val adult: Boolean?,
    val backdrop_path: String?,
    val overview: String?,
    val popularity: Double?,
    val poster_path: String?,
    val vote_average: Double?,
    val vote_count: Int?,
    val original_language: String?,

    // Movie
    val title: String?,
    val original_title: String?,
    val release_date: String?,
    val video: Boolean?,

    // TV / Person naming
    val name: String?,
    val original_name: String?,
    val first_air_date: String?,

    // Arrays
    val genre_ids: List<Int>?,
    val origin_country: List<String>?,

    // Person
    val profile_path: String?,
    val gender: Int?,
    val known_for_department: String?,
    val known_for: List<KnownForDto>?
)