package com.codewithmandyal.audioplayer.view

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.codewithmandyal.audioplayer.model.MusicEvent
import com.codewithmandyal.audioplayer.viewModel.MusicViewModel

@Composable
fun MusicScreen(musicViewModel: MusicViewModel) {

    val state by musicViewModel.uiState.collectAsState()
    val context = LocalContext.current

    if(state.isLoading){
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn {
            items(state.audioList){ audio ->

                MusicItem(
                    audioItem = audio,
                    isPlaying = state.currentPlayingId == audio.id && state.isPlaying,
                    onPlayClick = {
                        musicViewModel.onEvent(MusicEvent.OnPlayClick(audio), context)
                    },
                    onPauseClick = {
                        musicViewModel.onEvent(MusicEvent.OnPauseClick(audio), context)
                    }
                )
            }
        }
    }

}