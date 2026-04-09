package com.starplayexplorer.data.remote.mapper

import com.starplayexplorer.domain.model.MediaItem
import com.starplayexplorer.data.remote.dto.MediaDto

fun MediaDto.toMediaItem(): MediaItem {
    val resolvedTitle = when (media_type) {
        "movie" -> title.orEmpty()
        "tv" -> name.orEmpty()
        "person" -> name.orEmpty()
        else -> title ?: name.orEmpty()
    }

    val resolvedImagePath = when (media_type) {
        "person" -> profile_path
        else -> poster_path
    }

    val knownForTitles = known_for
        ?.mapNotNull { it.title ?: it.name } // get the title or name
        ?.filter { it.isNotBlank() } /// filter result to not be blank
        .orEmpty() // whole above null then empty string

    val resolvedDescription = when (media_type) {
        "person" -> when {
            knownForTitles.isNotEmpty() ->
                "Known for: ${knownForTitles.joinToString(", ")}"
            !known_for_department.isNullOrBlank() ->
                known_for_department
            else -> ""
        }
        else -> overview.orEmpty()
    }

    return MediaItem(
        id = id ?: 0,
        mediaType = media_type.orEmpty(),
        title = resolvedTitle,
        description = resolvedDescription,
        imagePath = resolvedImagePath,
        backdropPath = backdrop_path,
        releaseDate = release_date ?: first_air_date,
        voteAverage = vote_average,
        voteCount = vote_count,
        popularity = popularity,
        knownForDepartment = known_for_department,
        knownForTitles = knownForTitles,
        isPlayable = media_type == "movie" || media_type == "tv"
    )
}