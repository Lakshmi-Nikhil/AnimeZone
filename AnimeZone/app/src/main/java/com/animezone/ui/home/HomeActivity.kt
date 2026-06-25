package com.animezone.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.animezone.adapter.AnimeAdapter
import com.animezone.adapter.StoryAdapter
import com.animezone.databinding.ActivityHomeBinding
import com.animezone.model.Anime
import com.animezone.ui.detail.DetailActivity
import com.animezone.ui.story.StoryActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: HomeViewModel by viewModels()

    private lateinit var storyAdapter: StoryAdapter
    private lateinit var animeAdapter: AnimeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStories()
        setupAnimeGrid()
        setupSearch()
        setupSwipeRefresh()
        observeViewModel()
    }

    private fun setupStories() {
        storyAdapter = StoryAdapter { story ->
            viewModel.markStoryWatched(story.id)
            val intent = Intent(this, StoryActivity::class.java).apply {
                putExtra(StoryActivity.EXTRA_TITLE, story.animeTitle)
                putExtra(StoryActivity.EXTRA_IMAGE_URL, story.storyImageUrl)
            }
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        binding.rvStories.apply {
            layoutManager = LinearLayoutManager(this@HomeActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = storyAdapter
        }
    }

    private fun setupAnimeGrid() {
        animeAdapter = AnimeAdapter { anime ->
            openDetail(anime)
        }
        binding.rvAnime.apply {
            layoutManager = GridLayoutManager(this@HomeActivity, 2)
            adapter = animeAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener { text ->
            viewModel.search(text.toString())
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadTopAnime()
        }
        binding.swipeRefresh.setColorSchemeColors(
            getColor(com.animezone.R.color.pink_accent)
        )
    }

    private fun observeViewModel() {
        viewModel.animeList.observe(this) { animes ->
            animeAdapter.submitList(animes)
            binding.tvEmpty.visibility = if (animes.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.stories.observe(this) { stories ->
            storyAdapter.submitList(stories)
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.swipeRefresh.isRefreshing = loading
            binding.shimmerLayout.apply {
                if (loading) {
                    visibility = View.VISIBLE
                    startShimmer()
                } else {
                    stopShimmer()
                    visibility = View.GONE
                }
            }
        }

        viewModel.error.observe(this) { error ->
            error?.let {
                binding.tvError.text = it
                binding.tvError.visibility = View.VISIBLE
            } ?: run {
                binding.tvError.visibility = View.GONE
            }
        }
    }

    private fun openDetail(anime: Anime) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_ANIME, anime)
        }
        startActivity(intent)
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
    }
}
