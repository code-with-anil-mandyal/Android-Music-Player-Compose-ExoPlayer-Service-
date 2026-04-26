package com.codewithmandyal.audioplayer.playerService

import android.app.Service
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.IBinder
import com.codewithmandyal.audioplayer.notification.NotificationHelper
import com.codewithmandyal.audioplayer.playerManager.PlayerManager
import com.codewithmandyal.audioplayer.view.PlayerStateHolder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch


class MusicService : Service() {

    private lateinit var playerManager: PlayerManager
    private lateinit var notificationHelper: NotificationHelper

    private val serviceScope = CoroutineScope(Dispatchers.Main + Job())

    override fun onCreate() {
        super.onCreate()
        playerManager = PlayerManager(this)
        notificationHelper = NotificationHelper(this)

       serviceScope.launch {
           playerManager.isPlaying.collect {
               PlayerStateHolder.isPlaying.value = it
           }
       }

        serviceScope.launch {
            playerManager.currentMedia.collect {
                PlayerStateHolder.currentMedia.value = it
            }
        }
    }

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

            when(intent?.action){
                "PLAY" ->{

                    val uri : Uri? = if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
                        intent.getParcelableExtra("URI", Uri::class.java)
                    }else {
                        @Suppress("DEPRECATION")
                        intent.getParcelableExtra("URI")
                    }



                    uri?.let {
                        playerManager.play(it)
                        startForeground(1, notificationHelper.createNotification("Playing"))
                    }
                }

                "PAUSE" ->{
                    playerManager.pause()
                    notificationHelper.updateNotification("Paused")
                }

                "STOP" ->{
                    stopSelf()
                }
            }

        return START_STICKY

    }

    override fun onDestroy() {
        playerManager.release()
        super.onDestroy()

    }
}