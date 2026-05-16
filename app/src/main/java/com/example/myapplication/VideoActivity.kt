package com.example.myapplication

import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.MediaController
import kotlinx.android.synthetic.main.activity_video.*

class VideoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)


        videoView.setVideoURI(Uri.parse("https://www.w3schools.com/html/mov_bbb.mp4"))

        val med=MediaController(this)
        videoView.setMediaController(med)
        videoView.start()
    }
}