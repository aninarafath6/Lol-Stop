package com.example.lol_stop.home.utils

import android.content.Context
import android.media.MediaPlayer
import com.example.lol_stop.R

object PlaybackProvider {
    private lateinit var mediaPlayer: MediaPlayer

    fun init(context: Context) {
        mediaPlayer = MediaPlayer.create(
            context,
            R.raw.speeded
        )
    }

    fun playMeme() {
        if (::mediaPlayer.isInitialized) {
            if (!mediaPlayer.isPlaying) {
                mediaPlayer.seekTo(0)
                mediaPlayer.start()
            }
        }
    }

    fun onDestroy() {
        if (::mediaPlayer.isInitialized) {
            mediaPlayer.release()
        }
    }
}