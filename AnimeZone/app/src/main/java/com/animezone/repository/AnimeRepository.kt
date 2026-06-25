package com.animezone.repository

import com.animezone.model.Anime
import com.animezone.model.Story
import com.animezone.network.ApiClient

// ─── Result wrapper ───────────────────────────────────────────────────────────

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

// ─── Repository ───────────────────────────────────────────────────────────────

class AnimeRepository {

    private val api = ApiClient.service

    suspend fun getTopAnime(): Result<List<Anime>> {
        return try {
            val response = api.getTopAnime()
            if (response.isSuccessful) {
                val animes = response.body()?.data?.map { it.toAnime() } ?: emptyList()
                Result.Success(animes)
            } else {
                Result.Error("Failed to load: ${response.code()}")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun searchAnime(query: String): Result<List<Anime>> {
        return try {
            val response = api.searchAnime(query)
            if (response.isSuccessful) {
                val animes = response.body()?.data?.map { it.toAnime() } ?: emptyList()
                Result.Success(animes)
            } else {
                Result.Error("Search failed: ${response.code()}")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getAnimeDetail(id: Int): Result<Anime> {
        return try {
            val response = api.getAnimeDetail(id)
            if (response.isSuccessful) {
                val anime = response.body()?.data?.toAnime()
                    ?: return Result.Error("Anime not found")
                Result.Success(anime)
            } else {
                Result.Error("Failed: ${response.code()}")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getCurrentSeasonAnime(): Result<List<Anime>> {
        return try {
            val response = api.getCurrentSeasonAnime()
            if (response.isSuccessful) {
                val animes = response.body()?.data?.map { it.toAnime() } ?: emptyList()
                Result.Success(animes)
            } else {
                Result.Error("Failed: ${response.code()}")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    // Stories are built from top anime (first 8 entries used as story thumbnails)
    fun buildStoriesFromAnime(animes: List<Anime>): List<Story> {
        return animes.take(8).mapIndexed { index, anime ->
            Story(
                id = index,
                animeTitle = anime.title.take(12) + if (anime.title.length > 12) "…" else "",
                thumbnailUrl = anime.imageUrl,
                storyImageUrl = anime.imageUrl,
                isWatched = false
            )
        }
    }
}
