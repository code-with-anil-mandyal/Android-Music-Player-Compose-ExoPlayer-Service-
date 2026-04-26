package com.codewithmandyal.audioplayer.viewModel

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithmandyal.audioplayer.model.MusicEvent
import com.codewithmandyal.audioplayer.model.MusicUiState
import com.codewithmandyal.audioplayer.playerService.MusicService
import com.codewithmandyal.audioplayer.repository.AudioRepository
import com.codewithmandyal.audioplayer.view.PlayerStateHolder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MusicViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MusicUiState())
    val uiState : StateFlow<MusicUiState> = _uiState

    init {
        viewModelScope.launch {
            PlayerStateHolder.isPlaying.collect { playing ->
                _uiState.update {
                    it.copy(
                        isPlaying = playing
                    )
                }
            }
        }

        viewModelScope.launch {
            PlayerStateHolder.currentMedia.collect { uri ->
                val id = _uiState.value.audioList.find {
                    it.uri == uri
                }?.id

                _uiState.update {
                    it.copy(
                        currentPlayingId = id
                    )
                }
            }
        }
    }

    fun onEvent(event: MusicEvent, context: Context){
        when(event){
            is MusicEvent.OnPlayClick -> {
                val intent = Intent(context, MusicService::class.java).apply {
                    action = "PLAY"
                    putExtra("URI", event.audio.uri)
                }

                ContextCompat.startForegroundService(context, intent)
            }

            is MusicEvent.OnPauseClick ->{
               val intent = Intent(context, MusicService::class.java).apply {
                   action = "PAUSE"
               }

                context.startService(intent)
            }
        }
    }


    fun loadAudio(context: Context){
        viewModelScope.launch(Dispatchers.IO) {
            val repo = AudioRepository(context)
            val list = repo.getAllAudio()

            _uiState.update {
                it.copy(audioList = list)
            }
        }

    }

}