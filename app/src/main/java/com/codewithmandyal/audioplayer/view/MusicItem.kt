package com.codewithmandyal.audioplayer.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.codewithmandyal.audioplayer.model.AudioItem

@Composable
fun MusicItem(
    audioItem: AudioItem,
    isPlaying: Boolean,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = audioItem.title)
            Text(text = audioItem.artist, style = MaterialTheme.typography.bodySmall)
        }

        IconButton(
            onClick =   {
                if (isPlaying) onPauseClick() else onPlayClick()
            }
        ) {
            Icon(imageVector = if(isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = null)
        }
    }
}