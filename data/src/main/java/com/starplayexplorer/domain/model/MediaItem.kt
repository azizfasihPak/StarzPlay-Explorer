package com.starplayexplorer.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MediaItem(
    val id: Int,
    val mediaType: String,
    val title: String,
    val description: String,
    val imagePath: String?,
    val backdropPath: String?,
    val releaseDate: String?,
    val voteAverage: Double?,
    val voteCount: Int?,
    val popularity: Double?,
    val knownForDepartment: String?,
    val knownForTitles: List<String>,
    val isPlayable: Boolean
) : Parcelable