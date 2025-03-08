package com.example.musiclib

import android.content.Context
import android.media.MediaPlayer
import android.util.Log

class MusicManager(private val context: Context) {
    private var mediaPlayer: MediaPlayer? = null

    fun startMusic() {
        try {
            // MediaPlayer.create() メソッドを使用して、MediaPlayer インスタンスを作成する
            mediaPlayer = MediaPlayer.create(context, R.raw.morning)

            // ループ再生を設定する場合
            mediaPlayer?.isLooping = true

            // 再生を開始する
            mediaPlayer?.start()
        } catch (e: Exception) {
            Log.e("MusicManager", "Error starting music", e)
        }
    }

    fun stopMusic() {
        try {
            mediaPlayer?.let {
                if (it.isPlaying) {
                    it.stop()
                }
                it.reset()
                it.release()
            }
            mediaPlayer = null
        } catch (e: Exception) {
            Log.e("MusicManager", "Error stopping music", e)
        }
    }
}