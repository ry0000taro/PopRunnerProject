package com.example.poprunner

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.le.BluetoothLeScanner
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.os.Handler
import android.os.Looper
import android.util.Log

class BluetoothHelper{
    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private val scanner: BluetoothLeScanner? = bluetoothAdapter?.bluetoothLeScanner
    private val handler = Handler(Looper.getMainLooper())

    //スキャン結果を処理するコールバック
    private val scanCallback = object : ScanCallback() {
        override fun onScanResult(callbackType: Int, result: ScanResult) {
            val device = result.device
            Log.d("BLE", "デバイス発見:{device.name} (${device.address})")
        }

        override fun onScanFailed(errorCode: Int) {
            Log.e("BLE", "スキャン失敗:$errorCode")
        }
    }
    //BLEスキャンを開始
    fun startScan(){
        if(bluetoothAdapter == null){
            Log.e("BLE", "このデバイスはBluetoothをサポートしていません")
            return
        }
        //val scanSettings = ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build()
        //val scanFilters = listOf<ScanFilter>()  //フィルタを適用する場合は設定
        //scanner.startScan(scanFilters, scanSettings, scanCallback)

        //一定時間後にスキャン停止
        handler.postDelayed({ stopScan()},10000)
    }
    @SuppressLint("MissingPermission")
    fun stopScan(){
        scanner?.stopScan(scanCallback)
        Log.d("BLE","スキャン停止")
    }
}