package com.practicum.playlistmaker.ui.track

data class PlayerStatus(
    val isPlaying: Boolean,
    val progress: Float,
) {
    companion object {
        val Initial = PlayerStatus(isPlaying = false, progress = 0f)
    }
}