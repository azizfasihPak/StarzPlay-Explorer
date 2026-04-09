package com.starplayexplorer.ui.detail


import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.core.view.isVisible
import com.bumptech.glide.Glide
import com.example.starplayexplorer.BuildConfig
import com.example.starplayexplorer.R
import com.example.starplayexplorer.databinding.ActivityDetailBinding
import com.starplayexplorer.base.BaseActivity
import com.starplayexplorer.domain.model.MediaItem
import com.starplayexplorer.ui.player.PlayerActivity

class DetailActivity : BaseActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun insetTarget() = binding.main

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyEdgeToEdgeInsets()

        val mediaItem = getMediaItem() ?: run {
            finish()
            return
        }

        setupToolbar()
        bindData(mediaItem)
        setupActions(mediaItem)
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun bindData(item: MediaItem) {
        binding.toolbar.title = item.title
        binding.tvTitle.text = item.title
        binding.tvDescription.text = item.description

        binding.tvReleaseDate.isVisible = !item.releaseDate.isNullOrBlank()
        binding.tvReleaseDate.text =
            getString(R.string.release_date, item.releaseDate.orEmpty())

        binding.btnPlay.isVisible = item.isPlayable

        val imageUrl = item.backdropPath?.let { "${BuildConfig.IMAGE_BASE_URL}$it" }
            ?: item.imagePath?.let { "${BuildConfig.IMAGE_BASE_URL}$it" }

        Glide.with(binding.ivBackdrop.context)
            .load(imageUrl)
            .centerCrop()
            .into(binding.ivBackdrop)
    }

    private fun setupActions(item: MediaItem) {
        binding.btnPlay.setOnClickListener {
            startActivity(PlayerActivity.newIntent(this, item))
        }
    }

    private fun getMediaItem(): MediaItem? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_MEDIA_ITEM, MediaItem::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_MEDIA_ITEM)
        }
    }

    companion object {
        private const val EXTRA_MEDIA_ITEM = "extra_media_item"

        fun newIntent(context: Context, mediaItem: MediaItem): Intent {
            return Intent(context, DetailActivity::class.java).apply {
                putExtra(EXTRA_MEDIA_ITEM, mediaItem)
            }
        }
    }
}