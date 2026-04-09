package com.starplayexplorer.ui.main.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.starplayexplorer.databinding.ItemMediaCarouselBinding
import com.starplayexplorer.domain.model.MediaCarousel
import com.starplayexplorer.domain.model.MediaItem

class MediaCarouselAdapter(
    private val onItemClick: (MediaItem) -> Unit
) : ListAdapter<MediaCarousel, MediaCarouselAdapter.CarouselViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val binding = ItemMediaCarouselBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CarouselViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: CarouselViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CarouselViewHolder(
        private val binding: ItemMediaCarouselBinding,
        private val onItemClick: (MediaItem) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val mediaAdapter = MediaItemAdapter(onItemClick)

        init {
            binding.rvMediaItems.apply {
                layoutManager = LinearLayoutManager(
                    binding.root.context,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                adapter = mediaAdapter
            }
        }

        fun bind(item: MediaCarousel) {
            binding.tvCarouselTitle.text = item.mediaType
            mediaAdapter.submitList(item.items)
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<MediaCarousel>() {
            override fun areItemsTheSame(oldItem: MediaCarousel, newItem: MediaCarousel): Boolean {
                return oldItem.mediaType == newItem.mediaType
            }

            override fun areContentsTheSame(oldItem: MediaCarousel, newItem: MediaCarousel): Boolean {
                return oldItem == newItem
            }
        }
    }
}