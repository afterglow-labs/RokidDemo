package com.blue.glassesapp.core.base

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.appcompat.app.AlertDialog
import androidx.databinding.ViewDataBinding
import com.blue.glassesapp.core.utils.PermissionHelper

/**
 * <pre>
 * </pre>
 *
 * Author: zxh
 *
 * Date: 2024/8/22
 */
abstract class BasePermissionActivity<T : ViewDataBinding>(layoutId: Int) :
    BaseActivity<T>(layoutId) {
    private val requestPermissionCode = 1001
    val mNeedPermissions = arrayListOf(
        Manifest.permission.CAMERA,
        Manifest.permission.ACCESS_WIFI_STATE,
    ).apply {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            addAll(
                arrayOf(
                    Manifest.permission.ACTIVITY_RECOGNITION
                )
            )
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            addAll(
                arrayOf(
                    Manifest.permission.BLUETOOTH_SCAN,
                    Manifest.permission.BLUETOOTH_CONNECT,
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACTIVITY_RECOGNITION
                )
            )
        } else {
            addAll(
                arrayOf(
                    Manifest.permission.BLUETOOTH,
                    Manifest.permission.BLUETOOTH_ADMIN,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            )
        }
    }


    private lateinit var permissionHelper: PermissionHelper
    override fun onCreate() {
        permissionHelper = PermissionHelper(this, this) { granted, denied ->
            if (granted) {
                // ✅ Initialize after all permissions are granted
                init()
            } else {
                // ❌ Some permissions were denied
                showPermissionDeniedDialog(denied)
            }
        }
    }

    private var hasRequestedPermissions = false

    /**
     * Check app permission grants
     */
    fun checkPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            permissionHelper.request(mNeedPermissions, needManageAllFiles = true)
        } else {
            hasRequestedPermissions = true
            init()
        }
    }

    var alertDialog: AlertDialog? = null

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray,
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        //Permission result callback
        if (requestCode == requestPermissionCode) {
            for (i in grantResults.indices) {
                if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                    if (alertDialog != null && alertDialog!!.isShowing) {
                        return
                    }
                    alertDialog = AlertDialog.Builder(this).setTitle("Permission denied")
                        .setMessage("Permission denied. Please grant permissions in settings.")
                        .setPositiveButton("OK") { dialog, which -> // OK button click handler
                            // Open permission settings page
                            val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                            val uri = Uri.fromParts("package", packageName, null)
                            intent.data = uri
                            startActivity(intent)
                        }.setNegativeButton("") { dialog, which -> // Cancel button click handler
                            alertDialog?.dismiss()
                            alertDialog = null
                        }.show()
                    return
                }
            }
            init()
        }
    }

    abstract fun init()

    private fun showPermissionDeniedDialog(denied: List<String>) {
        AlertDialog.Builder(this).setTitle("Permission request")
            .setMessage("The app requires the following permissions to run normally:\n${denied.joinToString("\n")}")
            .setPositiveButton("Go to settings") { _, _ ->
                permissionHelper.openAppSettings()
            }.setNegativeButton("Cancel", null).show()
    }

}
