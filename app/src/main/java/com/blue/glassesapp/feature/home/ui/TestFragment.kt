package com.blue.glassesapp.feature.home.ui

import android.graphics.Bitmap
import android.net.Uri
import android.os.Environment
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import com.blankj.utilcode.util.ImageUtils
import com.blankj.utilcode.util.LogUtils
import com.blankj.utilcode.util.NetworkUtils
import com.blankj.utilcode.util.ThreadUtils
import com.blankj.utilcode.util.TimeUtils
import com.blankj.utilcode.util.ToastUtils
import com.blankj.utilcode.util.UriUtils
import com.blue.armobile.R
import com.blue.armobile.databinding.FragmentTestBinding
import com.blue.glassesapp.core.base.BaseQMUIFragment
import com.blue.glassesapp.core.utils.AppInternalFileUtil
import com.blue.glassesapp.core.utils.CxrUtil
import com.blue.glassesapp.feature.home.vm.HomeVm
import com.rokid.cxr.client.extend.callbacks.ApkStatusCallback
import com.rokid.cxr.client.extend.callbacks.PhotoPathCallback
import com.rokid.cxr.client.extend.callbacks.PhotoResultCallback
import com.rokid.cxr.client.extend.callbacks.WifiP2PStatusCallback
import com.rokid.cxr.client.extend.infos.RKAppInfo
import com.rokid.cxr.client.utils.ValueUtil
import java.io.File


class TestFragment : BaseQMUIFragment<FragmentTestBinding>(R.layout.fragment_test),
    NetworkUtils.OnNetworkStatusChangedListener {
    private val viewModel: HomeVm by activityViewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
    }

    override fun onCreate() {
        binding.lifecycleOwner = viewLifecycleOwner // Enable automatic LiveData updates
        binding.model = viewModel
        LogUtils.d(TAG, viewModel.toString())
        binding.initView()
    }


    // Register file picker launcher
    private val apkFileLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                val realPath = UriUtils.uri2File(uri).absolutePath
                if (realPath != null) {
                    logResult("Selected file: $realPath")
                    // Start Rokid SDK upload action
                    startUploadApkAction(realPath)
                } else {
                    logResult("❌ Error: Unable to get the real file path. You may need MANAGE_EXTERNAL_STORAGE permission.")
                    ToastUtils.showShort("Unable to read file path. Please check permissions.")
                }
            } else {
                logResult("File selection cancelled.")
            }
        }

    // Callback for all app management operation results
    private val apkStatusCallback = object : ApkStatusCallback {
        override fun onUploadApkSucceed() {
            ToastUtils.showShort("Upload succeeded")
            logResult("Upload succeeded")
        }

        override fun onUploadApkFailed() {
            ToastUtils.showShort("Upload failed")
            logResult("Upload failed")
        }

        override fun onInstallApkSucceed() {
            ToastUtils.showShort("Install succeeded")
            logResult("Install succeeded")
        }

        override fun onInstallApkFailed() {
            ToastUtils.showShort("Install failed")
            logResult("Install failed")
        }

        override fun onUninstallApkSucceed() {
            ToastUtils.showShort("Uninstall succeeded")
            logResult("Uninstall succeeded")
        }

        override fun onUninstallApkFailed() {
            ToastUtils.showShort("Uninstall failed")
            logResult("Uninstall failed")
        }

        override fun onOpenAppSucceed() {
            ToastUtils.showShort("Open succeeded")
            logResult("Open succeeded")
        }

        override fun onOpenAppFailed() {
            ToastUtils.showShort("Open failed")
            logResult("Open failed")
        }
    }

    override fun onNetworkStatusChanged(isConnected: Boolean) {
        // ... (Handle network status changes if needed)
    }

    private fun FragmentTestBinding.initView() {
        // 1. Select a file and upload/install APK (replaces path input)
        btnUploadApk.setOnClickListener {
            logResult("Launching file picker...")
            // Use a specific MIME type to filter APK files
            apkFileLauncher.launch("application/vnd.android.package-archive")
        }

        btnWifiP2p.setOnClickListener {
            CxrUtil.cxrInstance.initWifiP2P(object : WifiP2PStatusCallback {
                override fun onConnected() {
                    logResult("Wi-Fi P2P connected")
                }

                override fun onDisconnected() {
                    logResult("Wi-Fi P2P disconnected")
                }

                override fun onFailed(p0: ValueUtil.CxrWifiErrorCode?) {
                    logResult("Wi-Fi P2P connection failed")
                }

            })
        }

        // 2. Uninstall APK
        btnUninstallApk.setOnClickListener {
            val packageName = etInputParam.text.toString().trim()
            if (packageName.isEmpty()) {
                ToastUtils.showShort("Please enter the package name to uninstall")
                return@setOnClickListener
            }
            logResult("Trying to start uninstall: $packageName")
            val status = CxrUtil.uninstallApk(packageName, apkStatusCallback)
            logResult("Uninstall start result (sync): $status")
        }

        // 3. Open App
        btnOpenApp.setOnClickListener {
            val packageName = etInputParam.text.toString().trim()
            val activity = etActivity.text.toString().trim()
            if (packageName.isEmpty()) {
                ToastUtils.showShort("Please enter the package name of the app to open")
                return@setOnClickListener
            }
            val appInfo = RKAppInfo(packageName, activity)
            logResult("Trying to open app: $packageName")
            val status = CxrUtil.openApp(appInfo, apkStatusCallback)
            logResult("Open app result (sync): $status")
        }

        btnTakePhotoGlobal.setOnClickListener {
            val width = 1280
            val height = 720
            val quality = 80
            CxrUtil.cxrInstance.takeGlassPhotoGlobal(
                height, width, quality, object : PhotoResultCallback {
                    override fun onPhotoResult(
                        p0: ValueUtil.CxrStatus?,
                        p1: ByteArray?,
                    ) {
                        if (p0 == ValueUtil.CxrStatus.RESPONSE_SUCCEED) {
                            logResult("Photo captured successfully")
                            ToastUtils.showShort("Photo captured successfully")
                            // Save photo to the download directory
                            val fileName = TimeUtils.getNowString() + ".jpg"

                            val file = File(
                                AppInternalFileUtil.recordPath, fileName
                            )
                            ImageUtils.bytes2Bitmap(p1).let {
                                ImageUtils.save(it, file, Bitmap.CompressFormat.JPEG)
                                ToastUtils.showShort("Saved successfully")
                                logResult("Saved successfully: ${file.absolutePath}")
                            }

                        } else {
                            logResult("Photo capture failed")
                            ToastUtils.showShort("Photo capture failed")
                        }
                    }
                })
        }
    }

    // -------------------------------------------------------------------
    // --- Helper methods ---
    // -------------------------------------------------------------------

    // Wrapper for Rokid SDK upload call
    private fun startUploadApkAction(apkPath: String) {
        logResult("Starting Rokid SDK upload/install: $apkPath")
        val result = CxrUtil.startUploadApk(apkPath, apkStatusCallback)
        logResult("Upload start result (sync): $result")
    }

    // Internal log output method, updates TextView
    private fun logResult(message: String) {
        ThreadUtils.runOnUiThread {
            val logHeader = getString(R.string.operation_log_header)
            val currentText = binding.tvResultLog.text.toString()
            val existingLogs = if (currentText.startsWith(logHeader)) {
                currentText.removePrefix(logHeader)
            } else {
                currentText
            }
            val newLog = "$logHeader> $message\n$existingLogs"
            binding.tvResultLog.text = newLog
            LogUtils.d(TAG, message)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        CxrUtil.cxrInstance.deinitWifiP2P()
    }
}