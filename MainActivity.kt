package com.example.musiclib

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val musicManager: MusicManager = MusicManager(this@MainActivity)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val buttonStart: Button = findViewById(R.id.start_music)

        buttonStart.setOnClickListener {
            musicManager.startMusic()
        }

        val buttonStop: Button = findViewById(R.id.stop_music)

        buttonStop.setOnClickListener {
            musicManager.stopMusic()
        }

    }
}