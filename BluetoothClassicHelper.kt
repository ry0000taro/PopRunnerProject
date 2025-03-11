package com.example.poprunner

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.util.Log

class BluetoothClassicHelper {
    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()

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