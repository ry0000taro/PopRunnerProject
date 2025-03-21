package com.example.poprunner

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    private lateinit var musicManager: MusicManager
    private lateinit var bluetoothHelper: BluetoothHelper
    private lateinit var changeImageButton: ImageButton
    private lateinit var bluetoothConnectButton: ImageButton
    private var isMusicPlaying = false
    private var isImage1Displayed = true
    private var currentBpm: Int = 0
    private val rEQUESTBLUETOOTHPERMISSION = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // MusicManagerのインスタンスを作成
        musicManager = MusicManager(this)
        // BluetoothHelperのインスタンスを作成
        bluetoothHelper = BluetoothHelper(this)
        //changeImageButtonのインスタンスを作成
        changeImageButton = findViewById(R.id.changeImageButton)
        //bluetoothConnectButtonのインスタンスを作成
        bluetoothConnectButton = findViewById(R.id.btnScan)

        // BPMを受け取るためのコールバックを設定
        bluetoothHelper.setBpmCallback { bpm ->
            runOnUiThread {
                currentBpm = bpm
                if (isMusicPlaying) {
                    changeMusicByBPM(currentBpm)
                }
            }
        }

        //changeImageButtonのクリックリスナーを設定
        changeImageButton.setOnClickListener {
            changeImageAndPlayMusic()
        }

        //bluetoothConnectButtonのクリックリスナーを設定
        bluetoothConnectButton.setOnClickListener {
            checkBluetoothPermissions()
        }
    }

    //Bluetoothの権限を確認する
    @SuppressLint("InlinedApi")
    private fun checkBluetoothPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT), rEQUESTBLUETOOTHPERMISSION)
        } else {
            bluetoothHelper.startScan()
        }
    }

    //Bluetoothの権限が許可されたかを確認する
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == rEQUESTBLUETOOTHPERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                bluetoothHelper.startScan()
            } else {
                Log.e("MainActivity", "Bluetooth permissions not granted")
            }
        }
    }

    //ポップランを開始した時に音楽を流しボタンの画像変更を行う
    private fun changeImageAndPlayMusic() {
        //ボタンの画像を変更する
        Log.d("MainActivity", "changeImageAndPlayMusic() called")
        if (isImage1Displayed) {
            changeImageButton.setImageResource(R.drawable.prstop)    // ストップ画像に変更
            Log.d("MainActivity", "Image changed to prstop")
        } else {
            changeImageButton.setImageResource(R.drawable.prstart)   // スタート画像に変更
            Log.d("MainActivity", "Image changed to prstart")
        }
        isImage1Displayed = !isImage1Displayed                       // 状態を切り替える

        //音楽の再生を開始または停止する
        if (isMusicPlaying) {
            musicManager.stopMusic()
            Log.d("MainActivity", "Music stopped")
        } else {
            musicManager.startMusic()
            changeMusicByBPM(currentBpm)
            Log.d("MainActivity", "Music started")
        }
        isMusicPlaying = !isMusicPlaying                            // 音楽再生状態を切り替える
    }

    //BPMによって音楽を変える
    private fun changeMusicByBPM(bpm: Int) {
        Log.d("MainActivity", "changeMusicByBPM() called, BPM: $bpm")
        when {
            bpm == 0 -> {
                // BPMが0の場合の処理
                musicManager.changeMusic(R.raw.morning)
                Log.d("MainActivity", "Music changed to mornig (BPM is 0)")
            }
            bpm < 100 -> {
                // BPMが100未満の場合の処理
                musicManager.changeMusic(R.raw.music)
                Log.d("MainActivity", "Music changed to music")
            }
            bpm < 130 -> {
                // BPMが100以上130未満の場合の処理
                musicManager.changeMusic(R.raw.hakomusic)
                Log.d("MainActivity", "Music changed to hakomusic")
            }
            bpm < 160 -> {
                // BPMが130以上160未満の場合の処理
                musicManager.changeMusic(R.raw.farmusic)
                Log.d("MainActivity", "Music changed to hakomusic")
            }

            else -> {
                // BPMが160以上の場合の処理
                musicManager.changeMusic(R.raw.hardmusic)
                Log.d("MainActivity", "Music changed to hardmusic")
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        musicManager.stopMusic()
    }
}