package com.blue.glassesapp.common.model

/**
 * <pre>
 *
 * </pre>
 *
 * <p>Author: zxh</p>
 * <p>Date: 2025/11/3</p>
 *
 * Not paired
 * Not connected
 * Connected
 * Connecting
 * Connection failed
 */
enum class GlassesLinkState(val value: String) {

    UNPAIRED("Not paired"),
    UNCONNECTED("Not connected"),
    CONNECTED("Connected"),
    CONNECTING("Connecting..."),
    CONNECTION_INFO("Connection info"),
    CONNECT_FAILED(
        "Connection failed"
    );

    companion object {
        fun fromValue(type: String): GlassesLinkState {
            return entries.firstOrNull { it.value == type } ?: UNPAIRED
        }
    }

}