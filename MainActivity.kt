package com.example.poprunner

import android.annotation.SuppressLint
//import android.bluetooth.le.ScanFilter
//import android.bluetooth.le.ScanSettings
//import android.content.Context
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var  bluetoothHelper: BluetoothHelper
    private lateinit var classicHelper: BluetoothClassicHelper
    private val musicManager: MusicManager = MusicManager(this)
    private lateinit var changeImageButton: Button
    private var isMusicPlaying = false // 音楽が再生中かどうかを追跡する
    private var isImage1Displayed = true // 現在表示されている画像を追跡する
    @SuppressLint("MissingInflatedId", "WrongViewCast")
    //onCreate=起動時の処理
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //センサーと繋げるBluetoothボタンを使い実装
        bluetoothHelper = BluetoothHelper()
        classicHelper = BluetoothClassicHelper()
        //musicManager = MusicManager(this)
        val scanButton = findViewById<Button>(R.id.btnScan)

        scanButton.setOnClickListener{
            bluetoothHelper.startScan()
        }

    }

    //センサーからの値(BPM)から音楽を流す
    private fun changeImageAndPlayMusic() {
        if (isImage1Displayed) {
            changeImageButton.setBackgroundResource(R.drawable.images) // image2 に変更
        } else {
            changeImageButton.setBackgroundResource(R.drawable.imager) // imager に変更
        }
        isImage1Displayed = !isImage1Displayed // 状態を切り替える
        if (isMusicPlaying) {
            musicManager.stopMusic()
        } else {
            musicManager.startMusic()
        }
        isMusicPlaying = !isMusicPlaying // 音楽再生状態を切り替える
    }
}