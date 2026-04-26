package com.codewithmandyal.audioplayer.model

sealed class MusicEvent {
    data class OnPlayClick(val audio: AudioItem) : MusicEvent()
    data class OnPauseClick(val audio: AudioItem) : MusicEvent()
}