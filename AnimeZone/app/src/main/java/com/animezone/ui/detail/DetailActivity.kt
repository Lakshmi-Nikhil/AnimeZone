package com.animezone.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.animezone.databinding.ActivityDetailBinding
import com.animezone.model.Anime
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ANIME = "extra_anime"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val anime = intent.getParcelableExtra<Anime>(EXTRA_ANIME) ?: run {
            finish()
            return
        }

        setupUI(anime)
    }

    private fun setupUI(anime: Anime) {
        binding.apply {
            tvDetailTitle.text = anime.titleEnglish ?: anime.title
            tvDetailTitle2.text = anime.title
            tvSynopsis.text = anime.synopsis ?: "No synopsis available."
            tvScore.text = anime.score?.toString() ?: "N/A"
            tvEpisodes.text = "${anime.episodes ?: "?"} eps"
            tvStatus.text = anime.status ?: "Unknown"
            tvYear.text = anime.year?.toString() ?: "N/A"
            tvGenres.text = anime.genres.joinToString(" · ").ifBlank { "Unknown" }
            tvRank.text = anime.rank?.let { "#$it" } ?: "Unranked"

            btnBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

            Glide.with(this@DetailActivity)
                .load(anime.imageUrl)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(ivDetailPoster)
        }
    }
}
