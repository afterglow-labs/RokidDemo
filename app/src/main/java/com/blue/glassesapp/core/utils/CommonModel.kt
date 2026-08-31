package com.blue.glassesapp.core.utils

import androidx.databinding.ObservableField
import com.blue.glassesapp.common.model.bindmodel.GlassesInfoModel

/**
 * @Description TODO
 *
 *
 * @Author liux
 * @Date 2022/11/24 16:13
 * @Version 1.0
 */
object CommonModel {
    /**
     * Secret key
     */
    const val CLIENT_SECRET = "80e26abb-bdda-11f0-961e-043f72fdb9c8"

    /**
     * Glasses info
     */
    var glassesInfo: GlassesInfoModel = GlassesInfoModel()


    /**
     * Whether to play voice
     */
    var useTTS = false

    var glassesLinkErrorMsg: String = ""


    var deviceSocketUuid: String = ""
    var deviceMacAddress: String = ""
    var deviceDeviceName: String = ""
        set(value) {
            field = value
            glassesInfo.name = value
        }


    var useCustomView = false

    /**
     * Whether currently on Bluetooth pairing page
     */
    var isInBluetoothPairingPage = false


}