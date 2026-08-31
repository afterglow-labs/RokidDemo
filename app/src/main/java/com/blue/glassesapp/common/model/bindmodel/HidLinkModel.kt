package com.blue.glassesapp.common.model.bindmodel

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.blue.armobile.BR

/**
 * @Description Glasses info
 * @Author zxh
 * @Date 2025/11/05
 * @Version 1.0
 */
class HidLinkModel : BaseObservable() {
    // Whether the HID profile is connected
    var serviceConnected: Boolean = false
        @Bindable get
        set(value) {
            field = value
            notifyPropertyChanged(BR.serviceConnected)
        }

    // Whether registerApp succeeded
    var appRegistered: Boolean = false
        @Bindable get
        set(value) {
            field = value
            notifyPropertyChanged(BR.appRegistered)
        }

    // Whether the device HID link is connected
    var deviceConnected: Boolean = false
        @Bindable get
        set(value) {
            field = value
            notifyPropertyChanged(BR.deviceConnected)
        }
    var error: String? = null
        @Bindable get
        set(value) {
            field = value
            notifyPropertyChanged(BR.error)
        }
}