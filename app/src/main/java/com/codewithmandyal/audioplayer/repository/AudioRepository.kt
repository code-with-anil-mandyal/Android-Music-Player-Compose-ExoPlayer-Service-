package com.codewithmandyal.audioplayer.repository

import android.content.ContentUris
import android.content.Context
import android.provider.MediaStore
import com.codewithmandyal.audioplayer.model.AudioItem

class AudioRepository(private val context: Context) {

    fun getAllAudio() : List<AudioItem>{

        val list = mutableListOf<AudioItem>()
        val collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI

        val projection = arrayOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST
        )

        context.contentResolver.query(
            collection,
            projection,
            null,
            null,
            null
        )?.use { cursor ->
            val idCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val titleCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
            val artistCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)

            while (cursor.moveToNext()){
                val id = cursor.getLong(idCol)
                val title = cursor.getString(titleCol)
                val artist = cursor.getString(artistCol)

                val uri = ContentUris.withAppendedId(collection, id)
                list.add(AudioItem(id, title, artist, uri))
            }
        }

        return list
    }
}