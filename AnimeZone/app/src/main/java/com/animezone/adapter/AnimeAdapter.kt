package com.animezone.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.animezone.databinding.ItemAnimeBinding
import com.animezone.model.Anime
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

class AnimeAdapter(
    private val onClick: (Anime) -> Unit
) : ListAdapter<Anime, AnimeAdapter.AnimeViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<Anime>() {
        override fun areItemsTheSame(old: Anime, new: Anime) = old.malId == new.malId
        override fun areContentsTheSame(old: Anime, new: Anime) = old == new
    }

    inner class AnimeViewHolder(private val binding: ItemAnimeBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(anime: Anime) {
            binding.apply {
                tvAnimeTitle.text = anime.titleEnglish ?: anime.title
                tvGenre.text = anime.genres.firstOrNull() ?: "Anime"
                tvScore.text = anime.score?.let { "★ $it" } ?: "★ N/A"

                Glide.with(root)
                    .load(anime.imageUrl)
                    .transition(DrawableTransitionOptions.withCrossFade(300))
                    .placeholder(com.animezone.R.color.surface)
                    .into(ivPoster)

                root.setOnClickListener { onClick(anime) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        AnimeViewHolder(
            ItemAnimeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )

    override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
