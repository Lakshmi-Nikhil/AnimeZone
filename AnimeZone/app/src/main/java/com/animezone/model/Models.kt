package com.animezone.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// ─── Anime model (from Jikan API) ───────────────────────────────────────────

@Parcelize
data class Anime(
    val malId: Int,
    val title: String,
    val titleEnglish: String?,
    val synopsis: String?,
    val imageUrl: String,
    val score: Double?,
    val episodes: Int?,
    val status: String?,
    val genres: List<String>,
    val year: Int?,
    val rank: Int?
) : Parcelable

// ─── Story model ─────────────────────────────────────────────────────────────

data class Story(
    val id: Int,
    val animeTitle: String,
    val thumbnailUrl: String,
    val storyImageUrl: String,
    var isWatched: Boolean = false
)

// ─── Jikan API response wrappers ─────────────────────────────────────────────

data class AnimeListResponse(
    val data: List<AnimeRaw>,
    val pagination: Pagination?
)

data class AnimeDetailResponse(
    val data: AnimeRaw
)

data class Pagination(
    val lastVisiblePage: Int,
    val hasNextPage: Boolean
)

data class AnimeRaw(
    val malId: Int,
    val title: String,
    val titleEnglish: String?,
    val synopsis: String?,
    val images: Images?,
    val score: Double?,
    val episodes: Int?,
    val status: String?,
    val genres: List<Genre>?,
    val year: Int?,
    val rank: Int?
) {
    fun toAnime() = Anime(
        malId = malId,
        title = title,
        titleEnglish = titleEnglish,
        synopsis = synopsis,
        imageUrl = images?.jpg?.largeImageUrl ?: images?.jpg?.imageUrl ?: "",
        score = score,
        episodes = episodes,
        status = status,
        genres = genres?.map { it.name } ?: emptyList(),
        year = year,
        rank = rank
    )
}

data class Images(val jpg: JpgImage?)
data class JpgImage(val imageUrl: String?, val largeImageUrl: String?)
data class Genre(val malId: Int, val name: String)
