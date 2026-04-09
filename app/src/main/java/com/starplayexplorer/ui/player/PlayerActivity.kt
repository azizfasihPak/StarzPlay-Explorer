package com.starplayexplorer.ui.player


import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import androidx.activity.viewModels
import androidx.core.view.isVisible
import com.bumptech.glide.Glide
import com.example.starplayexplorer.BuildConfig
import com.example.starplayexplorer.databinding.ActivityPlayerBinding
import com.starplayexplorer.base.BaseActivity
import com.starplayexplorer.domain.model.MediaItem
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class PlayerActivity : BaseActivity() {

    private lateinit var binding: ActivityPlayerBinding
    private val viewModel: PlayerViewModel by viewModels()

    private var mediaItem: MediaItem? = null

    override fun insetTarget() = binding.main

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        binding = ActivityPlayerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyEdgeToEdgeInsets()

        mediaItem = extractMediaItem()

        setupViews()
        initPlayer()
        hideSystemUi()
    }

    private fun setupViews() {
        val item = mediaItem ?: run {
            finish()
            return
        }

        val imageUrl = buildImageUrl(item)
        Glide.with(binding.ivContent.context)
            .load(imageUrl)
            .centerCrop()
            .into(binding.ivContent)

        binding.playButton.setOnClickListener {
            playVideo()
        }
    }

    private fun initPlayer() {
        binding.playerView.player = viewModel.player
    }

    private fun playVideo() {
        /**
         * Provided video url is not working
         * */
        /* val videoUrl =
              "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"
  */
        val videoUrl = "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4"

        binding.ivContent.isVisible = false
        binding.playButton.isVisible = false
        binding.playerView.isVisible = true

        viewModel.preparePlayerIfNeeded(videoUrl)
        viewModel.play()
    }

    private fun buildImageUrl(item: MediaItem): String? {
        val path = item.backdropPath ?: item.imagePath
        return path?.let { "${BuildConfig.IMAGE_BASE_URL}$it" }
    }

    private fun extractMediaItem(): MediaItem? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_MEDIA_ITEM, MediaItem::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_MEDIA_ITEM)
        }
    }

    private fun hideSystemUi() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.insetsController?.apply {
                hide(WindowInsets.Type.statusBars() or WindowInsets.Type.navigationBars())
                systemBarsBehavior =
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } else {
            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                        View.SYSTEM_UI_FLAG_FULLSCREEN or
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                        View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
                        View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.pause()
    }

    override fun onStop() {
        super.onStop()
        viewModel.stop()
    }

    override fun onDestroy() {
        super.onDestroy()
        binding.playerView.player = null
    }


    companion object {
        private const val EXTRA_MEDIA_ITEM = "extra_media_item"

        fun newIntent(context: Context, mediaItem: MediaItem): Intent {
            return Intent(context, PlayerActivity::class.java).apply {
                putExtra(EXTRA_MEDIA_ITEM, mediaItem)
            }
        }
    }
}