package com.blue.glassesapp.core.utils.hid

import android.annotation.SuppressLint
import com.blue.glassesapp.feature.home.model.REMOTE_INPUT_NONE

object RemoteControlHelper {
    /** Internal unified report sender */
    @SuppressLint("MissingPermission")
    private fun send(data: ByteArray): Boolean {
        return BluetoothHidManager.sendKeyDown(HidConstants.ID_REMOTE_CONTROL, data)
    }

    /** Key press */
    @SuppressLint("MissingPermission")
    fun sendKeyDown(data: ByteArray): Boolean {
        return send(data)
    }

    /**
     *
     *  Key release (all-zero report)
     *  */
    @SuppressLint("MissingPermission")
    fun sendKeyUp(): Boolean {
        return send(REMOTE_INPUT_NONE)
    }
}
