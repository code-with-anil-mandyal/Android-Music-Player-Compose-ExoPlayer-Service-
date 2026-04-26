package com.codewithmandyal.audioplayer.view

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.codewithmandyal.audioplayer.view.ui.theme.AudioPlayerTheme
import com.codewithmandyal.audioplayer.viewModel.MusicViewModel

class MainActivity : ComponentActivity() {

    val viewModel by viewModels<MusicViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

           checkAndLoadAudio()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(
                    arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                    1001
                )
            }
        }

        enableEdgeToEdge()

        setContent {
            AudioPlayerTheme {
                Scaffold(modifier = Modifier.fillMaxSize().padding(20.dp)) { innerPadding ->
                    MusicScreen(viewModel).apply {
                        Modifier.fillMaxSize().padding(innerPadding)
                    }
                }
            }
        }
    }

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                viewModel.loadAudio(this)
            } else {
                Toast.makeText(this, "Permission required to load audio", Toast.LENGTH_SHORT).show()
            }
        }

    private fun checkAndLoadAudio() {
        val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            android.Manifest.permission.READ_MEDIA_AUDIO
        } else {
            android.Manifest.permission.READ_EXTERNAL_STORAGE
        }

        when {
            ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED -> {
                viewModel.loadAudio(this)
            }

            else -> {
                requestPermissionLauncher.launch(permission)
            }
        }
    }
}

