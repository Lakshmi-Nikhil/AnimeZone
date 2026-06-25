package com.animezone.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.animezone.R
import com.animezone.databinding.ItemStoryBinding
import com.animezone.model.Story
import com.bumptech.glide.Glide
import com.bumptech.glide.load.MultiTransformation
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

class StoryAdapter(
    private val onClick: (Story) -> Unit
) : ListAdapter<Story, StoryAdapter.StoryViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<Story>() {
        override fun areItemsTheSame(old: Story, new: Story) = old.id == new.id
        override fun areContentsTheSame(old: Story, new: Story) = old == new
    }

    inner class StoryViewHolder(private val binding: ItemStoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(story: Story) {
            binding.apply {
                tvStoryName.text = story.animeTitle

                // Ring color: pink gradient = unwatched, grey = watched
                storyRingContainer.setBackgroundResource(
                    if (story.isWatched) R.drawable.bg_story_ring_watched
                    else R.drawable.bg_story_ring_active
                )

                Glide.with(root)
                    .load(story.thumbnailUrl)
                    .transform(MultiTransformation(CenterCrop(), CircleCrop()))
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.bg_story_placeholder)
                    .into(ivStoryThumb)

                root.setOnClickListener { onClick(story) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        StoryViewHolder(
            ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
