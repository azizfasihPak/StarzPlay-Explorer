package com.starplayexplorer.ui.player

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.media3.common.MediaItem as ExoMediaItem
import androidx.media3.exoplayer.ExoPlayer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    application: Application
) : AndroidViewModel(application) {

    private val exoPlayer = ExoPlayer.Builder(application).build()
    val player: ExoPlayer get() = exoPlayer

    private var currentUrl: String? = null

    fun preparePlayerIfNeeded(url: String) {
        if (currentUrl == url) return

        currentUrl = url
        val mediaItem = ExoMediaItem.fromUri(url)
        exoPlayer.setMediaItem(mediaItem)
        exoPlayer.prepare()
    }

    fun play() {
        exoPlayer.playWhenReady = true
    }

    fun pause() {
        exoPlayer.pause()
    }

    fun stop(){
        exoPlayer.stop()
    }

    override fun onCleared() {
        exoPlayer.release()
        super.onCleared()
    }
}