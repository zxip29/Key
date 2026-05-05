package com.our.key.splashScerren

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.our.key.MainActivity
import com.our.key.R
import com.our.key.auth.LoginActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        val videoView = findViewById<VideoView>(R.id.videoView1)

        val uri = Uri.parse("android.resource://$packageName/${R.raw.key}")
        videoView.setVideoURI(uri)

        videoView.setOnPreparedListener {

            it.isLooping = false
            it.setVolume(0f, 0f)
            videoView.start()

        }

        videoView.setOnCompletionListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}