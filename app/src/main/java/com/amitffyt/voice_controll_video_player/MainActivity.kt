package com.amitffyt.voice_controll_video_player

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.amitffyt.voice_controll_video_player.adapter.VideoAdapter
import com.amitffyt.voice_controll_video_player.data.VideoRepository

class MainActivity : AppCompatActivity() {

    private lateinit var rv: RecyclerView
    private val repo by lazy { VideoRepository(this) }
    private var videoList = listOf<com.amitffyt.voice_controll_video_player.data.VideoModel>()

    private val requestPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) loadVideos()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rv = findViewById(R.id.rvVideos)
        rv.layoutManager = GridLayoutManager(this, 2)

        checkPermissionAndLoad()
    }

    private fun checkPermissionAndLoad() {
        val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_VIDEO
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }

        if (checkSelfPermission(permission) != PackageManager.PERMISSION_GRANTED) {
            requestPermission.launch(permission)
        } else {
            loadVideos()
        }
    }

    private fun loadVideos() {
        videoList = repo.getAllVideos()
        rv.adapter = VideoAdapter(this, videoList)
    }
}
