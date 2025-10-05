package com.amitffyt.voice_controll_video_player.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.amitffyt.voice_controll_video_player.PlayerActivity
import com.amitffyt.voice_controll_video_player.R
import com.amitffyt.voice_controll_video_player.data.VideoModel
import com.bumptech.glide.Glide

class VideoAdapter(
    private val context: Context,
    private val videos: List<VideoModel>
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    inner class VideoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val thumb: ImageView = view.findViewById(R.id.thumbnail)
        val title: TextView = view.findViewById(R.id.videoTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val v = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false)
        return VideoViewHolder(v)
    }

    override fun getItemCount() = videos.size

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val video = videos[position]
        holder.title.text = video.title
        Glide.with(context).load(video.uri).centerCrop().into(holder.thumb)

        holder.itemView.setOnClickListener {
            val i = Intent(context, PlayerActivity::class.java)
            i.putExtra("videoIndex", position)
            context.startActivity(i)
        }
    }
}
