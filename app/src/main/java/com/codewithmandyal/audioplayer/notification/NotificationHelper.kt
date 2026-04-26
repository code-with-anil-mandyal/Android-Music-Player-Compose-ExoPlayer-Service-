package com.codewithmandyal.audioplayer.notification

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.codewithmandyal.audioplayer.R
import com.codewithmandyal.audioplayer.playerService.MusicService

class NotificationHelper(private val context: Context) {

    private val channelId = "music_channel"

    init {
        createChannel()
    }

    fun createChannel(){
        val channel = NotificationChannel(
           channelId,
            "Music Player",
            NotificationManager.IMPORTANCE_LOW
        )

        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)

    }

    fun createNotification(text: String): Notification{
        val pauseIntent = Intent(context, MusicService::class.java).apply {
            action = "PAUSE"
        }

        val pausePending = PendingIntent.getService(
            context,
            0,
            pauseIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(context, channelId)
            .setContentTitle("Music Player")
            .setContentText(text)
            .setSmallIcon(R.drawable.ic_launcher_background)
            .addAction(0, "Pause", pausePending)
            .build()

    }

    fun updateNotification(text: String){
        val manager = context.getSystemService(NotificationManager::class.java)

        manager.notify(
            1,
            createNotification(text)
        )
    }
}