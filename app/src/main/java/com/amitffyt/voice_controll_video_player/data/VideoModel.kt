package com.amitffyt.voice_controll_video_player.data

import android.net.Uri

class VideoModel (
    val id: String,
    val title: String,
    val uri: Uri,        // <-- path nahi, uri use karo
    val duration: Long
)

