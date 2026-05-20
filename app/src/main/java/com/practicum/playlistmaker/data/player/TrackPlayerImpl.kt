package com.practicum.playlistmaker.data.player

import android.os.Handler
import android.os.Looper
import com.practicum.playlistmaker.domain.api.TrackPlayer

class TrackPlayerImpl : TrackPlayer {

    private val handler = Handler(Looper.getMainLooper())
    private var progressRunnable: Runnable? = null
    private var currentProgress: Float = 0f
    private var observer: TrackPlayer.StatusObserver? = null

    override fun play(trackId: String, statusObserver: TrackPlayer.StatusObserver) {
        observer = statusObserver
        statusObserver.onPlay()

        progressRunnable = object : Runnable {
            override fun run() {
                currentProgress += 0.01f
                if (currentProgress >= 1f) {
                    currentProgress = 1f
                    observer?.onProgress(currentProgress)
                    observer?.onStop()
                    return
                }
                observer?.onProgress(currentProgress)
                handler.postDelayed(this, 100)
            }
        }
        handler.post(progressRunnable!!)
    }

    override fun pause(trackId: String) {
        progressRunnable?.let { handler.removeCallbacks(it) }
        observer?.onStop()
    }

    override fun seek(trackId: String, position: Float) {
        currentProgress = position.coerceIn(0f, 1f)
        observer?.onProgress(currentProgress)
    }

    override fun release(trackId: String) {
        progressRunnable?.let { handler.removeCallbacks(it) }
        observer = null
        currentProgress = 0f
    }
}