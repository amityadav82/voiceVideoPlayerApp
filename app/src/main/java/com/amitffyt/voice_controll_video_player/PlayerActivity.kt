package com.amitffyt.voice_controll_video_player

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.amitffyt.voice_controll_video_player.data.VideoRepository
//import com.amitffyt.voice_controll_video_player.voice.VoiceCommandManager

class PlayerActivity : AppCompatActivity() {

    private lateinit var player: ExoPlayer
    private lateinit var playerView: PlayerView
//    private lateinit var voiceManager: VoiceCommandManager

    private var videoIndex: Int = -1
    private val repo by lazy { VideoRepository(this) }
    private var videoList = listOf<com.amitffyt.voice_controll_video_player.data.VideoModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player)

        // Check runtime permission for RECORD_AUDIO
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                100
            )
        }

        playerView = findViewById(R.id.playerView)
        val btnPlayPause: Button = findViewById(R.id.btnPlayPause)
        val btnPrev: Button = findViewById(R.id.btnPrev)
        val btnNext: Button = findViewById(R.id.btnNext)

        videoIndex = intent.getIntExtra("videoIndex", -1)
        videoList = repo.getAllVideos()

        if (videoIndex in videoList.indices) {
            initPlayer()
            playVideo(videoList[videoIndex].uri)
        }

        btnPlayPause.setOnClickListener {
            if (player.isPlaying) {
                player.pause()
                btnPlayPause.text = "Play"
            } else {
                player.play()
                btnPlayPause.text = "Pause"
            }
        }

        btnPrev.setOnClickListener { playPrevious() }
        btnNext.setOnClickListener { playNext() }

        // Voice commands
//        voiceManager = VoiceCommandManager(this) { command ->
//            when {
//                command.contains("play") -> player.play()
//                command.contains("pause") -> player.pause()
//                command.contains("next") -> playNext()
//                command.contains("previous") || command.contains("prev") -> playPrevious()
//                command.contains("forward") -> player.seekTo(player.currentPosition + 10000)
//                command.contains("back") || command.contains("rewind") -> player.seekTo(player.currentPosition - 10000)
//            }
//        }

        // start listening immediately
//        voiceManager.startListening()
    }

    private fun initPlayer() {
        player = ExoPlayer.Builder(this).build()
        playerView.player = player
    }

    private fun playVideo(uri: Uri) {
        player.stop()
        val mediaItem = MediaItem.fromUri(uri)
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
    }

    private fun playNext() {
        if (videoIndex < videoList.size - 1) {
            videoIndex++
            playVideo(videoList[videoIndex].uri)
        }
    }

    private fun playPrevious() {
        if (videoIndex > 0) {
            videoIndex--
            playVideo(videoList[videoIndex].uri)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::player.isInitialized) player.release()
//        if (::voiceManager.isInitialized) voiceManager.stopListening()
    }
}
