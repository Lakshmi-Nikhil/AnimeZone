package com.animezone.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.animezone.model.Anime
import com.animezone.model.Story
import com.animezone.repository.AnimeRepository
import com.animezone.repository.Result
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val repository = AnimeRepository()

    private val _animeList = MutableLiveData<List<Anime>>()
    val animeList: LiveData<List<Anime>> = _animeList

    private val _stories = MutableLiveData<List<Story>>()
    val stories: LiveData<List<Story>> = _stories

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private var searchJob: Job? = null
    private var allAnimes: List<Anime> = emptyList()

    init {
        loadTopAnime()
    }

    fun loadTopAnime() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            when (val result = repository.getTopAnime()) {
                is Result.Success -> {
                    allAnimes = result.data
                    _animeList.value = result.data
                    _stories.value = repository.buildStoriesFromAnime(result.data)
                }
                is Result.Error -> _error.value = result.message
                else -> {}
            }

            _isLoading.value = false
        }
    }

    fun search(query: String) {
        searchJob?.cancel()
        if (query.isBlank()) {
            _animeList.value = allAnimes
            return
        }
        searchJob = viewModelScope.launch {
            delay(400) // debounce
            _isLoading.value = true
            when (val result = repository.searchAnime(query)) {
                is Result.Success -> _animeList.value = result.data
                is Result.Error -> _error.value = result.message
                else -> {}
            }
            _isLoading.value = false
        }
    }

    fun markStoryWatched(storyId: Int) {
        val updated = _stories.value?.map {
            if (it.id == storyId) it.copy(isWatched = true) else it
        }
        _stories.value = updated ?: return
    }
}
