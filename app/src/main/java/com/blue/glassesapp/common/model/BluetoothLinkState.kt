package com.blue.glassesapp.common.model

/**
 * <pre>
 *
 * </pre>
 *
 * <p>Author: zxh</p>
 * <p>Date: 2025/11/3</p>
 *
void onConnectionInfo(String var1, String var2, String var3, int var4);

void onConnected();

void onDisconnected();

void onFailed(ValueUtil.CxrBluetoothErrorCode var1);
 */
enum class BluetoothLinkState(val value: String) {
    UNPAIRED("Not paired"),
    CONNECTING("Connecting"),
    CONNECTED("Connected"),
    ON_CONNECTION_INFO("Connection info"),
    DISCONNECTED("Disconnected"),
    FAILED("Connection failed");

    companion object {
        fun fromValue(type: String): BluetoothLinkState {
            return entries.firstOrNull { it.value == type } ?: UNPAIRED
        }
    }
}