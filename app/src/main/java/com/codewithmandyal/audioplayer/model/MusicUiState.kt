package com.codewithmandyal.audioplayer.model

data class MusicUiState(
    val audioList: List<AudioItem> = emptyList(),
    val currentPlayingId: Long? = null,
    val isPlaying: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)
