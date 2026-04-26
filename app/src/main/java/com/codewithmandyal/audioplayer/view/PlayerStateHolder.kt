package com.codewithmandyal.audioplayer.view

import android.net.Uri
import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.MutableStateFlow

object PlayerStateHolder {
    val isPlaying = MutableStateFlow(false)
    val currentMedia = MutableStateFlow<Uri?>(null)
}