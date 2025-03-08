package com.example.btconnectmulti

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHidDeviceAppQosSettings
import android.content.Context
import android.bluetooth.le.*
import android.bluetooth.BluetoothManager
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var  bluetoothHelper: BlutoothHelper
    private lateinit var ClassicHelper: BluetoothClassicHelper
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        bluetoothHelper = BlutoothHelper()
        ClassicHelper = BluetoothClassicHelper(this)
        val scanButton = findViewById<Button>(R.id.btnScan)

        scanButton.setOnClickListener{
            bluetoothHelper.startScan()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}


class BlutoothHelper{
    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private val scanner:BluetoothLeScanner? = bluetoothAdapter?.bluetoothLeScanner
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
        val scanSettings = ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build()
        val scanFilters = listOf<ScanFilter>()  //フィルタを適用する場合は設定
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

class BluetoothClassicHelper(private val context: Context){
    private val bluetoothAdapter:BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()

    //イヤホン接続
    @SuppressLint("MissingPermission")//これでcreateBondを解決できる
    fun connectToHeadset(macAddress:String){
        val device: BluetoothDevice? = bluetoothAdapter?.getRemoteDevice(macAddress)
        device?.let{
            Log.d("Bluetooth","ペアリング開始: {it.name}({it.address})")
            it.createBond() //ペアリングを試みる
        }
            ?: Log.e("Bluetooth","デバイスが見つかりません")
    }
}