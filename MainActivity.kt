package com.example.poprunner

import android.os.Bundle
import android.util.Log
//import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var bluetoothHelper: BluetoothHelper
    private lateinit var classicHelper: BluetoothClassicHelper
    private val musicManager: MusicManager = MusicManager(this)
    private lateinit var changeImageButton: ImageButton
    private var isMusicPlaying = false // 音楽が再生中かどうかを追跡する
    private var isImage1Displayed = true // 現在表示されている画像を追跡する
    //onCreate=起動時の処理
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //センサーと繋げるBluetoothボタンを使い実装
        bluetoothHelper = BluetoothHelper()
        classicHelper = BluetoothClassicHelper(this) // ここを修正
        //musicManager = MusicManager(this)
        val scanButton = findViewById<ImageButton>(R.id.btnScan)

        scanButton.setOnClickListener{
            bluetoothHelper.startScan()
        }
        changeImageButton = findViewById(R.id.changeImageButton)
        changeImageButton.setOnClickListener {
            changeImageAndPlayMusic()
        }
    }

    //センサーからの値(BPM)から音楽を流す
    private fun changeImageAndPlayMusic() {
        Log.d("MainActivity", "changeImageAndPlayMusic() called")
        if (isImage1Displayed) {
            changeImageButton.setImageResource(R.drawable.images) // images に変更
            Log.d("MainActivity", "Image changed to images")
        } else {
            changeImageButton.setImageResource(R.drawable.imager) // imager に変更
            Log.d("MainActivity", "Image changed to imager")
        }
        isImage1Displayed = !isImage1Displayed // 状態を切り替える

        if (isMusicPlaying) {
            musicManager.stopMusic()
            Log.d("MainActivity", "Music stopped")
        } else {
            musicManager.startMusic()
            Log.d("MainActivity", "Music started")
        }
        isMusicPlaying = !isMusicPlaying // 音楽再生状態を切り替える
    }
}