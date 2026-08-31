package com.blue.glassesapp.core.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import androidx.activity.result.ActivityResultCaller
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import kotlin.collections.filter
import kotlin.collections.filterValues
import kotlin.collections.toList
import kotlin.collections.toMutableList
import kotlin.collections.toTypedArray

class PermissionHelper(
    private val caller: ActivityResultCaller,
    private val context: Context,
    private val onResult: (granted: Boolean, denied: List<String>) -> Unit,
) {

    // Regular runtime permission callback
    private val requestLauncher =
        caller.registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val denied = permissions.filterValues { !it }.keys.toList()
            onResult(denied.isEmpty(), denied)
        }

    /**
     * Request regular permissions + Android 11 all-files access (if needed).
     */
    fun request(permissions: ArrayList<String>, needManageAllFiles: Boolean = false) {
        val denied = permissions.filter {
            ContextCompat.checkSelfPermission(context, it) != PackageManager.PERMISSION_GRANTED
        }.toMutableList()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && needManageAllFiles) {
            if (!Environment.isExternalStorageManager()) {
                // Navigate to settings to request MANAGE_EXTERNAL_STORAGE
                openAllFilesAccessSettings()
                return
            }
        }

        if (denied.isEmpty()) {
            onResult(true, emptyList())
        } else {
            requestLauncher.launch(denied.toTypedArray())
        }
    }

    /**
     * Navigate to app settings page
     */
    fun openAppSettings() {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        )
        if (context is Activity) {
            context.startActivity(intent)
        }
    }

    /**
     * Navigate to Android 11 all-files access settings page
     */
    private fun openAllFilesAccessSettings() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
            context.startActivity(intent)
        }
    }

    /**
     * Check whether Android 11 all-files access is granted
     */
    fun hasManageAllFilesPermission(): Boolean {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.R || Environment.isExternalStorageManager()
    }
}
